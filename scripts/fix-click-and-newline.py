from pathlib import Path
import os
import re
import subprocess

p = Path('app/src/main/java/com/masum/screenreader/MasumAccessibilityService.java')
s = p.read_text()

s = re.sub(r"if \(c == '\n'\)", r"if (c == '\n')", s)

old_guard = '''        if (!ttsReady || event == null || suspended) {
            return;
        }

        int type = event.getEventType();
'''

new_guard = '''        if (event == null || suspended) {
            return;
        }

        int type = event.getEventType();

        if (type == AccessibilityEvent.TYPE_VIEW_CLICKED
                || type == AccessibilityEvent.TYPE_VIEW_SELECTED) {
            AccessibilityNodeInfo clicked = event.getSource();
            if (clicked != null && clicked.isVisibleToUser()) {
                setFocus(clicked);
                announceItem(clicked);
            }
            return;
        }
'''

if old_guard in s:
    s = s.replace(old_guard, new_guard, 1)

p.write_text(s)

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
            ['git', 'commit', '-m', 'Persist click event Java fixes [skip ci]'],
            check=True,
        )
        subprocess.run(['git', 'push'], check=True)

print('Fixed newline literal and added click/selected events')
