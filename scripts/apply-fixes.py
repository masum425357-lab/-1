from pathlib import Path

p = Path('app/src/main/java/com/masum/screenreader/MasumAccessibilityService.java')
s = p.read_text()

s = s.replace('tts.setLanguage(Locale.ENGLISH);', 'tts.setLanguage(new Locale("bn", "IN"));', 1)
s = s.replace('tts.setLanguage(Locale.getDefault());', 'tts.setLanguage(new Locale("bn", "BD"));', 1)

s = s.replace('''        currentFocus = null;
        textIndex = -1;
        lastAnnouncedKey = "";
''', '''        textIndex = -1;
        lastAnnouncedKey = "";
''', 1)

old_target = '''        int targetIndex = forward
                ? (current < 0 ? 0 : Math.min(current + 1, nodes.size() - 1))
                : (current < 0 ? nodes.size() - 1 : Math.max(current - 1, 0));

        AccessibilityNodeInfo target = nodes.get(targetIndex);
'''
new_target = '''        if (current < 0 && lastAnnouncedKey != null && !lastAnnouncedKey.isEmpty()) {
            for (int i = 0; i < nodes.size(); i++) {
                if (lastAnnouncedKey.equals(nodeKey(nodes.get(i)))) {
                    current = i;
                    break;
                }
            }
        }

        int targetIndex = forward
                ? (current < 0 ? 0 : Math.min(current + 1, nodes.size() - 1))
                : (current < 0 ? nodes.size() - 1 : Math.max(current - 1, 0));

        AccessibilityNodeInfo target = nodes.get(targetIndex);
'''
s = s.replace(old_target, new_target, 1)

p.write_text(s)
print('Bengali TTS and focus fixes applied')
