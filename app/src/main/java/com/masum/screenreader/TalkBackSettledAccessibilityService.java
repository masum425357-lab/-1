package com.masum.screenreader;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.SharedPreferences;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.speech.tts.TextToSpeech;
import android.view.KeyEvent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/**
 * TalkBack-style settling layer with web reading modes.
 */
public class TalkBackSettledAccessibilityService extends TalkBackStyleAccessibilityService {
    private static final long FOCUS_SETTLE_MS = 150L;
    private static final long SUSPEND_LONG_PRESS_MS = 600L;
    private static final int GESTURE_SWIPE_LEFT = 3;
    private static final int GESTURE_SWIPE_RIGHT = 4;
    private static final int GESTURE_TWO_FINGER_SWIPE_UP = 25;
    private static final int GESTURE_TWO_FINGER_SWIPE_DOWN = 26;
    private static final int MAX_MODE_NODES = 800;
    private static final int MAX_LOGICAL_NODES = 500;
    private static final float MAX_LOGICAL_HEIGHT_RATIO = 0.45f;

    private enum ReadingMode {
        ALL, HEADINGS, LINKS, CONTROLS
    }

    private long lastFocusEventAt;
    private boolean readerSuspended;
    private int heldSuspendKey = -1;
    private boolean suspendLongPressFired;
    private ReadingMode readingMode = ReadingMode.ALL;
    private String lastModeNodeKey = "";
    private String lastLogicalKey = "";
    private boolean logicalFocusMove;

    private final Handler suspendHandler = new Handler(Looper.getMainLooper());
    private final Runnable suspendLongPressAction = () -> {
        suspendLongPressFired = true;
        toggleReaderSuspended();
    };

    @Override
    public void onAccessibilityEvent(AccessibilityEvent event) {
        if (logicalFocusMove && event != null
                && event.getEventType() == AccessibilityEvent.TYPE_VIEW_ACCESSIBILITY_FOCUSED) {
            logicalFocusMove = false;
            return;
        }
        if (readerSuspended) {
            return;
        }
        if (event == null) {
            super.onAccessibilityEvent(null);
            return;
        }

        int type = event.getEventType();
        long now = SystemClock.uptimeMillis();

        if (type == AccessibilityEvent.TYPE_VIEW_ACCESSIBILITY_FOCUSED
                || type == AccessibilityEvent.TYPE_VIEW_HOVER_ENTER
                || type == AccessibilityEvent.TYPE_VIEW_FOCUSED) {
            lastFocusEventAt = now;
        } else if ((type == AccessibilityEvent.TYPE_WINDOW_CONTENT_CHANGED
                || type == AccessibilityEvent.TYPE_VIEW_SCROLLED)
                && now - lastFocusEventAt < FOCUS_SETTLE_MS) {
            return;
        }

        super.onAccessibilityEvent(event);
    }

    @Override
    public boolean onGesture(int gestureId) {
        if (gestureId == GESTURE_TWO_FINGER_SWIPE_DOWN) {
            cycleReadingMode(true);
            return true;
        }
        if (gestureId == GESTURE_TWO_FINGER_SWIPE_UP) {
            cycleReadingMode(false);
            return true;
        }
        if (readingMode != ReadingMode.ALL) {
            if (gestureId == GESTURE_SWIPE_RIGHT) {
                return moveByReadingMode(true);
            }
            if (gestureId == GESTURE_SWIPE_LEFT) {
                return moveByReadingMode(false);
            }
        } else {
            if (gestureId == GESTURE_SWIPE_RIGHT) {
                return moveLogicalFocus(true);
            }
            if (gestureId == GESTURE_SWIPE_LEFT) {
                return moveLogicalFocus(false);
            }
        }
        return super.onGesture(gestureId);
    }

    @Override
    public boolean onKeyEvent(KeyEvent event) {
        SharedPreferences prefs =
                getSharedPreferences(SettingsActivity.PREFS_NAME, MODE_PRIVATE);
        int keyCode = event.getKeyCode();
        int suspendKey = prefs.getInt(SettingsActivity.KEY_SHORTCUT_SUSPEND, -1);

        if (suspendKey != -1 && keyCode == suspendKey) {
            if (event.getAction() == KeyEvent.ACTION_DOWN) {
                if (event.getRepeatCount() == 0) {
                    heldSuspendKey = keyCode;
                    suspendLongPressFired = false;
                    suspendHandler.removeCallbacks(suspendLongPressAction);
                    suspendHandler.postDelayed(
                            suspendLongPressAction, SUSPEND_LONG_PRESS_MS);
                }
                return suspendLongPressFired;
            }
            if (event.getAction() == KeyEvent.ACTION_UP) {
                suspendHandler.removeCallbacks(suspendLongPressAction);
                boolean handled = suspendLongPressFired;
                heldSuspendKey = -1;
                suspendLongPressFired = false;
                return handled;
            }
        }

        if (readerSuspended) {
            return false;
        }

        if (event.getAction() == KeyEvent.ACTION_DOWN && event.getRepeatCount() == 0) {
            int clickKey = prefs.getInt(SettingsActivity.KEY_SHORTCUT_CLICK, -1);
            if (clickKey != -1 && event.getKeyCode() == clickKey) {
                return clickFocusedItem();
            }
            int nextKey = prefs.getInt(SettingsActivity.KEY_SHORTCUT_NEXT, -1);
            if (nextKey != -1 && keyCode == nextKey) {
                return moveLogicalFocus(true);
            }
            int previousKey = prefs.getInt(SettingsActivity.KEY_SHORTCUT_PREVIOUS, -1);
            if (previousKey != -1 && keyCode == previousKey) {
                return moveLogicalFocus(false);
            }
        }
        return super.onKeyEvent(event);
    }

    private void cycleReadingMode(boolean forward) {
        ReadingMode[] modes = ReadingMode.values();
        int index = readingMode.ordinal();
        index = forward
                ? (index + 1) % modes.length
                : (index - 1 + modes.length) % modes.length;
        readingMode = modes[index];
        lastModeNodeKey = "";
        speakStatus("রিডিং মোড: " + readingModeLabel(readingMode));
    }

    private String readingModeLabel(ReadingMode mode) {
        switch (mode) {
            case HEADINGS:
                return "হেডিং";
            case LINKS:
                return "লিংক";
            case CONTROLS:
                return "কন্ট্রোল";
            default:
                return "সব আইটেম";
        }
    }

    private boolean moveByReadingMode(boolean forward) {
        AccessibilityNodeInfo root = getRootInActiveWindow();
        if (root == null) {
            return false;
        }

        List<AccessibilityNodeInfo> nodes = new ArrayList<>();
        collectModeNodes(root, nodes);
        if (nodes.isEmpty()) {
            speakStatus("এই মোডে কিছু পাওয়া যায়নি");
            return false;
        }
        sortByPosition(nodes);

        int current = -1;
        AccessibilityNodeInfo focused = root.findFocus(
                AccessibilityNodeInfo.FOCUS_ACCESSIBILITY);
        for (int i = 0; i < nodes.size(); i++) {
            if (focused != null && sameNode(nodes.get(i), focused)) {
                current = i;
                break;
            }
            if (current < 0 && !lastModeNodeKey.isEmpty()
                    && lastModeNodeKey.equals(nodeKey(nodes.get(i)))) {
                current = i;
            }
        }

        int target = forward
                ? (current < 0 ? 0 : Math.min(current + 1, nodes.size() - 1))
                : (current < 0 ? nodes.size() - 1 : Math.max(current - 1, 0));
        AccessibilityNodeInfo next = nodes.get(target);
        next.performAction(AccessibilityNodeInfo.ACTION_ACCESSIBILITY_FOCUS);
        lastModeNodeKey = nodeKey(next);
        speakStatus(describeModeNode(next));
        return true;
    }

    private boolean moveLogicalFocus(boolean forward) {
        AccessibilityNodeInfo root = getRootInActiveWindow();
        if (root == null) {
            return false;
        }

        List<AccessibilityNodeInfo> nodes = new ArrayList<>();
        collectLogicalNodes(root, nodes);
        if (nodes.isEmpty()) {
            speakStatus("পড়ার মতো কিছু পাওয়া যায়নি");
            return false;
        }
        sortByPosition(nodes);

        AccessibilityNodeInfo focused = root.findFocus(
                AccessibilityNodeInfo.FOCUS_ACCESSIBILITY);
        int current = findLogicalIndex(nodes, focused);
        if (current < 0 && !lastLogicalKey.isEmpty()) {
            for (int i = 0; i < nodes.size(); i++) {
                if (lastLogicalKey.equals(nodeKey(nodes.get(i)))) {
                    current = i;
                    break;
                }
            }
        }

        if (current < 0) {
            current = forward ? -1 : nodes.size();
        }
        int targetIndex = forward ? current + 1 : current - 1;
        if (targetIndex < 0 || targetIndex >= nodes.size()) {
            speakStatus(forward ? "শেষ আইটেম" : "প্রথম আইটেম");
            return false;
        }

        AccessibilityNodeInfo target = nodes.get(targetIndex);
        logicalFocusMove = true;
        boolean moved = target.performAction(
                AccessibilityNodeInfo.ACTION_ACCESSIBILITY_FOCUS);
        if (moved) {
            lastLogicalKey = nodeKey(target);
            speakLogicalNode(target);
        }
        suspendHandler.postDelayed(() -> logicalFocusMove = false, 700L);
        return moved;
    }

    private int findLogicalIndex(List<AccessibilityNodeInfo> nodes,
                                 AccessibilityNodeInfo focused) {
        if (focused == null) {
            return -1;
        }
        Rect focusedBounds = new Rect();
        focused.getBoundsInScreen(focusedBounds);
        for (int i = 0; i < nodes.size(); i++) {
            AccessibilityNodeInfo node = nodes.get(i);
            if (sameNode(node, focused)) {
                return i;
            }
            Rect bounds = new Rect();
            node.getBoundsInScreen(bounds);
            if (bounds.contains(focusedBounds)) {
                return i;
            }
        }
        return -1;
    }

    private void collectLogicalNodes(AccessibilityNodeInfo node,
                                     List<AccessibilityNodeInfo> nodes) {
        if (node == null || !node.isVisibleToUser()
                || nodes.size() >= MAX_LOGICAL_NODES) {
            return;
        }

        AccessibilityNodeInfo logical = nearestCompactClickable(node);
        if (logical != null && hasReadableLabel(logical)) {
            addUniqueNode(nodes, logical);
            return;
        }

        if (isActionable(node) && hasReadableLabel(node)) {
            addUniqueNode(nodes, node);
            return;
        }

        if (node.getChildCount() == 0 && hasReadableLabel(node)) {
            addUniqueNode(nodes, node);
        }

        for (int i = 0; i < node.getChildCount(); i++) {
            collectLogicalNodes(node.getChild(i), nodes);
        }
    }

    private AccessibilityNodeInfo nearestCompactClickable(AccessibilityNodeInfo node) {
        int screenHeight = getResources().getDisplayMetrics().heightPixels;
        AccessibilityNodeInfo current = node;
        int depth = 0;
        while (current != null && depth < 4) {
            if (current.isClickable()) {
                Rect bounds = new Rect();
                current.getBoundsInScreen(bounds);
                if (bounds.width() > 0 && bounds.height() > 0
                        && bounds.height() <= screenHeight * MAX_LOGICAL_HEIGHT_RATIO) {
                    return current;
                }
                return null;
            }
            current = current.getParent();
            depth++;
        }
        return null;
    }

    private boolean isActionable(AccessibilityNodeInfo node) {
        if (node.isEditable() || node.isCheckable()) {
            return true;
        }
        CharSequence className = node.getClassName();
        if (className == null) {
            return false;
        }
        String name = className.toString();
        return name.contains("Button")
                || name.contains("EditText")
                || name.contains("CheckBox")
                || name.contains("Switch")
                || name.contains("Spinner")
                || name.contains("AutoComplete")
                || name.contains("SeekBar")
                || name.contains("RadioButton");
    }

    private void addUniqueNode(List<AccessibilityNodeInfo> nodes,
                               AccessibilityNodeInfo candidate) {
        for (AccessibilityNodeInfo existing : nodes) {
            if (sameNode(existing, candidate)) {
                return;
            }
        }
        nodes.add(candidate);
    }

    private boolean hasReadableLabel(AccessibilityNodeInfo node) {
        String label = logicalLabel(node);
        return label != null && !label.trim().isEmpty();
    }

    private String logicalLabel(AccessibilityNodeInfo node) {
        Set<String> values = new LinkedHashSet<>();
        collectLabels(node, 0, values);
        if (values.isEmpty()) {
            return null;
        }
        StringBuilder result = new StringBuilder();
        for (String value : values) {
            if (result.length() > 0) {
                result.append(", ");
            }
            result.append(value);
        }
        return result.toString();
    }

    private void collectLabels(AccessibilityNodeInfo node, int depth,
                               Set<String> values) {
        if (node == null || depth > 4) {
            return;
        }
        addLabel(values, node.getText());
        addLabel(values, node.getContentDescription());
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            addLabel(values, node.getHintText());
        }
        for (int i = 0; i < node.getChildCount(); i++) {
            collectLabels(node.getChild(i), depth + 1, values);
        }
    }

    private void addLabel(Set<String> values, CharSequence raw) {
        if (raw == null) {
            return;
        }
        String value = raw.toString().trim().replaceAll("\\s+", " ");
        if (value.isEmpty()) {
            return;
        }
        String lower = value.toLowerCase(Locale.US);
        String replace = null;
        for (String existing : values) {
            String existingLower = existing.toLowerCase(Locale.US);
            if (existingLower.equals(lower) || existingLower.contains(lower)) {
                return;
            }
            if (lower.contains(existingLower)) {
                replace = existing;
                break;
            }
        }
        if (replace != null) {
            values.remove(replace);
        }
        values.add(value);
    }

    private void speakLogicalNode(AccessibilityNodeInfo node) {
        String label = logicalLabel(node);
        if (label == null || label.trim().isEmpty()) {
            label = "আইটেম";
        }
        if (node.isCheckable()) {
            label = label + (node.isChecked() ? ", চালু" : ", বন্ধ");
        }
        speakStatus(label);
    }

    private void collectModeNodes(AccessibilityNodeInfo node,
                                  List<AccessibilityNodeInfo> nodes) {
        if (node == null || nodes.size() >= MAX_MODE_NODES) {
            return;
        }
        if (node.isVisibleToUser() && matchesReadingMode(node)) {
            nodes.add(node);
        }
        for (int i = 0; i < node.getChildCount(); i++) {
            collectModeNodes(node.getChild(i), nodes);
        }
    }

    private boolean matchesReadingMode(AccessibilityNodeInfo node) {
        switch (readingMode) {
            case HEADINGS:
                return isHeading(node);
            case LINKS:
                return isLink(node);
            case CONTROLS:
                return isControl(node);
            default:
                return true;
        }
    }

    private boolean isHeading(AccessibilityNodeInfo node) {
        return Build.VERSION.SDK_INT >= Build.VERSION_CODES.P
                && node.isHeading();
    }

    private boolean isLink(AccessibilityNodeInfo node) {
        CharSequence className = node.getClassName();
        if (className != null
                && className.toString().toLowerCase(Locale.US).contains("link")) {
            return true;
        }
        CharSequence description = node.getContentDescription();
        return description != null
                && description.toString().toLowerCase(Locale.US).contains("link");
    }

    private boolean isControl(AccessibilityNodeInfo node) {
        if (node.isEditable() || node.isCheckable()) {
            return true;
        }

        CharSequence className = node.getClassName();
        if (className == null) {
            return false;
        }
        String name = className.toString();
        return name.contains("Button")
                || name.contains("EditText")
                || name.contains("CheckBox")
                || name.contains("Switch")
                || name.contains("Spinner")
                || name.contains("AutoComplete");
    }

    private void sortByPosition(List<AccessibilityNodeInfo> nodes) {
        nodes.sort((first, second) -> {
            Rect a = new Rect();
            Rect b = new Rect();
            first.getBoundsInScreen(a);
            second.getBoundsInScreen(b);
            if (a.top != b.top) {
                return Integer.compare(a.top, b.top);
            }
            return Integer.compare(a.left, b.left);
        });
    }

    private boolean sameNode(AccessibilityNodeInfo first,
                             AccessibilityNodeInfo second) {
        if (first == null || second == null) {
            return false;
        }
        Rect a = new Rect();
        Rect b = new Rect();
        first.getBoundsInScreen(a);
        second.getBoundsInScreen(b);
        return a.equals(b);
    }

    private String nodeKey(AccessibilityNodeInfo node) {
        Rect bounds = new Rect();
        node.getBoundsInScreen(bounds);
        String viewId = node.getViewIdResourceName();
        return (viewId == null ? "" : viewId) + ":" + bounds.flattenToString();
    }

    private String describeModeNode(AccessibilityNodeInfo node) {
        CharSequence text = node.getText();
        if (text == null || text.toString().trim().isEmpty()) {
            text = node.getContentDescription();
        }
        String label = text == null ? "" : text.toString().trim();
        if (label.isEmpty()) {
            label = "আইটেম";
        }

        if (isHeading(node)) {
            return "হেডিং, " + label;
        }
        if (isLink(node)) {
            return "লিংক, " + label;
        }
        if (isControl(node)) {
            return "কন্ট্রোল, " + label;
        }
        return label;
    }

    private void toggleReaderSuspended() {
        readerSuspended = !readerSuspended;
        applyTouchExplorationForReaderState();
        speakStatus(readerSuspended ? "স্ক্রিন রিডার বন্ধ" : "স্ক্রিন রিডার চালু");
    }

    private void applyTouchExplorationForReaderState() {
        AccessibilityServiceInfo info = getServiceInfo();
        if (info == null) {
            return;
        }

        int touchExploration = AccessibilityServiceInfo.FLAG_REQUEST_TOUCH_EXPLORATION_MODE;
        if (readerSuspended) {
            info.flags &= ~touchExploration;
        } else {
            info.flags |= touchExploration;
        }
        setServiceInfo(info);
    }

    private boolean clickFocusedItem() {
        AccessibilityNodeInfo root = getRootInActiveWindow();
        if (root == null) {
            return false;
        }

        AccessibilityNodeInfo node =
                root.findFocus(AccessibilityNodeInfo.FOCUS_ACCESSIBILITY);
        if (node == null) {
            node = root.findFocus(AccessibilityNodeInfo.FOCUS_INPUT);
        }
        if (node == null) {
            return false;
        }

        AccessibilityNodeInfo clickable = node;
        while (clickable != null && !clickable.isClickable()) {
            clickable = clickable.getParent();
        }
        if (clickable == null) {
            return false;
        }
        return clickable.performAction(AccessibilityNodeInfo.ACTION_CLICK);
    }

    private void speakStatus(String text) {
        try {
            Field field = MasumAccessibilityService.class.getDeclaredField("tts");
            field.setAccessible(true);
            Object engine = field.get(this);
            if (engine instanceof TextToSpeech) {
                ((TextToSpeech) engine).speak(
                        text, TextToSpeech.QUEUE_FLUSH, null,
                        "masum-status-" + SystemClock.uptimeMillis());
            }
        } catch (Exception ignored) {
        }
    }
}
