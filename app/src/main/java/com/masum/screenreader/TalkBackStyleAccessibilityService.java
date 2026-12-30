package com.masum.screenreader;

import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;

import java.util.ArrayList;
import java.util.List;

public class TalkBackStyleAccessibilityService extends MasumAccessibilityService {
    private static final long HOVER_FOCUS_WINDOW_MS = 1200L;
    private static final int MAX_LEGACY_NODES = 500;

    private static final int LEGACY_SWIPE_UP = 1;
    private static final int LEGACY_SWIPE_DOWN = 2;
    private static final int LEGACY_SWIPE_LEFT = 3;
    private static final int LEGACY_SWIPE_RIGHT = 4;
    private static final int LEGACY_DOUBLE_TAP = 5;

    private static final int API_30_DOUBLE_TAP = 17;
    private static final int API_30_DOUBLE_TAP_AND_HOLD = 18;
    private static final int API_30_TWO_FINGER_SWIPE_UP = 25;
    private static final int API_30_TWO_FINGER_SWIPE_DOWN = 26;

    private final Handler focusHandler = new Handler(Looper.getMainLooper());
    private long lastHoverAt;
    private String lastHoverKey = "";
    private boolean internalFocusMove;

    @Override
    public void onAccessibilityEvent(AccessibilityEvent event) {
        if (event == null) {
            return;
        }

        int type = event.getEventType();
        long now = SystemClock.uptimeMillis();

        if (type == AccessibilityEvent.TYPE_VIEW_HOVER_ENTER) {
            lastHoverAt = now;
            AccessibilityNodeInfo node = event.getSource();
            if (node != null) {
                lastHoverKey = nodeKey(node);
                node.performAction(AccessibilityNodeInfo.ACTION_ACCESSIBILITY_FOCUS);
            }
        }

        if (type == AccessibilityEvent.TYPE_VIEW_ACCESSIBILITY_FOCUSED && !internalFocusMove) {
            AccessibilityNodeInfo node = event.getSource();
            if (node == null || now - lastHoverAt > HOVER_FOCUS_WINDOW_MS
                    || !lastHoverKey.equals(nodeKey(node))) {
                return;
            }
        }

        if (type == AccessibilityEvent.TYPE_VIEW_TEXT_CHANGED) {
            AccessibilityNodeInfo source = event.getSource();
            AccessibilityNodeInfo root = getRootInActiveWindow();
            AccessibilityNodeInfo input = root == null
                    ? null
                    : root.findFocus(AccessibilityNodeInfo.FOCUS_INPUT);
            if (source == null || input == null || !sameNode(source, input)) {
                return;
            }
        }

        super.onAccessibilityEvent(event);
    }

    @Override
    public boolean onGesture(int gestureId) {
        switch (gestureId) {
            case LEGACY_SWIPE_RIGHT:
                return moveAccessibilityFocus(true);
            case LEGACY_SWIPE_LEFT:
                return moveAccessibilityFocus(false);
            case LEGACY_DOUBLE_TAP:
                return clickAccessibilityFocus();
            case API_30_DOUBLE_TAP:
                return clickAccessibilityFocus();
            case LEGACY_SWIPE_DOWN:
                return scrollAccessibilityFocus(true);
            case LEGACY_SWIPE_UP:
                return scrollAccessibilityFocus(false);
            default:
                break;
        }

        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.R) {
            if (gestureId == API_30_DOUBLE_TAP
                    || gestureId == API_30_DOUBLE_TAP_AND_HOLD
                    || gestureId == API_30_TWO_FINGER_SWIPE_UP
                    || gestureId == API_30_TWO_FINGER_SWIPE_DOWN) {
                return false;
            }
        }
        return super.onGesture(gestureId);
    }

    private boolean moveAccessibilityFocus(boolean forward) {
        AccessibilityNodeInfo root = getRootInActiveWindow();
        if (root == null) {
            return false;
        }

        List<AccessibilityNodeInfo> nodes = new ArrayList<>();
        collectFocusableNodes(root, nodes);
        if (nodes.isEmpty()) {
            return false;
        }

        AccessibilityNodeInfo focused = findAccessibilityFocus(root);
        int current = -1;
        for (int i = 0; i < nodes.size(); i++) {
            if (focused != null && sameNode(nodes.get(i), focused)) {
                current = i;
                break;
            }
        }

        int next = forward
                ? (current < 0 ? 0 : Math.min(current + 1, nodes.size() - 1))
                : (current < 0 ? nodes.size() - 1 : Math.max(current - 1, 0));

        internalFocusMove = true;
        boolean moved = nodes.get(next).performAction(AccessibilityNodeInfo.ACTION_ACCESSIBILITY_FOCUS);
        focusHandler.postDelayed(() -> internalFocusMove = false, 700L);
        return moved;
    }

    private boolean clickAccessibilityFocus() {
        AccessibilityNodeInfo node = findAccessibilityFocus(getRootInActiveWindow());
        while (node != null && !node.isClickable()) {
            node = node.getParent();
        }
        return node != null && node.performAction(AccessibilityNodeInfo.ACTION_CLICK);
    }

    private boolean scrollAccessibilityFocus(boolean forward) {
        AccessibilityNodeInfo node = findAccessibilityFocus(getRootInActiveWindow());
        if (node == null) {
            node = getRootInActiveWindow();
        }
        while (node != null && !node.isScrollable()) {
            node = node.getParent();
        }
        if (node == null) {
            return false;
        }
        boolean moved = node.performAction(forward
                ? AccessibilityNodeInfo.ACTION_SCROLL_FORWARD
                : AccessibilityNodeInfo.ACTION_SCROLL_BACKWARD);
        if (moved) {
            focusHandler.postDelayed(() -> moveAccessibilityFocus(forward), 180L);
        }
        return moved;
    }

    private void collectFocusableNodes(AccessibilityNodeInfo node, List<AccessibilityNodeInfo> nodes) {
        if (node == null || !node.isVisibleToUser() || nodes.size() >= MAX_LEGACY_NODES) {
            return;
        }

        if (node.isFocusable() || node.isClickable() || node.isEditable()
                || node.isAccessibilityFocused()) {
            nodes.add(node);
        }

        for (int i = 0; i < node.getChildCount() && nodes.size() < MAX_LEGACY_NODES; i++) {
            collectFocusableNodes(node.getChild(i), nodes);
        }
    }

    private AccessibilityNodeInfo findAccessibilityFocus(AccessibilityNodeInfo node) {
        if (node == null) {
            return null;
        }
        if (node.isAccessibilityFocused()) {
            return node;
        }
        for (int i = 0; i < node.getChildCount(); i++) {
            AccessibilityNodeInfo focused = findAccessibilityFocus(node.getChild(i));
            if (focused != null) {
                return focused;
            }
        }
        return null;
    }

    private boolean sameNode(AccessibilityNodeInfo first, AccessibilityNodeInfo second) {
        return first != null && second != null && nodeKey(first).equals(nodeKey(second));
    }

    private String nodeKey(AccessibilityNodeInfo node) {
        if (node == null) {
            return "";
        }
        String viewId = node.getViewIdResourceName();
        if (viewId == null) {
            viewId = "";
        }
        Rect bounds = new Rect();
        node.getBoundsInScreen(bounds);
        return viewId + ":" + bounds.flattenToString();
    }
}
