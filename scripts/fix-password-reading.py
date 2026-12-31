from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
BASE = ROOT / 'app/src/main/java/com/masum/screenreader/MasumAccessibilityService.java'
SETTINGS = ROOT / 'app/src/main/java/com/masum/screenreader/SettingsActivity.java'
LAYOUT = ROOT / 'app/src/main/res/layout/activity_settings.xml'
STRINGS = ROOT / 'app/src/main/res/values/strings.xml'


def patch_base():
    text = BASE.read_text()
    if 'KEY_READ_PASSWORD_CHARS' in text:
        return False

    old = '''        setFocus(source);
        if (source.isPassword()) {
            return;
        }
'''
    new = '''        setFocus(source);
        boolean passwordField = source.isPassword();
        if (passwordField && (prefs == null
                || !prefs.getBoolean(SettingsActivity.KEY_READ_PASSWORD_CHARS, false))) {
            return;
        }
'''
    if old not in text:
        raise SystemExit('Could not find password guard in base service')
    text = text.replace(old, new, 1)

    old_flow = '''        if (current.equals(previous)) {
            return;
        }

        if (current.length() > previous.length() && current.startsWith(previous)) {'''
    new_flow = '''        if (current.equals(previous)) {
            return;
        }

        if (passwordField) {
            announcePasswordChange(previous, current);
            return;
        }

        if (current.length() > previous.length() && current.startsWith(previous)) {'''
    if old_flow not in text:
        raise SystemExit('Could not find text change flow')
    text = text.replace(old_flow, new_flow, 1)

    anchor = '    private void announceTraversedText(AccessibilityEvent event) {'
    helper = '''    private void announcePasswordChange(String previous, String current) {
        if (current == null) {
            current = "";
        }
        if (previous == null) {
            previous = "";
        }

        if (isMaskedPasswordText(current)) {
            speak("পাসওয়ার্ড, " + current.length() + " অক্ষর", true);
            return;
        }

        if (current.length() > previous.length() && current.startsWith(previous)) {
            StringBuilder spoken = new StringBuilder();
            String added = current.substring(previous.length());
            for (int i = 0; i < added.length(); i++) {
                if (spoken.length() > 0) {
                    spoken.append(", ");
                }
                spoken.append(passwordCharLabel(added.charAt(i)));
            }
            if (spoken.length() > 0) {
                speak(spoken.toString(), true);
            }
            return;
        }

        if (previous.length() > current.length() && previous.startsWith(current)) {
            speak("মুছে ফেলা হয়েছে, " + current.length() + " অক্ষর", true);
            return;
        }

        if (current.isEmpty()) {
            speak("খালি", true);
            return;
        }

        speak(passwordCharLabel(current.charAt(current.length() - 1)), true);
    }

    private boolean isMaskedPasswordText(String text) {
        if (text == null || text.isEmpty()) {
            return false;
        }
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (c != '•' && c != '*' && c != '●') {
                return false;
            }
        }
        return true;
    }

    private String passwordCharLabel(char c) {
        if (Character.isDigit(c)) {
            return "সংখ্যা " + c;
        }
        if (c == ' ') {
            return "স্পেস";
        }
        if (c == '\n') {
            return "এন্টার";
        }
        if (c == '@') {
            return "অ্যাট";
        }
        if (c == '.') {
            return "ডট";
        }
        if (c == '_') {
            return "আন্ডারস্কোর";
        }
        if (c == '-') {
            return "হাইফেন";
        }
        if (c == '!') {
            return "বিস্ময় চিহ্ন";
        }
        if (c == '#') {
            return "হ্যাশ";
        }
        if (c == '$') {
            return "ডলার";
        }
        if (c == '%') {
            return "শতাংশ";
        }
        if (c == '&') {
            return "অ্যাম্পারস্যান্ড";
        }

        String letters = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String[] names = {
                "এ", "বি", "সি", "ডি", "ই", "এফ", "জি",
                "এইচ", "আই", "জে", "কে", "এল", "এম", "এন",
                "ও", "পি", "কিউ", "আর", "এস", "টি", "ইউ",
                "ভি", "ডব্লিউ", "এক্স", "ওয়াই", "জেড"
        };
        int index = letters.indexOf(Character.toUpperCase(c));
        if (index >= 0) {
            String name = names[index];
            return Character.isUpperCase(c) ? "বড় হাতের " + name : name;
        }
        return String.valueOf(c);
    }

'''
    if anchor not in text:
        raise SystemExit('Could not find announceTraversedText anchor')
    text = text.replace(anchor, helper + anchor, 1)
    BASE.write_text(text)
    return True


def patch_settings():
    text = SETTINGS.read_text()
    if 'KEY_READ_PASSWORD_CHARS' in text:
        return False

    text = text.replace(
        '    public static final String KEY_NAVIGATION_SOUND = "navigation_sound";\n',
        '    public static final String KEY_NAVIGATION_SOUND = "navigation_sound";\n'
        '    public static final String KEY_READ_PASSWORD_CHARS = "read_password_chars";\n',
        1)
    text = text.replace(
        '    private CheckBox navigationSound;\n',
        '    private CheckBox navigationSound;\n'
        '    private CheckBox readPasswordChars;\n',
        1)
    text = text.replace(
        '        navigationSound = findViewById(R.id.navigation_sound);\n',
        '        navigationSound = findViewById(R.id.navigation_sound);\n'
        '        readPasswordChars = findViewById(R.id.read_password_chars);\n',
        1)
    text = text.replace(
        '        navigationSound.setChecked(prefs.getBoolean(KEY_NAVIGATION_SOUND, true));\n',
        '        navigationSound.setChecked(prefs.getBoolean(KEY_NAVIGATION_SOUND, true));\n'
        '        readPasswordChars.setChecked(prefs.getBoolean(KEY_READ_PASSWORD_CHARS, false));\n',
        1)
    text = text.replace(
        '                .putBoolean(KEY_NAVIGATION_SOUND, navigationSound.isChecked())\n',
        '                .putBoolean(KEY_NAVIGATION_SOUND, navigationSound.isChecked())\n'
        '                .putBoolean(KEY_READ_PASSWORD_CHARS, readPasswordChars.isChecked())\n',
        1)
    text = text.replace(
        '        navigationSound.setChecked(true);\n',
        '        navigationSound.setChecked(true);\n'
        '        readPasswordChars.setChecked(false);\n',
        1)
    SETTINGS.write_text(text)
    return True


def patch_layout():
    text = LAYOUT.read_text()
    if 'read_password_chars' in text:
        return False
    anchor = '''        <TextView
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:text="@string/navigation_sound_hint"
            android:textSize="14sp" />
'''
    addition = anchor + '''
        <CheckBox
            android:id="@+id/read_password_chars"
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:layout_marginTop="24dp"
            android:text="@string/read_password_chars"
            android:textSize="18sp" />

        <TextView
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:text="@string/read_password_chars_hint"
            android:textSize="14sp" />
'''
    if anchor not in text:
        raise SystemExit('Could not find password settings layout anchor')
    LAYOUT.write_text(text.replace(anchor, addition, 1))
    return True


def patch_strings():
    text = STRINGS.read_text()
    if 'name="read_password_chars"' in text:
        return False
    addition = '''    <string name="read_password_chars">পাসওয়ার্ডের অক্ষর পড়ুন</string>
    <string name="read_password_chars_hint">চালু করলে টাইপ করা অক্ষর শোনা যাবে। পাশে কেউ থাকলে সতর্ক থাকুন।</string>
</resources>'''
    if '</resources>' not in text:
        raise SystemExit('Could not find strings closing tag')
    STRINGS.write_text(text.replace('</resources>', addition, 1))
    return True


changed = [patch_base(), patch_settings(), patch_layout(), patch_strings()]
print('Applied optional password character reading' if any(changed) else 'Password fix already present')
