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
import java.util.List;
import java.util.Locale;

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

    private enum ReadingMode {
        ALL, HEADINGS, LINKS, CONTROLS
    }

    private long lastFocusEventAt;
    private boolean readerSuspended;
    private int heldSuspendKey = -1;
    private boolean suspendLongPressFired;
    private ReadingMode readingMode = ReadingMode.ALL;
    private String lastModeNodeKey = "";

    private final Handler suspendHandler = new Handler(Looper.getMainLooper());
    private final Runnable suspendLongPressAction = () -> {
        suspendLongPressFired = true;
        toggleReaderSuspended();
    };

    @Override
    public void onAccessibilityEvent(AccessibilityEvent event) {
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
        next.performAction(AccessibilityNodeInfo.ACTION_SHOW_ON_SCREEN);
        next.performAction(AccessibilityNodeInfo.ACTION_ACCESSIBILITY_FOCUS);
        lastModeNodeKey = nodeKey(next);
        speakStatus(describeModeNode(next));
        return true;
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
        CharSequence role = node.getRoleDescription();
        if (role != null
                && role.toString().toLowerCase(Locale.US).contains("link")) {
            return true;
        }
        CharSequence className = node.getClassName();
        return className != null
                && className.toString().toLowerCase(Locale.US).contains("link");
    }

    private boolean isControl(AccessibilityNodeInfo node) {
        if (node.isEditable() || node.isCheckable()) {
            return true;
        }

        CharSequence role = node.getRoleDescription();
        if (role != null) {
            String value = role.toString().toLowerCase(Locale.US);
            if (value.contains("button")
                    || value.contains("edit")
                    || value.contains("checkbox")
                    || value.contains("switch")
                    || value.contains("combobox")) {
                return true;
            }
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
