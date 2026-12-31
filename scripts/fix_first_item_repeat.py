from pathlib import Path

p = Path('app/src/main/java/com/masum/screenreader/TalkBackStyleAccessibilityService.java')
s = p.read_text()

if 'import android.media.AudioManager;' not in s:
    s = s.replace(
        'import android.media.AudioAttributes;\n',
        'import android.media.AudioAttributes;\nimport android.media.AudioManager;\nimport android.media.ToneGenerator;\n',
        1,
    )

if 'WINDOW_DEDUPE_MS' not in s:
    s = s.replace(
        '    private static final int DEFAULT_SPEECH_RATE = 100;\n',
        '    private static final int DEFAULT_SPEECH_RATE = 100;\n    private static final long WINDOW_DEDUPE_MS = 1200L;\n',
        1,
    )

if 'private ToneGenerator tickGenerator;' not in s:
    s = s.replace(
        '    private String lastSpokenNodeKey = "";\n',
        '    private String lastSpokenNodeKey = "";\n    private String lastWindowKey = "";\n    private long lastWindowAt;\n    private ToneGenerator tickGenerator;\n',
        1,
    )

if 'tickGenerator = new ToneGenerator' not in s:
    s = s.replace(
        '        preferGoogleTts();\n',
        '        preferGoogleTts();\n        tickGenerator = new ToneGenerator(AudioManager.STREAM_MUSIC, 35);\n',
        1,
    )

old_destroy = '''    public void onDestroy() {
        if (prefs != null) {
            prefs.unregisterOnSharedPreferenceChangeListener(speechPrefListener);
        }
        super.onDestroy();
    }'''
new_destroy = '''    public void onDestroy() {
        if (prefs != null) {
            prefs.unregisterOnSharedPreferenceChangeListener(speechPrefListener);
        }
        if (tickGenerator != null) {
            tickGenerator.release();
            tickGenerator = null;
        }
        super.onDestroy();
    }'''
s = s.replace(old_destroy, new_destroy, 1)

old_window = '''        if (type == AccessibilityEvent.TYPE_WINDOW_STATE_CHANGED) {
            lastFocusedKey = "";'''
new_window = '''        if (type == AccessibilityEvent.TYPE_WINDOW_STATE_CHANGED) {
            String windowKey = String.valueOf(event.getPackageName()) + ":"
                    + String.valueOf(event.getClassName());
            if (windowKey.equals(lastWindowKey) && now - lastWindowAt < WINDOW_DEDUPE_MS) {
                return;
            }
            lastWindowKey = windowKey;
            lastWindowAt = now;
            lastFocusedKey = "";'''
s = s.replace(old_window, new_window, 1)

old_hover = '''            if (node != null) {
                lastHoverKey = nodeKey(node);
                lastFocusedKey = lastHoverKey;
                internalFocusMove = true;'''
new_hover = '''            if (node != null) {
                playTick();
                lastHoverKey = nodeKey(node);
                lastFocusedKey = lastHoverKey;
                lastSpokenNodeKey = "";
                lastSpokenBase = "";
                internalFocusMove = true;'''
s = s.replace(old_hover, new_hover, 1)

old_content = '''    private void announceChangedContent() {
        AccessibilityNodeInfo root = getRootInActiveWindow();
        if (root == null || findAccessibilityFocus(root) != null) {
            return;
        }

        AccessibilityNodeInfo first = findFirstVisibleItem(root);
        if (first == null) {
            return;
        }

        lastFocusedKey = nodeKey(first);
        sayNode(first);
    }'''
new_content = '''    private void announceChangedContent() {
        AccessibilityNodeInfo root = getRootInActiveWindow();
        if (root == null) {
            return;
        }
        AccessibilityNodeInfo focused = findAccessibilityFocus(root);
        if (focused == null) {
            return;
        }
        lastFocusedKey = nodeKey(focused);
        sayNode(focused);
    }'''
s = s.replace(old_content, new_content, 1)

old_scroll = '''    private void announceScrolledItem() {
        AccessibilityNodeInfo root = getRootInActiveWindow();
        if (root == null) {
            return;
        }

        AccessibilityNodeInfo first = findFirstVisibleItem(root);
        if (first == null) {
            return;
        }

        first.performAction(AccessibilityNodeInfo.ACTION_ACCESSIBILITY_FOCUS);
        lastFocusedKey = nodeKey(first);
        sayNode(first);
    }'''
new_scroll = '''    private void announceScrolledItem() {
        AccessibilityNodeInfo root = getRootInActiveWindow();
        if (root == null) {
            return;
        }
        AccessibilityNodeInfo focused = findAccessibilityFocus(root);
        if (focused == null) {
            return;
        }
        lastFocusedKey = nodeKey(focused);
        sayNode(focused);
    }'''
s = s.replace(old_scroll, new_scroll, 1)

old_current = '''    private void announceCurrentItem() {
        AccessibilityNodeInfo root = getRootInActiveWindow();
        if (root == null) {
            return;
        }

        AccessibilityNodeInfo focused = findAccessibilityFocus(root);
        if (focused == null) {
            focused = findFirstVisibleItem(root);
            if (focused != null) {
                focused.performAction(AccessibilityNodeInfo.ACTION_ACCESSIBILITY_FOCUS);
            }
        }
        if (focused == null) {
            return;
        }
        lastFocusedKey = nodeKey(focused);
        sayNode(focused);
    }'''
new_current = '''    private void announceCurrentItem() {
        AccessibilityNodeInfo root = getRootInActiveWindow();
        if (root == null) {
            return;
        }
        AccessibilityNodeInfo focused = findAccessibilityFocus(root);
        if (focused == null) {
            return;
        }
        lastFocusedKey = nodeKey(focused);
        sayNode(focused);
    }'''
s = s.replace(old_current, new_current, 1)

if 'private void playTick()' not in s:
    marker = '    private void sayNode(AccessibilityNodeInfo node) {'
    tick = '''    private void playTick() {
        try {
            if (tickGenerator == null) {
                tickGenerator = new ToneGenerator(AudioManager.STREAM_MUSIC, 35);
            }
            tickGenerator.startTone(ToneGenerator.TONE_PROP_BEEP, 25);
        } catch (Exception ignored) {
        }
    }

'''
    s = s.replace(marker, tick + marker, 1)

p.write_text(s)

g = Path('app/build.gradle.kts')
t = g.read_text()
t = t.replace('versionCode = 30', 'versionCode = 31')
t = t.replace('versionName = "1.0.30"', 'versionName = "1.0.31"')
g.write_text(t)
print('patched')
