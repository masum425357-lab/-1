package com.masum.screenreader;

import android.os.Build;
import android.os.SystemClock;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;

public class TalkBackStyleAccessibilityService extends MasumAccessibilityService {
    private static final long HOVER_FOCUS_WINDOW_MS = 1200L;
    private static final int API_30_DOUBLE_TAP = 17;
    private static final int API_30_DOUBLE_TAP_AND_HOLD = 18;
    private static final int API_30_TWO_FINGER_SWIPE_UP = 25;
    private static final int API_30_TWO_FINGER_SWIPE_DOWN = 26;

    private long lastHoverAt;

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
                node.performAction(AccessibilityNodeInfo.ACTION_ACCESSIBILITY_FOCUS);
            }
        }

        if (type == AccessibilityEvent.TYPE_VIEW_ACCESSIBILITY_FOCUSED
                && now - lastHoverAt > HOVER_FOCUS_WINDOW_MS) {
            return;
        }

        super.onAccessibilityEvent(event);
    }

    @Override
    public boolean onGesture(int gestureId) {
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
}
