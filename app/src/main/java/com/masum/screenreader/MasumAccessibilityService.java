package com.masum.screenreader;

import android.accessibilityservice.AccessibilityService;
import android.accessibilityservice.AccessibilityGestureEvent;
import android.speech.tts.TextToSpeech;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class MasumAccessibilityService extends AccessibilityService {
    private TextToSpeech tts;
    private boolean ttsReady;
    private String lastSpoken = "";
    private long lastSpokenAt;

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
            speak("মাসুম স্ক্রিন রিডার চালু হয়েছে");
        });
    }

    @Override
    public void onAccessibilityEvent(AccessibilityEvent event) {
        if (!ttsReady || event == null) {
            return;
        }

        int eventType = event.getEventType();
        if (eventType != AccessibilityEvent.TYPE_VIEW_ACCESSIBILITY_FOCUSED
                && eventType != AccessibilityEvent.TYPE_VIEW_FOCUSED) {
            return;
        }

        AccessibilityNodeInfo node = event.getSource();
        if (node == null) {
            return;
        }

        if (!node.isAccessibilityFocused() && !node.isFocused()) {
            return;
        }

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
        speak(message);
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

        AccessibilityNodeInfo node = findAccessibilityFocused(root);
        if (node == null) {
            node = root;
        }

        while (node != null && !node.isScrollable()) {
            node = node.getParent();
        }

        if (node == null) {
            speak("স্ক্রল করার মতো কিছু নেই");
            return false;
        }

        boolean moved = node.performAction(
                forward ? AccessibilityNodeInfo.ACTION_SCROLL_FORWARD
                        : AccessibilityNodeInfo.ACTION_SCROLL_BACKWARD);
        if (!moved) {
            speak(forward ? "শেষ পর্যন্ত পৌঁছেছে" : "শুরুতে পৌঁছেছে");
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

        AccessibilityNodeInfo focused = findAccessibilityFocused(root);
        int current = -1;
        if (focused != null) {
            for (int i = 0; i < nodes.size(); i++) {
                if (nodes.get(i).equals(focused)) {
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
        target.performAction(AccessibilityNodeInfo.ACTION_ACCESSIBILITY_FOCUS);
        String label = firstNonEmpty(target.getContentDescription(), target.getText());
        if (label == null) {
            label = "আইটেম " + (targetIndex + 1);
        }
        speak(describeRole(target).isEmpty() ? label : label + ", " + describeRole(target));
        return true;
    }

    private boolean activateFocused() {
        AccessibilityNodeInfo root = getRootInActiveWindow();
        if (root == null) {
            return false;
        }

        AccessibilityNodeInfo node = findAccessibilityFocused(root);
        while (node != null && !node.isClickable()) {
            node = node.getParent();
        }

        if (node == null) {
            speak("কোনো বাটন নির্বাচিত নেই");
            return false;
        }

        return node.performAction(AccessibilityNodeInfo.ACTION_CLICK);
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

    private AccessibilityNodeInfo findAccessibilityFocused(AccessibilityNodeInfo node) {
        if (node == null) {
            return null;
        }
        if (node.isAccessibilityFocused()) {
            return node;
        }
        for (int i = 0; i < node.getChildCount(); i++) {
            AccessibilityNodeInfo result = findAccessibilityFocused(node.getChild(i));
            if (result != null) {
                return result;
            }
        }
        return null;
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

    private void speak(String text) {
        if (!ttsReady || tts == null) {
            return;
        }
        tts.speak(text, TextToSpeech.QUEUE_FLUSH, null, "masum-screen-reader");
    }

    @Override
    public void onInterrupt() {
        if (tts != null) {
            tts.stop();
        }
    }

    @Override
    public void onDestroy() {
        if (tts != null) {
            tts.stop();
            tts.shutdown();
        }
        super.onDestroy();
    }
}
