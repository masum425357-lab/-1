package com.masum.screenreader;

import android.content.SharedPreferences;
import android.graphics.Rect;
import android.media.AudioManager;
import android.media.ToneGenerator;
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

public class LifecycleSafeTalkBackService extends TalkBackSettledAccessibilityService {
    private static final long ANCHOR_CONTINUITY_MS = 900L;
    private static final int MAX_LOGICAL_NODES = 2000;
    private static final long SCROLL_SETTLE_MS = 110L;
    private static final long SCROLL_FALLBACK_MS = 600L;

    private int logicalAnchorIndex = -1;
    private String logicalAnchorKey = "";
    private long lastLogicalMoveAt;
    private boolean rapidFocusMove;
    private boolean awaitingScroll;
    private boolean awaitingScrollForward = true;
    private boolean wrapping;
    private ToneGenerator tickGenerator;
    private final Handler scrollHandler = new Handler(Looper.getMainLooper());
    private final Runnable scrollSettle = () -> {
        if (awaitingScroll) {
            awaitingScroll = false;
            boolean direction = awaitingScrollForward;
            resetLogicalAnchor();
            moveRapidLogicalFocus(direction);
        }
    };
    private final Runnable scrollFallback = () -> {
        if (awaitingScroll) {
            awaitingScroll = false;
            boolean direction = awaitingScrollForward;
            resetLogicalAnchor();
            moveRapidLogicalFocus(direction);
        }
    };

    @Override
    public void onAccessibilityEvent(AccessibilityEvent event) {
        if (wrapping) {
            return;
        }
        if (awaitingScroll && event != null
                && event.getEventType() == AccessibilityEvent.TYPE_VIEW_SCROLLED) {
            scrollHandler.removeCallbacks(scrollFallback);
            scrollHandler.removeCallbacks(scrollSettle);
            scrollHandler.postDelayed(scrollSettle, SCROLL_SETTLE_MS);
            return;
        }
        if (rapidFocusMove && event != null
                && event.getEventType() == AccessibilityEvent.TYPE_VIEW_ACCESSIBILITY_FOCUSED) {
            rapidFocusMove = false;
            return;
        }
        if (event != null
                && event.getEventType() == AccessibilityEvent.TYPE_WINDOW_STATE_CHANGED) {
            resetLogicalAnchor();
        }
        super.onAccessibilityEvent(event);
    }

    @Override
    public boolean onKeyEvent(KeyEvent event) {
        if (event.getAction() == KeyEvent.ACTION_DOWN
                && event.getRepeatCount() == 0) {
            SharedPreferences prefs =
                    getSharedPreferences(SettingsActivity.PREFS_NAME, MODE_PRIVATE);
            int keyCode = event.getKeyCode();

            int suspendKey = prefs.getInt(SettingsActivity.KEY_SHORTCUT_SUSPEND, -1);
            if (suspendKey == -1) {
                suspendKey = prefs.getInt(SettingsActivity.KEY_SHORTCUT_RESUME, -1);
            }
            if (keyCode == suspendKey) {
                return super.onKeyEvent(event);
            }

            if (isSuspended()) {
                return false;
            }

            int nextKey = prefs.getInt(SettingsActivity.KEY_SHORTCUT_NEXT, -1);
            if (nextKey != -1 && keyCode == nextKey) {
                return moveRapidLogicalFocus(true);
            }
            int previousKey = prefs.getInt(SettingsActivity.KEY_SHORTCUT_PREVIOUS, -1);
            if (previousKey != -1 && keyCode == previousKey) {
                return moveRapidLogicalFocus(false);
            }
        }
        return super.onKeyEvent(event);
    }

    @Override
    public boolean onGesture(int gestureId) {
        if (gestureId == 4) {
            return moveRapidLogicalFocus(true);
        }
        if (gestureId == 3) {
            return moveRapidLogicalFocus(false);
        }
        return super.onGesture(gestureId);
    }

    private boolean moveRapidLogicalFocus(boolean forward) {
        AccessibilityNodeInfo root = getRootInActiveWindow();
        if (root == null) {
            return false;
        }

        List<AccessibilityNodeInfo> nodes = new ArrayList<>();
        collectLogicalNodes(root, nodes);
        if (nodes.isEmpty()) {
            speak("পড়ার মতো কিছু পাওয়া যায়নি");
            return false;
        }

        long now = SystemClock.uptimeMillis();
        AccessibilityNodeInfo focused = root.findFocus(
                AccessibilityNodeInfo.FOCUS_ACCESSIBILITY);
        int focusedIndex = findLogicalIndex(nodes, focused);
        int current = focusedIndex;

        boolean continuing = now - lastLogicalMoveAt <= ANCHOR_CONTINUITY_MS
                && logicalAnchorIndex >= 0;
        if (continuing) {
            int anchor = Math.min(logicalAnchorIndex, nodes.size() - 1);
            if (focusedIndex < 0 || focusedIndex <= anchor) {
                current = anchor;
            }
        } else if (current < 0 && !logicalAnchorKey.isEmpty()) {
            for (int i = 0; i < nodes.size(); i++) {
                if (logicalAnchorKey.equals(stableKey(nodes.get(i)))) {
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
            if (scrollDirectional(root, forward)) {
                awaitingScroll = true;
                awaitingScrollForward = forward;
                scrollHandler.removeCallbacks(scrollSettle);
                scrollHandler.removeCallbacks(scrollFallback);
                scrollHandler.postDelayed(scrollFallback, SCROLL_FALLBACK_MS);
                return true;
            }

            final boolean endDirection = forward;
            final int visibleCount = nodes.size();
            new Handler(Looper.getMainLooper()).postDelayed(() -> {
                AccessibilityNodeInfo retryRoot = getRootInActiveWindow();
                if (retryRoot == null) {
                    wrapAround(endDirection);
                    return;
                }
                List<AccessibilityNodeInfo> retryNodes = new ArrayList<>();
                collectLogicalNodes(retryRoot, retryNodes);
                if (retryNodes.size() > visibleCount
                        && scrollDirectional(retryRoot, endDirection)) {
                    awaitingScroll = true;
                    awaitingScrollForward = endDirection;
                    scrollHandler.removeCallbacks(scrollSettle);
                    scrollHandler.removeCallbacks(scrollFallback);
                    scrollHandler.postDelayed(scrollFallback, SCROLL_FALLBACK_MS);
                } else {
                    wrapAround(endDirection);
                }
            }, 450L);
            return false;
        }

        AccessibilityNodeInfo target = nodes.get(targetIndex);
        rapidFocusMove = true;
        boolean moved = target.performAction(
                AccessibilityNodeInfo.ACTION_ACCESSIBILITY_FOCUS);
        if (!moved) {
            rapidFocusMove = false;
            return false;
        }
        logicalAnchorIndex = targetIndex;
        logicalAnchorKey = stableKey(target);
        lastLogicalMoveAt = now;
        playTick();
        speak(logicalLabel(target));
        new Handler(Looper.getMainLooper()).postDelayed(
                () -> rapidFocusMove = false, 700L);
        return true;
    }

    private void wrapAround(boolean forward) {
        if (forward) {
            wrapToBeginning();
        } else {
            wrapToEnd();
        }
    }

    private void wrapToBeginning() {
        wrapping = true;
        AccessibilityNodeInfo root = getRootInActiveWindow();
        if (root != null) {
            AccessibilityNodeInfo scrollable = findScrollable(root);
            if (scrollable != null) {
                for (int i = 0; i < 30; i++) {
                    if (!scrollable.performAction(
                            AccessibilityNodeInfo.ACTION_SCROLL_BACKWARD)) {
                        break;
                    }
                }
            }
        }
        final Handler handler = new Handler(Looper.getMainLooper());
        handler.postDelayed(() -> {
            AccessibilityNodeInfo retryRoot = getRootInActiveWindow();
            if (retryRoot != null) {
                List<AccessibilityNodeInfo> nodes = new ArrayList<>();
                collectLogicalNodes(retryRoot, nodes);
                if (!nodes.isEmpty()) {
                    AccessibilityNodeInfo first = nodes.get(0);
                    rapidFocusMove = true;
                    first.performAction(AccessibilityNodeInfo.ACTION_ACCESSIBILITY_FOCUS);
                    logicalAnchorIndex = 0;
                    logicalAnchorKey = stableKey(first);
                    lastLogicalMoveAt = SystemClock.uptimeMillis();
                    playTick();
                    speak(logicalLabel(first));
                }
            }
            handler.postDelayed(() -> {
                rapidFocusMove = false;
                wrapping = false;
            }, 700L);
        }, 200L);
    }

    private void wrapToEnd() {
        wrapping = true;
        AccessibilityNodeInfo root = getRootInActiveWindow();
        if (root != null) {
            AccessibilityNodeInfo scrollable = findScrollable(root);
            if (scrollable != null) {
                for (int i = 0; i < 30; i++) {
                    if (!scrollable.performAction(
                            AccessibilityNodeInfo.ACTION_SCROLL_FORWARD)) {
                        break;
                    }
                }
            }
        }
        final Handler handler = new Handler(Looper.getMainLooper());
        handler.postDelayed(() -> {
            AccessibilityNodeInfo retryRoot = getRootInActiveWindow();
            if (retryRoot != null) {
                List<AccessibilityNodeInfo> nodes = new ArrayList<>();
                collectLogicalNodes(retryRoot, nodes);
                if (!nodes.isEmpty()) {
                    int lastIndex = nodes.size() - 1;
                    AccessibilityNodeInfo last = nodes.get(lastIndex);
                    rapidFocusMove = true;
                    last.performAction(AccessibilityNodeInfo.ACTION_ACCESSIBILITY_FOCUS);
                    logicalAnchorIndex = lastIndex;
                    logicalAnchorKey = stableKey(last);
                    lastLogicalMoveAt = SystemClock.uptimeMillis();
                    playTick();
                    speak(logicalLabel(last));
                }
            }
            handler.postDelayed(() -> {
                rapidFocusMove = false;
                wrapping = false;
            }, 700L);
        }, 200L);
    }

    private boolean scrollDirectional(AccessibilityNodeInfo root, boolean forward) {
        AccessibilityNodeInfo scrollable = findScrollable(root);
        if (scrollable == null) {
            return false;
        }
        return scrollable.performAction(forward
                ? AccessibilityNodeInfo.ACTION_SCROLL_FORWARD
                : AccessibilityNodeInfo.ACTION_SCROLL_BACKWARD);
    }

    private AccessibilityNodeInfo findScrollable(AccessibilityNodeInfo node) {
        if (node == null) {
            return null;
        }
        AccessibilityNodeInfo deepest = null;
        for (int i = 0; i < node.getChildCount(); i++) {
            AccessibilityNodeInfo found = findScrollable(node.getChild(i));
            if (found != null) {
                deepest = found;
            }
        }
        if (deepest != null) {
            return deepest;
        }
        return node.isScrollable() ? node : null;
    }

    private void playTick() {
        try {
            if (tickGenerator == null) {
                tickGenerator = new ToneGenerator(AudioManager.STREAM_MUSIC, 60);
            }
            tickGenerator.startTone(ToneGenerator.TONE_PROP_BEEP, 30);
        } catch (Exception ignored) {
        }
    }

    private void resetLogicalAnchor() {
        logicalAnchorIndex = -1;
        logicalAnchorKey = "";
        lastLogicalMoveAt = 0L;
    }

    private int findLogicalIndex(List<AccessibilityNodeInfo> nodes,
                                 AccessibilityNodeInfo focused) {
        if (focused == null) {
            return -1;
        }
        String focusedKey = stableKey(focused);
        for (int i = 0; i < nodes.size(); i++) {
            AccessibilityNodeInfo node = nodes.get(i);
            if (sameNode(node, focused)) {
                return i;
            }
            if (!focusedKey.isEmpty() && focusedKey.equals(stableKey(node))) {
                return i;
            }
        }
        return -1;
    }

    private String stableKey(AccessibilityNodeInfo node) {
        String viewId = node.getViewIdResourceName();
        CharSequence className = node.getClassName();
        String label = logicalLabel(node);
        return (viewId == null ? "" : viewId)
                + "|" + (className == null ? "" : className.toString())
                + "|" + (label == null ? "" : label.toLowerCase(Locale.US));
    }

    private void collectLogicalNodes(AccessibilityNodeInfo node,
                                     List<AccessibilityNodeInfo> nodes) {
        if (node == null || !node.isVisibleToUser()
                || nodes.size() >= MAX_LOGICAL_NODES) {
            return;
        }

        boolean childAdded = false;
        for (int i = 0; i < node.getChildCount(); i++) {
            int before = nodes.size();
            collectLogicalNodes(node.getChild(i), nodes);
            childAdded |= nodes.size() > before;
        }
        if (childAdded) {
            return;
        }

        boolean interactive = node.isClickable()
                || node.isFocusable()
                || node.isCheckable()
                || node.isEditable()
                || isActionable(node);
        boolean labeled = logicalLabel(node) != null;
        if (interactive || (labeled && node.getChildCount() == 0)) {
            addUniqueNode(nodes, node);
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
                        && bounds.height() <= screenHeight * 0.45f) {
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

    private boolean hasReadableLabel(AccessibilityNodeInfo node) {
        return logicalLabel(node) != null;
    }

    private String logicalLabel(AccessibilityNodeInfo node) {
        Set<String> values = new LinkedHashSet<>();
        collectLabels(node, 0, values);
        if (values.isEmpty()) {
            if (node.isClickable() || node.isFocusable() || isActionable(node)) {
                return fallbackLabel(node);
            }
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

    private String fallbackLabel(AccessibilityNodeInfo node) {
        CharSequence hint = node.getHintText();
        if (hint != null && hint.toString().trim().length() > 0) {
            return hint.toString().trim();
        }
        String viewId = node.getViewIdResourceName();
        if (viewId != null && !viewId.isEmpty()) {
            int slash = viewId.lastIndexOf('/');
            String name = slash >= 0 ? viewId.substring(slash + 1) : viewId;
            name = name.replace('_', ' ').trim();
            if (!name.isEmpty()) {
                return name;
            }
        }
        CharSequence packageName = node.getPackageName();
        if (packageName != null) {
            String name = packageName.toString();
            int dot = name.lastIndexOf('.');
            if (dot >= 0 && dot + 1 < name.length()) {
                return name.substring(dot + 1);
            }
        }
        return "আইটেম";
    }

    private void collectLabels(AccessibilityNodeInfo node, int depth,
                               Set<String> values) {
        if (node == null || depth > 4) {
            return;
        }
        addLabel(values, node.getText());
        addLabel(values, node.getContentDescription());
        addLabel(values, node.getHintText());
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

    private boolean isSuspended() {
        return readBoolean("readerSuspended", TalkBackSettledAccessibilityService.class)
                || readBoolean("suspended", MasumAccessibilityService.class);
    }

    private boolean readBoolean(String fieldName, Class<?> owner) {
        try {
            Field field = owner.getDeclaredField(fieldName);
            field.setAccessible(true);
            Object value = field.get(this);
            return value instanceof Boolean && (Boolean) value;
        } catch (Exception ignored) {
            return false;
        }
    }

    private void speak(String text) {
        if (text == null || text.trim().isEmpty()) {
            return;
        }
        try {
            Field field = MasumAccessibilityService.class.getDeclaredField("tts");
            field.setAccessible(true);
            Object engine = field.get(this);
            if (engine instanceof TextToSpeech) {
                TextToSpeech tts = (TextToSpeech) engine;
                tts.speak(text, TextToSpeech.QUEUE_FLUSH, null,
                        "masum-rapid-" + SystemClock.uptimeMillis());
            }
        } catch (Exception ignored) {
        }
    }

    @Override
    public void onDestroy() {
        clearPendingWork();
        shutdownTts();
        scrollHandler.removeCallbacksAndMessages(null);
        if (tickGenerator != null) {
            tickGenerator.release();
            tickGenerator = null;
        }
        super.onDestroy();
    }

    private void clearPendingWork() {
        Class<?> type = getClass();
        while (type != null && type != Object.class) {
            for (Field field : type.getDeclaredFields()) {
                String name = field.getName();
                if (!"focusHandler".equals(name)
                        && !"safetyHandler".equals(name)
                        && !"suspendHandler".equals(name)) {
                    continue;
                }
                try {
                    field.setAccessible(true);
                    Object value = field.get(this);
                    if (value instanceof Handler) {
                        ((Handler) value).removeCallbacksAndMessages(null);
                    }
                } catch (Exception ignored) {
                }
            }
            type = type.getSuperclass();
        }
        try {
            Field focus = MasumAccessibilityService.class.getDeclaredField("currentFocus");
            focus.setAccessible(true);
            focus.set(this, null);
        } catch (Exception ignored) {
        }
    }

    private void shutdownTts() {
        try {
            Field engine = MasumAccessibilityService.class.getDeclaredField("tts");
            engine.setAccessible(true);
            Object value = engine.get(this);
            if (value instanceof TextToSpeech) {
                TextToSpeech tts = (TextToSpeech) value;
                tts.stop();
                tts.shutdown();
            }
            engine.set(this, null);
        } catch (Exception ignored) {
        }
    }
}
