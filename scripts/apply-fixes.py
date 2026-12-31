from pathlib import Path
import os
import re
import subprocess

p = Path('app/src/main/java/com/masum/screenreader/MasumAccessibilityService.java')
s = p.read_text()

# Add automatic Bengali/English language selection for every spoken text.
if 'applyLanguageForText' not in s:
    helper = '''
    private boolean isBengaliText(String text) {
        if (text == null) {
            return false;
        }
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (c >= '\\u0980' && c <= '\\u09FF') {
                return true;
            }
        }
        return false;
    }

    private void applyLanguageForText(String text) {
        if (tts == null) {
            return;
        }
        boolean bengali = isBengaliText(text);
        Locale desired = bengali ? new Locale("bn", "BD") : Locale.ENGLISH;
        int result = tts.setLanguage(desired);
        if (result == TextToSpeech.LANG_MISSING_DATA || result == TextToSpeech.LANG_NOT_SUPPORTED) {
            if (bengali) {
                result = tts.setLanguage(new Locale("bn", "IN"));
            }
            if (result == TextToSpeech.LANG_MISSING_DATA || result == TextToSpeech.LANG_NOT_SUPPORTED) {
                tts.setLanguage(Locale.getDefault());
            }
        }
    }
'''
    s = s.replace('    private void applySpeechSettings() {', helper + '\n    private void applySpeechSettings() {', 1)

# Prefer changing language inside speak(), so every announcement is covered.
if 'applyLanguageForText(text);' not in s:
    s = re.sub(
        r'(private void speak\\(String text[^)]*\\)\\s*\\{)',
        r'\\1\n        applyLanguageForText(text);',
        s,
        count=1,
    )
    if 'applyLanguageForText(text);' not in s:
        s = s.replace('        speak(spoken, false);', '        applyLanguageForText(spoken);\n        speak(spoken, false);', 1)
        s = s.replace('            speak(title, true);', '            applyLanguageForText(title);\n            speak(title, true);', 1)

s = s.replace(
    '''        currentFocus = null;
        textIndex = -1;
        lastAnnouncedKey = "";
''',
    '''        textIndex = -1;
        lastAnnouncedKey = "";
''',
    1,
)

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
if 'lastAnnouncedKey.equals(nodeKey(nodes.get(i)))' not in s:
    s = s.replace(old_target, new_target, 1)

# Recognize every button or control, including ones with no accessible name.
if 'bestButtonLabel' not in s:
    s = s.replace(
        '        announceLabel(item, itemLabel(item));',
        '        announceLabel(item, bestButtonLabel(item));',
        1,
    )
    helper = '''
    private String bestButtonLabel(AccessibilityNodeInfo node) {
        String label = itemLabel(node);
        if (label != null) {
            String clean = label.trim();
            if (clean.length() > 0
                    && !"বাটন".equalsIgnoreCase(clean)
                    && !"button".equalsIgnoreCase(clean)
                    && !"নামহীন".equals(clean)
                    && !"নামহীন বাটন".equals(clean)
                    && !"unlabeled".equalsIgnoreCase(clean)) {
                return clean;
            }
        }

        String fallback = accessibleTextFallback(node);
        if (fallback.length() > 0) {
            return fallback;
        }
        if (node != null && (node.isClickable() || node.isCheckable()
                || "android.widget.Button".equals(String.valueOf(node.getClassName())))) {
            return "নামহীন";
        }
        return label == null ? "" : label;
    }

    private String accessibleTextFallback(AccessibilityNodeInfo node) {
        if (node == null) {
            return "";
        }
        CharSequence text = node.getText();
        if (text != null && text.toString().trim().length() > 0) {
            return text.toString().trim();
        }
        CharSequence description = node.getContentDescription();
        if (description != null && description.toString().trim().length() > 0) {
            return description.toString().trim();
        }
        CharSequence hint = node.getHintText();
        if (hint != null && hint.toString().trim().length() > 0) {
            return hint.toString().trim();
        }
        return "";
    }

    private void addMissingClickableNodes(AccessibilityNodeInfo node, List<AccessibilityNodeInfo> nodes) {
        if (node == null || nodes.size() >= MAX_NODES) {
            return;
        }
        if (node.isVisibleToUser() && (node.isClickable() || node.isCheckable())) {
            boolean exists = false;
            for (AccessibilityNodeInfo existing : nodes) {
                if (sameNode(existing, node)) {
                    exists = true;
                    break;
                }
            }
            if (!exists) {
                nodes.add(node);
            }
        }
        for (int i = 0; i < node.getChildCount() && nodes.size() < MAX_NODES; i++) {
            addMissingClickableNodes(node.getChild(i), nodes);
        }
    }
'''
    s = s.replace(
        '    private void announceLabel(AccessibilityNodeInfo node, String label) {',
        helper + '\n    private void announceLabel(AccessibilityNodeInfo node, String label) {',
        1,
    )

if 'addMissingClickableNodes(root, nodes);' not in s:
    s = s.replace(
        '        collectFocusableNodes(root, nodes);',
        '        collectFocusableNodes(root, nodes);\n        addMissingClickableNodes(root, nodes);',
        1,
    )

# Announce newly focused file-list items immediately instead of waiting for a focus event.
if 'TYPE_WINDOW_CONTENT_CHANGED && currentFocus == null' in s:
    s = s.replace(
        '''        if (type == AccessibilityEvent.TYPE_WINDOW_CONTENT_CHANGED && currentFocus == null) {
            return;
        }

        if (type == AccessibilityEvent.TYPE_WINDOW_CONTENT_CHANGED
                && !sameNode(node, currentFocus)) {
            return;
        }
''',
        '',
        1,
    )

# Avoid switching the TTS language again when consecutive items use the same language.
if 'lastTtsLanguage' not in s:
    s = s.replace(
        '    private TextToSpeech tts;',
        '    private TextToSpeech tts;\n    private String lastTtsLanguage = "";',
        1,
    )
    s = s.replace(
        '''        boolean bengali = isBengaliText(text);
        Locale desired = bengali ? new Locale("bn", "BD") : Locale.ENGLISH;
        int result = tts.setLanguage(desired);''',
        '''        boolean bengali = isBengaliText(text);
        String languageTag = bengali ? "bn" : "en";
        if (languageTag.equals(lastTtsLanguage)) {
            return;
        }
        Locale desired = bengali ? new Locale("bn", "BD") : Locale.ENGLISH;
        int result = tts.setLanguage(desired);
        if (result != TextToSpeech.LANG_MISSING_DATA && result != TextToSpeech.LANG_NOT_SUPPORTED) {
            lastTtsLanguage = languageTag;
        }''',
        1,
    )

p.write_text(s)

# Persist the patched Java file into the repository when running in GitHub Actions.
if os.environ.get('GITHUB_ACTIONS') == 'true':
    target = str(p)
    changed = subprocess.run(
        ['git', 'diff', '--quiet', '--', target],
        check=False,
    ).returncode != 0
    if changed:
        subprocess.run(['git', 'config', 'user.name', 'github-actions[bot]'], check=True)
        subprocess.run(
            ['git', 'config', 'user.email', '41898282+github-actions[bot]@users.noreply.github.com'],
            check=True,
        )
        subprocess.run(['git', 'add', target], check=True)
        subprocess.run(
            ['git', 'commit', '-m', 'Persist fast file navigation fixes [skip ci]'],
            check=True,
        )
        subprocess.run(['git', 'push'], check=True)

print('TTS, focus, universal button and fast file navigation fixes applied')
