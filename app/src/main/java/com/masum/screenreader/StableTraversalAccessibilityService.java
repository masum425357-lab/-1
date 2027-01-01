package com.masum.screenreader;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.SharedPreferences;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.speech.tts.TextToSpeech;
import android.util.Log;
import android.view.KeyEvent;
import android.view.accessibility.AccessibilityNodeInfo;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

/** Stable linear navigation that preserves position across automatic scrolling. */
public class StableTraversalAccessibilityService extends LifecycleSafeTalkBackService {
    private static final int SWIPE_LEFT = 3;
    private static final int SWIPE_RIGHT = 4;
    private static final int MAX_NODES = 2500;
    private static final int MAX_DEPTH = 40;
    private static final long SCROLL_SETTLE_MS = 360L;
    private static final long REPEAT_GUARD_MS = 520L;
    private static final String LOG_TAG = "MasumReader";

    private final Handler navigationHandler = new Handler(Looper.getMainLooper());
    private boolean scrollPending;
    private int pendingDirection;
    private int scrollRetries;
    private Rect anchorBounds = new Rect();
    private String anchorLabel = "";
    private String lastNodeKey = "";
    private long lastNavigationAt;

    @Override
    protected void onServiceConnected() {
        super.onServiceConnected();
        keepTouchExploration();
    }

    @Override
    public boolean onKeyEvent(KeyEvent event) {
        SharedPreferences prefs = getSharedPreferences(SettingsActivity.PREFS_NAME, MODE_PRIVATE);
        int next = prefs.getInt(SettingsActivity.KEY_SHORTCUT_NEXT, -1);
        int previous = prefs.getInt(SettingsActivity.KEY_SHORTCUT_PREVIOUS, -1);
        int keyCode = event.getKeyCode();

        if (next != -1 && keyCode == next) {
            if (event.getAction() == KeyEvent.ACTION_DOWN && event.getRepeatCount() == 0) {
                navigateStable(true);
            }
            return true;
        }
        if (previous != -1 && keyCode == previous) {
            if (event.getAction() == KeyEvent.ACTION_DOWN && event.getRepeatCount() == 0) {
                navigateStable(false);
            }
            return true;
        }
        return super.onKeyEvent(event);
    }

    @Override
    public boolean onGesture(int gestureId) {
        try {
            if (gestureId == SWIPE_RIGHT || gestureId == SWIPE_LEFT) {
                boolean forward = gestureId == SWIPE_RIGHT;
                boolean handled = handleReadingModeGesture(forward) || navigateStable(forward);
                keepTouchExploration();
                navigationHandler.postDelayed(this::keepTouchExploration, 80L);
                return handled;
            }
            return super.onGesture(gestureId);
        } catch (Throwable error) {
            Log.e(LOG_TAG, "Gesture handling failed", error);
            keepTouchExploration();
            return false;
        }
    }

    private boolean handleReadingModeGesture(boolean forward) {
        try {
            Field modeField = TalkBackSettledAccessibilityService.class
                    .getDeclaredField("readingMode");
            modeField.setAccessible(true);
            Object mode = modeField.get(this);
            if (mode == null || "ALL".equals(mode.toString())) {
                return false;
            }
            Method move = TalkBackSettledAccessibilityService.class
                    .getDeclaredMethod("moveByReadingMode", boolean.class);
            move.setAccessible(true);
            Object result = move.invoke(this, forward);
            return result instanceof Boolean && (Boolean) result;
        } catch (Exception ignored) {
            return false;
        }
    }

    private boolean navigateStable(boolean forward) {
        long now = SystemClock.uptimeMillis();
        if (scrollPending) {
            if (now - lastNavigationAt < REPEAT_GUARD_MS) {
                return true;
            }
            scrollPending = false;
        }
        lastNavigationAt = now;

        AccessibilityNodeInfo root = getRootInActiveWindow();
        if (root == null) {
            return false;
        }

        List<AccessibilityNodeInfo> nodes = collectNodes(root);
        if (nodes.isEmpty()) {
            speakStable("পড়ার মতো কিছু পাওয়া যায়নি");
            return false;
        }

        AccessibilityNodeInfo focused = root.findFocus(AccessibilityNodeInfo.FOCUS_ACCESSIBILITY);
        int current = indexOfFocused(nodes, focused);
        if (current < 0 && !lastNodeKey.isEmpty()) {
            current = indexOfKey(nodes, lastNodeKey);
        }

        int step = forward ? 1 : -1;
        int start = current < 0 ? (forward ? 0 : nodes.size() - 1) : current + step;
        AccessibilityNodeInfo target = nextReadable(nodes, start, step);
        if (target != null) {
            focusNode(target);
            return true;
        }

        AccessibilityNodeInfo anchor = focused != null ? focused : (current >= 0 ? nodes.get(current) : null);
        rememberAnchor(anchor);
        if (scrollForNavigation(anchor, forward)) {
            scrollPending = true;
            pendingDirection = forward ? 1 : -1;
            scrollRetries = 0;
            navigationHandler.removeCallbacksAndMessages(null);
            navigationHandler.postDelayed(this::focusAfterScroll, SCROLL_SETTLE_MS);
            return true;
        }

        announceEdge(forward);
        return false;
    }

    private void focusAfterScroll() {
        AccessibilityNodeInfo root = getRootInActiveWindow();
        if (root == null) {
            scrollPending = false;
            return;
        }

        List<AccessibilityNodeInfo> nodes = collectNodes(root);
        AccessibilityNodeInfo target = findAfterAnchor(nodes, pendingDirection > 0);
        if (target == null && scrollRetries < 2) {
            scrollRetries++;
            navigationHandler.postDelayed(this::focusAfterScroll, 260L);
            return;
        }
        if (target == null) {
            scrollPending = false;
            announceEdge(pendingDirection > 0);
            return;
        }
        scrollPending = false;
        focusNode(target);
    }

    private void focusNode(AccessibilityNodeInfo node) {
        if (node == null) {
            return;
        }
        boolean moved = node.performAction(AccessibilityNodeInfo.ACTION_ACCESSIBILITY_FOCUS);
        if (!moved) {
            return;
        }

        lastNodeKey = keyFor(node);
        keepTouchExploration();

        String label = labelFor(node);
        if (!label.isEmpty()) {
            speakStable(label);
        }
    }

    private AccessibilityNodeInfo nextReadable(List<AccessibilityNodeInfo> nodes, int start, int step) {
        for (int i = start; i >= 0 && i < nodes.size(); i += step) {
            AccessibilityNodeInfo node = nodes.get(i);
            if (node.isVisibleToUser() && !labelFor(node).isEmpty()) {
                return node;
            }
        }
        return null;
    }

    private AccessibilityNodeInfo findAfterAnchor(List<AccessibilityNodeInfo> nodes, boolean forward) {
        if (forward) {
            AccessibilityNodeInfo fallback = null;
            for (AccessibilityNodeInfo node : nodes) {
                if (!node.isVisibleToUser() || labelFor(node).isEmpty()) {
                    continue;
                }
                Rect bounds = new Rect();
                node.getBoundsInScreen(bounds);
                if (fallback == null) {
                    fallback = node;
                }
                boolean belowAnchor = bounds.top >= anchorBounds.top + 4;
                boolean different = !keyFor(node).equals(anchorLabel);
                if (belowAnchor && different) {
                    return node;
                }
            }
            return fallback;
        }

        AccessibilityNodeInfo fallback = null;
        for (int i = nodes.size() - 1; i >= 0; i--) {
            AccessibilityNodeInfo node = nodes.get(i);
            if (!node.isVisibleToUser() || labelFor(node).isEmpty()) {
                continue;
            }
            Rect bounds = new Rect();
            node.getBoundsInScreen(bounds);
            if (fallback == null) {
                fallback = node;
            }
            boolean aboveAnchor = bounds.bottom <= anchorBounds.bottom - 4;
            boolean different = !keyFor(node).equals(anchorLabel);
            if (aboveAnchor && different) {
                return node;
            }
        }
        return fallback;
    }

    private void rememberAnchor(AccessibilityNodeInfo anchor) {
        anchorBounds.setEmpty();
        anchorLabel = "";
        if (anchor == null) {
            return;
        }
        anchor.getBoundsInScreen(anchorBounds);
        anchorLabel = keyFor(anchor);
    }

    private boolean scrollForNavigation(AccessibilityNodeInfo anchor, boolean forward) {
        AccessibilityNodeInfo scrollable = nearestScrollable(anchor);
        if (scrollable == null) {
            scrollable = largestScrollable(getRootInActiveWindow());
        }
        if (scrollable == null) {
            return false;
        }
        return scrollable.performAction(forward
                ? AccessibilityNodeInfo.ACTION_SCROLL_FORWARD
                : AccessibilityNodeInfo.ACTION_SCROLL_BACKWARD);
    }

    private AccessibilityNodeInfo nearestScrollable(AccessibilityNodeInfo node) {
        AccessibilityNodeInfo current = node;
        int depth = 0;
        while (current != null && depth++ < 12) {
            if (current.isScrollable()) {
                return current;
            }
            current = current.getParent();
        }
        return null;
    }

    private AccessibilityNodeInfo largestScrollable(AccessibilityNodeInfo root) {
        List<AccessibilityNodeInfo> all = new ArrayList<>();
        collectScrollables(root, all, 0);
        AccessibilityNodeInfo best = null;
        long bestArea = 0;
        for (AccessibilityNodeInfo node : all) {
            Rect bounds = new Rect();
            node.getBoundsInScreen(bounds);
            long area = (long) bounds.width() * bounds.height();
            if (area > bestArea) {
                bestArea = area;
                best = node;
            }
        }
        return best;
    }

    private void collectScrollables(AccessibilityNodeInfo node, List<AccessibilityNodeInfo> out, int depth) {
        if (node == null || depth > MAX_DEPTH) {
            return;
        }
        if (node.isScrollable() && node.isVisibleToUser()) {
            out.add(node);
        }
        for (int i = 0; i < node.getChildCount(); i++) {
            collectScrollables(node.getChild(i), out, depth + 1);
        }
    }

    private List<AccessibilityNodeInfo> collectNodes(AccessibilityNodeInfo root) {
        List<AccessibilityNodeInfo> nodes = new ArrayList<>();
        collectReadable(root, nodes, 0);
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
        return nodes;
    }

    private void collectReadable(AccessibilityNodeInfo node, List<AccessibilityNodeInfo> out, int depth) {
        if (node == null || depth > MAX_DEPTH || out.size() >= MAX_NODES) {
            return;
        }
        if (node.isVisibleToUser()) {
            String label = labelFor(node);
            if (!label.isEmpty() && isCompact(node)) {
                addUnique(out, node);
                return;
            }
        }
        for (int i = 0; i < node.getChildCount(); i++) {
            collectReadable(node.getChild(i), out, depth + 1);
        }
    }

    private boolean isCompact(AccessibilityNodeInfo node) {
        Rect bounds = new Rect();
        node.getBoundsInScreen(bounds);
        int screenHeight = getResources().getDisplayMetrics().heightPixels;
        return bounds.width() > 0 && bounds.height() > 0
                && bounds.height() <= screenHeight * 0.60f;
    }

    private String labelFor(AccessibilityNodeInfo node) {
        if (node == null) {
            return "";
        }

        CharSequence text = node.getText();
        if (text != null && text.toString().trim().length() > 0) {
            return text.toString().trim();
        }
        CharSequence description = node.getContentDescription();
        if (description != null && description.toString().trim().length() > 0) {
            return description.toString().trim();
        }
        StringBuilder childText = new StringBuilder();
        for (int i = 0; i < node.getChildCount(); i++) {
            AccessibilityNodeInfo child = node.getChild(i);
            if (child == null) {
                continue;
            }
            CharSequence childValue = child.getText();
            if (childValue != null && childValue.toString().trim().length() > 0) {
                if (childText.length() > 0) {
                    childText.append(", ");
                }
                childText.append(childValue.toString().trim());
            }
        }
        return childText.toString();
    }

    private void addUnique(List<AccessibilityNodeInfo> nodes, AccessibilityNodeInfo candidate) {
        if (candidate == null) {
            return;
        }
        String key = keyFor(candidate);
        for (AccessibilityNodeInfo existing : nodes) {
            if (key.equals(keyFor(existing))) {
                return;
            }
        }
        nodes.add(candidate);
    }

    private int indexOfFocused(List<AccessibilityNodeInfo> nodes, AccessibilityNodeInfo focused) {
        if (focused == null) {
            return -1;
        }
        Rect focusBounds = new Rect();
        focused.getBoundsInScreen(focusBounds);
        for (int i = 0; i < nodes.size(); i++) {
            AccessibilityNodeInfo node = nodes.get(i);
            if (node.equals(focused)) {
                return i;
            }
            Rect bounds = new Rect();
            node.getBoundsInScreen(bounds);
            if (bounds.equals(focusBounds) && keyFor(node).equals(keyFor(focused))) {
                return i;
            }
        }
        return -1;
    }

    private int indexOfKey(List<AccessibilityNodeInfo> nodes, String key) {
        for (int i = 0; i < nodes.size(); i++) {
            if (key.equals(keyFor(nodes.get(i)))) {
                return i;
            }
        }
        return -1;
    }

    private String keyFor(AccessibilityNodeInfo node) {
        if (node == null) {
            return "";
        }
        Rect bounds = new Rect();
        node.getBoundsInScreen(bounds);
        String viewId = node.getViewIdResourceName();
        return (viewId == null ? "" : viewId) + "|" + labelFor(node)
                + "|" + bounds.left + "," + bounds.top + "," + bounds.right + "," + bounds.bottom;
    }

    private void announceEdge(boolean forward) {
        speakStable(forward ? "তালিকার শেষ" : "তালিকার শুরু");
    }

    private void keepTouchExploration() {
        try {
            AccessibilityServiceInfo info = getServiceInfo();
            if (info == null) {
                return;
            }
            int flag = AccessibilityServiceInfo.FLAG_REQUEST_TOUCH_EXPLORATION_MODE;
            if ((info.flags & flag) == 0) {
                info.flags |= flag;
                setServiceInfo(info);
            }
        } catch (Throwable error) {
            Log.e(LOG_TAG, "Could not restore touch exploration", error);
        }
    }

    private void speakStable(String text) {
        try {
            Field field = MasumAccessibilityService.class.getDeclaredField("tts");
            field.setAccessible(true);
            Object engine = field.get(this);
            if (engine instanceof TextToSpeech) {
                ((TextToSpeech) engine).speak(text, TextToSpeech.QUEUE_FLUSH, null,
                        "stable-" + SystemClock.uptimeMillis());
            }
        } catch (Exception error) {
            Log.e(LOG_TAG, "Speech failed", error);
        }
    }
}