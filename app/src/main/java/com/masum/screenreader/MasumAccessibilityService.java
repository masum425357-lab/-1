package com.masum.screenreader;

import android.accessibilityservice.AccessibilityService;
import android.accessibilityservice.AccessibilityGestureEvent;
import android.os.Handler;
import android.os.Looper;
import android.speech.tts.TextToSpeech;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class MasumAccessibilityService extends AccessibilityService {
    private static final long SAFETY_TIMEOUT_MS = 3 * 60 * 1000L;
    private static final long SAFETY_WARNING_MS = SAFETY_TIMEOUT_MS - 10 * 1000L;

    private final Handler safetyHandler = new Handler(Looper.getMainLooper());
    private final Runnable safetyWarning = () -> speak("দশ সেকেন্ড পর স্ক্রিন রিডার বন্ধ হবে", true);
    private final Runnable safetyShutdown = this::disableSelf;

    private TextToSpeech tts;
    private boolean ttsReady;
    private String lastSpoken = "";
    private long lastSpokenAt;
    private AccessibilityNodeInfo currentFocus;

    @Override
    protected void onServiceConnected() {
        super.onServiceConnected();
        tts = new TextToSpeech(this, status -> {
            if (status != TextToSpeech.SUCCESS) {
                return;
            }
            int result = tts.setLanguage(new Locale("bn", "BD"));
            if (result == TextToSpeech.LANG_MISSING_DATA || result == TextToSpeech.LANG_NOT_SUPPORTED) {
                tts.setLanguage(Locale.getDefault());
            }
            tts.setSpeechRate(0.95f);
            ttsReady = true;
            speak("মাসুম স্ক্রিন রিডার চালু হয়েছে, তিন মিনিট পর বন্ধ হবে", true);
        });

        safetyHandler.postDelayed(safetyWarning, SAFETY_WARNING_MS);
        safetyHandler.postDelayed(safetyShutdown, SAFETY_TIMEOUT_MS);
    }

    @Override
    public void onAccessibilityEvent(AccessibilityEvent event) {
        if (!ttsReady || event == null) {
            return;
        }

        int type = event.getEventType();
        if (type != AccessibilityEvent.TYPE_VIEW_HOVER_ENTER
                && type != AccessibilityEvent.TYPE_VIEW_FOCUSED
                && type != AccessibilityEvent.TYPE_VIEW_ACCESSIBILITY_FOCUSED
                && type != AccessibilityEvent.TYPE_WINDOW_STATE_CHANGED
                && type != AccessibilityEvent.TYPE_WINDOW_CONTENT_CHANGED) {
            return;
        }

        if (type == AccessibilityEvent.TYPE_WINDOW_STATE_CHANGED) {
            lastSpoken = "";
            CharSequence title = event.getText().isEmpty() ? null : event.getText().get(0);
            if (title != null && title.toString().trim().length() > 0) {
                String message = title.toString().trim();
                lastSpoken = message;
                lastSpokenAt = System.currentTimeMillis();
                speak(message, true);
            }
            return;
        }

        AccessibilityNodeInfo node = event.getSource();
        if (node == null) {
            node = getRootInActiveWindow();
        }
        if (node == null) {
            return;
        }

        currentFocus = node;
        announce(node);
    }

    @Override
    public boolean onGesture(AccessibilityGestureEvent gestureEvent) {
        switch (gestureEvent.getGestureId()) {
            case AccessibilityService.GESTURE_SWIPE_UP:
                return scroll(true);
            case AccessibilityService.GESTURE_SWIPE_DOWN:
                return scroll(false);
            case AccessibilityService.GESTURE_SWIPE_LEFT:
                return moveFocus(true);
            case AccessibilityService.GESTURE_SWIPE_RIGHT:
                return moveFocus(false);
            case AccessibilityService.GESTURE_DOUBLE_TAP:
                return activateFocused();
            default:
                return super.onGesture(gestureEvent);
        }
    }

    private boolean scroll(boolean forward) {
        AccessibilityNodeInfo root = getRootInActiveWindow();
        if (root == null) {
            return false;
        }

        AccessibilityNodeInfo node = currentFocus;
        if (node == null) {
            node = root;
        }

        while (node != null && !node.isScrollable()) {
            node = node.getParent();
        }

        if (node == null) {
            speak("স্ক্রল করার মতো কিছু নেই", true);
            return false;
        }

        boolean moved = node.performAction(
                forward ? AccessibilityNodeInfo.ACTION_SCROLL_FORWARD
                        : AccessibilityNodeInfo.ACTION_SCROLL_BACKWARD);
        if (!moved) {
            speak(forward ? "শেষ পর্যন্ত পৌঁছেছে" : "শুরুতে পৌঁছেছে", true);
        }
        return moved;
    }

    private boolean moveFocus(boolean forward) {
        AccessibilityNodeInfo root = getRootInActiveWindow();
        if (root == null) {
            return false;
        }

        List<AccessibilityNodeInfo> nodes = new ArrayList<>();
        collectFocusableNodes(root, nodes);
        if (nodes.isEmpty()) {
            return false;
        }

        int current = -1;
        if (currentFocus != null) {
            for (int i = 0; i < nodes.size(); i++) {
                if (nodes.get(i).equals(currentFocus)) {
                    current = i;
                    break;
                }
            }
        }

        int targetIndex;
        if (forward) {
            targetIndex = current < 0 ? 0 : Math.min(current + 1, nodes.size() - 1);
        } else {
            targetIndex = current < 0 ? nodes.size() - 1 : Math.max(current - 1, 0);
        }

        AccessibilityNodeInfo target = nodes.get(targetIndex);
        currentFocus = target;
        target.performAction(AccessibilityNodeInfo.ACTION_ACCESSIBILITY_FOCUS);
        announce(target);
        return true;
    }

    private boolean activateFocused() {
        AccessibilityNodeInfo node = currentFocus;
        while (node != null && !node.isClickable()) {
            node = node.getParent();
        }

        if (node == null) {
            speak("কোনো বাটন নির্বাচিত নেই", true);
            return false;
        }

        return node.performAction(AccessibilityNodeInfo.ACTION_CLICK);
    }

    private void announce(AccessibilityNodeInfo node) {
        String label = firstNonEmpty(node.getContentDescription(), node.getText());
        if (label == null) {
            return;
        }

        String role = describeRole(node);
        String message = role.isEmpty() ? label : label + ", " + role;
        long now = System.currentTimeMillis();
        if (message.equals(lastSpoken) && now - lastSpokenAt < 1200) {
            return;
        }

        lastSpoken = message;
        lastSpokenAt = now;
        speak(message, false);
    }

    private void collectFocusableNodes(AccessibilityNodeInfo node, List<AccessibilityNodeInfo> nodes) {
        if (node == null || !node.isVisibleToUser()) {
            return;
        }

        boolean hasLabel = firstNonEmpty(node.getContentDescription(), node.getText()) != null;
        if (hasLabel || node.isFocusable() || node.isClickable()) {
            nodes.add(node);
        }

        for (int i = 0; i < node.getChildCount(); i++) {
            collectFocusableNodes(node.getChild(i), nodes);
        }
    }

    private String describeRole(AccessibilityNodeInfo node) {
        CharSequence className = node.getClassName();
        if (className != null && className.toString().contains("EditText")) {
            return "এডিট বক্স";
        }
        if (node.isClickable()) {
            return "বাটন";
        }
        if (node.isCheckable()) {
            return "চেক বক্স";
        }
        return "";
    }

    private String firstNonEmpty(CharSequence... values) {
        for (CharSequence value : values) {
            if (value != null && value.toString().trim().length() > 0) {
                return value.toString().trim();
            }
        }
        return null;
    }

    private void speak(String text, boolean interrupt) {
        if (!ttsReady || tts == null) {
            return;
        }
        tts.speak(text, interrupt ? TextToSpeech.QUEUE_FLUSH : TextToSpeech.QUEUE_ADD,
                null, "masum-screen-reader");
    }

    @Override
    public void onInterrupt() {
        if (tts != null) {
            tts.stop();
        }
    }

    @Override
    public void onDestroy() {
        safetyHandler.removeCallbacks(safetyWarning);
        safetyHandler.removeCallbacks(safetyShutdown);
        if (tts != null) {
            tts.stop();
            tts.shutdown();
        }
        super.onDestroy();
    }
}
