from pathlib import Path

p = Path('app/src/main/java/com/masum/screenreader/MasumAccessibilityService.java')
s = p.read_text()

start = s.index('    private void initializeTts(String engine) {')
end = s.index('    private boolean isBengaliText', start)
initialize = '''    private void initializeTts(String engine) {
        if (tts != null) {
            tts.shutdown();
            tts = null;
        }
        ttsReady = false;
        lastTtsLanguage = "";
        tts = new TextToSpeech(this, status -> {
            if (status != TextToSpeech.SUCCESS || tts == null) {
                if (engine != null) {
                    initializeTts(null);
                }
                return;
            }
            tts.setAudioAttributes(new AudioAttributes.Builder()
                    .setUsage(AudioAttributes.USAGE_ASSISTANCE_ACCESSIBILITY)
                    .setContentType(AudioAttributes.CONTENT_TYPE_SPEECH)
                    .build());
            applyIndianBengaliVoice();
            applySpeechSettings();
            ttsReady = true;
            speak("মাসুম স্ক্রিন রিডার চালু হয়েছে, তিন মিনিট পর বন্ধ হবে", true);
        }, engine);
    }

    private void applyIndianBengaliVoice() {
        if (tts == null || "bn-IN".equals(lastTtsLanguage)) {
            return;
        }
        int result = tts.setLanguage(new Locale("bn", "IN"));
        if (result == TextToSpeech.LANG_MISSING_DATA
                || result == TextToSpeech.LANG_NOT_SUPPORTED) {
            return;
        }
        android.speech.tts.Voice fallback = null;
        android.speech.tts.Voice female = null;
        android.speech.tts.Voice femaleOffline = null;
        java.util.Set<android.speech.tts.Voice> voices = tts.getVoices();
        if (voices != null) {
            for (android.speech.tts.Voice voice : voices) {
                Locale locale = voice.getLocale();
                if (!"bn".equals(locale.getLanguage()) || !"IN".equals(locale.getCountry())) {
                    continue;
                }
                String name = voice.getName() == null
                        ? "" : voice.getName().toLowerCase(Locale.US);
                boolean isFemale = name.contains("female")
                        || name.contains("bnf")
                        || name.contains("bn-in-x-bnf");
                if (isFemale && !voice.isNetworkConnectionRequired()) {
                    femaleOffline = voice;
                    break;
                }
                if (isFemale && female == null) {
                    female = voice;
                }
                if (!isFemale && fallback == null) {
                    fallback = voice;
                }
            }
        }
        android.speech.tts.Voice best = femaleOffline != null
                ? femaleOffline : (female != null ? female : fallback);
        if (best != null) {
            tts.setVoice(best);
        }
        lastTtsLanguage = "bn-IN";
    }

'''
s = s[:start] + initialize + s[end:]

start = s.index('    private void applyLanguageForText(String text) {')
end = s.index('    private void applySpeechSettings()', start)
language = '''    private void applyLanguageForText(String text) {
        applyIndianBengaliVoice();
    }

'''
s = s[:start] + language + s[end:]
p.write_text(s)

p2 = Path('app/src/main/java/com/masum/screenreader/TalkBackStyleAccessibilityService.java')
s2 = p2.read_text()

old_lang = '''    private void applyPreferredLanguage(TextToSpeech engine) {
        int result = engine.setLanguage(new Locale("bn", "IN"));
        if (result == TextToSpeech.LANG_MISSING_DATA
                || result == TextToSpeech.LANG_NOT_SUPPORTED) {
            result = engine.setLanguage(new Locale("bn", "BD"));
        }
        if (result == TextToSpeech.LANG_MISSING_DATA
                || result == TextToSpeech.LANG_NOT_SUPPORTED) {
            engine.setLanguage(Locale.getDefault());
            return;
        }
        selectFemaleVoice(engine);
    }
'''
new_lang = '''    private void applyPreferredLanguage(TextToSpeech engine) {
        int result = engine.setLanguage(new Locale("bn", "IN"));
        if (result == TextToSpeech.LANG_MISSING_DATA
                || result == TextToSpeech.LANG_NOT_SUPPORTED) {
            engine.setLanguage(Locale.getDefault());
            return;
        }
        selectFemaleVoice(engine);
    }
'''
s2 = s2.replace(old_lang, new_lang, 1)

old_voice = '''                Locale locale = voice.getLocale();
                if (locale == null || !"bn".equals(locale.getLanguage())) {
                    continue;
                }
'''
new_voice = '''                Locale locale = voice.getLocale();
                if (locale == null
                        || !"bn".equals(locale.getLanguage())
                        || !"IN".equals(locale.getCountry())) {
                    continue;
                }
'''
s2 = s2.replace(old_voice, new_voice, 1)
p2.write_text(s2)
print('Indian Bengali female voice applied (bn-IN only)')
