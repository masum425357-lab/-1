from pathlib import Path
import re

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
print('Fixed newline literal and added click/selected events')
