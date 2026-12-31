# v2: apply the password-character patch directly to the base service.
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
BASE = ROOT / 'app/src/main/java/com/masum/screenreader/MasumAccessibilityService.java'
SETTINGS = ROOT / 'app/src/main/java/com/masum/screenreader/SettingsActivity.java'
LAYOUT = ROOT / 'app/src/main/res/layout/activity_settings.xml'
STRINGS = ROOT / 'app/src/main/res/values/strings.xml'


def patch_base():
    text = BASE.read_text()
    if 'private void announcePasswordChange' in text:
        return False

    old_gate = '''        if (source.isPassword()) {
            return;
        }'''
    new_gate = '''        boolean passwordField = source.isPassword();
        if (passwordField && (prefs == null
                || !prefs.getBoolean(SettingsActivity.KEY_READ_PASSWORD_CHARS, false))) {
            return;
        }'''
    if old_gate not in text:
        raise SystemExit('Could not find password guard in base service')
    text = text.replace(old_gate, new_gate, 1)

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


changed = patch_base()
print('Applied password character reading to base service' if changed else 'Base password fix already present')
