package com.masum.screenreader;

import android.accessibilityservice.AccessibilityService;
import android.speech.tts.TextToSpeech;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;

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

        AccessibilityNodeInfo node = event.getSource();
        if (node == null) {
            return;
        }

        String label = firstNonEmpty(
                node.getContentDescription(),
                node.getText(),
                event.getText().isEmpty() ? null : event.getText().get(0)
        );

        if (label == null || label.trim().isEmpty()) {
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
