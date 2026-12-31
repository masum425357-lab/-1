package com.masum.screenreader;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.speech.tts.TextToSpeech;
import android.view.KeyEvent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;

import java.lang.reflect.Field;

/**
 * TalkBack-style settling layer.
 * Suppresses scroll/content announcements briefly after focus changes so the
 * focused item is spoken once instead of being interrupted by delayed events.
 */
public class TalkBackSettledAccessibilityService extends TalkBackStyleAccessibilityService {
    private static final long FOCUS_SETTLE_MS = 150L;
    private static final long SUSPEND_LONG_PRESS_MS = 600L;

    private long lastFocusEventAt;
    private boolean readerSuspended;
    private int heldSuspendKey = -1;
    private boolean suspendLongPressFired;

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
