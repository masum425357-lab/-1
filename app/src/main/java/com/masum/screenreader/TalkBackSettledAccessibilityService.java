package com.masum.screenreader;

import android.os.SystemClock;
import android.view.accessibility.AccessibilityEvent;

/**
 * TalkBack-style settling layer.
 * Suppresses scroll/content announcements briefly after focus changes so the
 * focused item is spoken once instead of being interrupted by delayed events.
 */
public class TalkBackSettledAccessibilityService extends TalkBackStyleAccessibilityService {
    private static final long FOCUS_SETTLE_MS = 700L;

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
}
