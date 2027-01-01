package com.masum.screenreader;

import android.os.Handler;
import android.speech.tts.TextToSpeech;

import java.lang.reflect.Field;

public class LifecycleSafeTalkBackService extends TalkBackSettledAccessibilityService {
    @Override
    public void onDestroy() {
        clearPendingWork();
        shutdownTts();
        super.onDestroy();
    }

    private void clearPendingWork() {
        Class<?> type = getClass();
        while (type != null && type != Object.class) {
            for (Field field : type.getDeclaredFields()) {
                String name = field.getName();
                if (!"focusHandler".equals(name)
                        && !"safetyHandler".equals(name)
                        && !"suspendHandler".equals(name)) {
                    continue;
                }
                try {
                    field.setAccessible(true);
                    Object value = field.get(this);
                    if (value instanceof Handler) {
                        ((Handler) value).removeCallbacksAndMessages(null);
                    }
                } catch (Exception ignored) {
                }
            }
            type = type.getSuperclass();
        }

        try {
            Field focus = MasumAccessibilityService.class.getDeclaredField("currentFocus");
            focus.setAccessible(true);
            focus.set(this, null);
        } catch (Exception ignored) {
        }
    }

    private void shutdownTts() {
        try {
            Field engine = MasumAccessibilityService.class.getDeclaredField("tts");
            engine.setAccessible(true);
            Object value = engine.get(this);
            if (value instanceof TextToSpeech) {
                TextToSpeech tts = (TextToSpeech) value;
                tts.stop();
                tts.shutdown();
            }
            engine.set(this, null);
        } catch (Exception ignored) {
        }
    }
}
