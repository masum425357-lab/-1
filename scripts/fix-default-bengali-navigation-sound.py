# Applies default Indian Bengali female voice and navigation tick sound.
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
JAVA = ROOT / 'app/src/main/java/com/masum/screenreader/TalkBackStyleAccessibilityService.java'
SETTINGS = ROOT / 'app/src/main/java/com/masum/screenreader/SettingsActivity.java'
LAYOUT = ROOT / 'app/src/main/res/layout/activity_settings.xml'
STRINGS = ROOT / 'app/src/main/res/values/strings.xml'


def patch_talkback():
    text = JAVA.read_text()
    if 'MASUM_BN_IN_NAV_SOUND_V1' in text:
        return False

    start = text.index('    private void applyPreferredLanguage(TextToSpeech engine) {')
    end = text.index('    private void selectFemaleVoice(TextToSpeech engine) {', start)
    method = '''    // MASUM_BN_IN_NAV_SOUND_V1
    private void applyPreferredLanguage(TextToSpeech engine) {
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
    text = text[:start] + method + text[end:]

    anchor = '    private void sayNode(AccessibilityNodeInfo node) {'
    tick = '''    private void playNavigationTick() {
        SharedPreferences p = getSharedPreferences(
                SettingsActivity.PREFS_NAME, MODE_PRIVATE);
        if (!p.getBoolean(SettingsActivity.KEY_NAVIGATION_SOUND, true)) {
            return;
        }
        try {
            if (tickGenerator == null) {
                tickGenerator = new ToneGenerator(AudioManager.STREAM_MUSIC, 35);
            }
            tickGenerator.startTone(ToneGenerator.TONE_PROP_ACK, 35);
        } catch (Exception ignored) {
        }
    }

'''
    text = text.replace(anchor, tick + anchor, 1)

    old_target = '''                    sayNode(target);
                    return true;'''
    new_target = '''                    playNavigationTick();
                    sayNode(target);
                    return true;'''
    if old_target not in text:
        raise SystemExit('Could not find next/previous focus success block')
    text = text.replace(old_target, new_target, 1)

    old_first = '''                    sayNode(first);'''
    new_first = '''                    playNavigationTick();
                    sayNode(first);'''
    if old_first not in text:
        raise SystemExit('Could not find post-scroll focus success block')
    text = text.replace(old_first, new_first, 1)

    JAVA.write_text(text)
    return True


def patch_settings():
    text = SETTINGS.read_text()
    if 'KEY_NAVIGATION_SOUND' in text:
        return False

    text = text.replace(
        '    public static final String KEY_READING_MODE = "reading_mode";\n',
        '    public static final String KEY_READING_MODE = "reading_mode";\n'
        '    public static final String KEY_NAVIGATION_SOUND = "navigation_sound";\n',
        1)
    text = text.replace(
        '    private CheckBox announceWindowTitles;\n',
        '    private CheckBox announceWindowTitles;\n'
        '    private CheckBox navigationSound;\n',
        1)
    text = text.replace(
        '        announceWindowTitles = findViewById(R.id.announce_window_titles);\n',
        '        announceWindowTitles = findViewById(R.id.announce_window_titles);\n'
        '        navigationSound = findViewById(R.id.navigation_sound);\n',
        1)
    text = text.replace(
        '        announceWindowTitles.setChecked(prefs.getBoolean(KEY_ANNOUNCE_WINDOW_TITLES, true));\n',
        '        announceWindowTitles.setChecked(prefs.getBoolean(KEY_ANNOUNCE_WINDOW_TITLES, true));\n'
        '        navigationSound.setChecked(prefs.getBoolean(KEY_NAVIGATION_SOUND, true));\n',
        1)
    text = text.replace(
        '                .putBoolean(KEY_ANNOUNCE_WINDOW_TITLES, announceWindowTitles.isChecked())\n',
        '                .putBoolean(KEY_ANNOUNCE_WINDOW_TITLES, announceWindowTitles.isChecked())\n'
        '                .putBoolean(KEY_NAVIGATION_SOUND, navigationSound.isChecked())\n',
        1)
    text = text.replace(
        '        announceWindowTitles.setChecked(true);\n',
        '        announceWindowTitles.setChecked(true);\n'
        '        navigationSound.setChecked(true);\n',
        1)
    SETTINGS.write_text(text)
    return True


def patch_layout():
    text = LAYOUT.read_text()
    if 'navigation_sound' in text:
        return False
    anchor = '''        <CheckBox
            android:id="@+id/announce_window_titles"
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:text="@string/announce_window_titles"
            android:textSize="16sp" />
'''
    addition = anchor + '''
        <CheckBox
            android:id="@+id/navigation_sound"
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:layout_marginTop="24dp"
            android:text="@string/navigation_sound"
            android:textSize="18sp" />

        <TextView
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:text="@string/navigation_sound_hint"
            android:textSize="14sp" />
'''
    if anchor not in text:
        raise SystemExit('Could not find settings layout anchor')
    LAYOUT.write_text(text.replace(anchor, addition, 1))
    return True


def patch_strings():
    text = STRINGS.read_text()
    if 'name="navigation_sound"' in text:
        return False
    addition = '''    <string name="navigation_sound">সাউন্ড</string>
    <string name="navigation_sound_hint">পরের বা আগের আইটেমে গেলে টিক শব্দ হবে</string>
</resources>'''
    if '</resources>' not in text:
        raise SystemExit('Could not find strings closing tag')
    STRINGS.write_text(text.replace('</resources>', addition, 1))
    return True


changed = [patch_talkback(), patch_settings(), patch_layout(), patch_strings()]
print('Applied default bn-IN voice and navigation sound fix' if any(changed) else 'Fix already present')
