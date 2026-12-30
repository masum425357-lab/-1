package com.masum.screenreader;

import android.os.SystemClock;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;

public class TalkBackStyleAccessibilityService extends MasumAccessibilityService {
    private static final long HOVER_FOCUS_WINDOW_MS = 1200L;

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
}
