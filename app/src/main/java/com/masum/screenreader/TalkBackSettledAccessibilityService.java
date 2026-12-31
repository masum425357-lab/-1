package com.masum.screenreader;

import android.content.SharedPreferences;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;

/**
 * TalkBack-style settling layer.
 * Suppresses scroll/content announcements briefly after focus changes so the
 * focused item is spoken once instead of being interrupted by delayed events.
 */
public class TalkBackSettledAccessibilityService extends TalkBackStyleAccessibilityService {
    private static final long FOCUS_SETTLE_MS = 150L;

    private long lastFocusEventAt;

    @Override
    public void onAccessibilityEvent(AccessibilityEvent event) {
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
    public boolean onKeyEvent(KeyEvent event) {
        if (event.getAction() == KeyEvent.ACTION_DOWN && event.getRepeatCount() == 0) {
            SharedPreferences prefs =
                    getSharedPreferences(SettingsActivity.PREFS_NAME, MODE_PRIVATE);
            int clickKey = prefs.getInt(SettingsActivity.KEY_SHORTCUT_CLICK, -1);
            if (clickKey != -1 && event.getKeyCode() == clickKey) {
                return clickFocusedItem();
            }
        }
        return super.onKeyEvent(event);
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
}
