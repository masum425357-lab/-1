from pathlib import Path

p = Path('app/src/main/java/com/masum/screenreader/TalkBackStyleAccessibilityService.java')
s = p.read_text()

start = s.index('    private String resolveSpokenLabel(AccessibilityNodeInfo node, int depth) {')
end = s.index('    private String fallbackRole', start)
s = s[:start] + '''    private String resolveSpokenLabel(AccessibilityNodeInfo node, int depth) {
        if (node == null || depth > 4) {
            return null;
        }

        CharSequence text = node.getText();
        if (text != null && text.toString().trim().length() > 0) {
            return text.toString().trim();
        }

        CharSequence description = node.getContentDescription();
        if (description != null && description.toString().trim().length() > 0) {
            return description.toString().trim();
        }

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.JELLY_BEAN_MR2) {
            AccessibilityNodeInfo labeledBy = node.getLabeledBy();
            if (labeledBy != null) {
                CharSequence label = labeledBy.getText();
                if (label == null || label.toString().trim().length() == 0) {
                    label = labeledBy.getContentDescription();
                }
                if (label != null && label.toString().trim().length() > 0) {
                    return label.toString().trim();
                }
            }
        }

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
            CharSequence tooltip = node.getTooltipText();
            if (tooltip != null && tooltip.toString().trim().length() > 0) {
                return tooltip.toString().trim();
            }
            CharSequence paneTitle = node.getPaneTitle();
            if (paneTitle != null && paneTitle.toString().trim().length() > 0) {
                return paneTitle.toString().trim();
            }
        }

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            CharSequence hint = node.getHintText();
            if (hint != null && hint.toString().trim().length() > 0) {
                return hint.toString().trim();
            }
        }

        StringBuilder childText = new StringBuilder();
        for (int i = 0; i < node.getChildCount(); i++) {
            String child = resolveSpokenLabel(node.getChild(i), depth + 1);
            if (child != null) {
                if (childText.length() > 0) {
                    childText.append(", ");
                }
                childText.append(child);
            }
        }
        if (childText.length() > 0) {
            return childText.toString();
        }

        if (depth == 0) {
            AccessibilityNodeInfo parent = node.getParent();
            for (int level = 0; parent != null && level < 2; level++) {
                CharSequence parentDescription = parent.getContentDescription();
                if (parentDescription != null
                        && parentDescription.toString().trim().length() > 0) {
                    return parentDescription.toString().trim();
                }
                parent = parent.getParent();
            }
        }

        return null;
    }

''' + s[end:]

old_focus = '''        if (type == AccessibilityEvent.TYPE_VIEW_ACCESSIBILITY_FOCUSED) {
            if (internalFocusMove) {
                return;
            }
            focusHandler.removeCallbacks(windowAnnounce);
            focusHandler.removeCallbacks(contentAnnounce);
            AccessibilityNodeInfo node = event.getSource();
            if (node != null && node.isVisibleToUser()) {
                lastFocusedKey = nodeKey(node);
                sayNode(node);
            }
            return;
        }
'''
new_focus = '''        if (type == AccessibilityEvent.TYPE_VIEW_ACCESSIBILITY_FOCUSED) {
            if (internalFocusMove) {
                return;
            }
            focusHandler.removeCallbacks(windowAnnounce);
            focusHandler.removeCallbacks(contentAnnounce);
            AccessibilityNodeInfo node = event.getSource();
            if (node == null) {
                node = findFocus(AccessibilityNodeInfo.FOCUS_ACCESSIBILITY);
            }
            if (node != null && node.isVisibleToUser()) {
                lastFocusedKey = nodeKey(node);
                sayNode(node);
            } else {
                announceCurrentItem();
            }
            return;
        }
'''
if old_focus not in s:
    raise SystemExit('focus block missing')
s = s.replace(old_focus, new_focus, 1)

old_state = '''        if (!node.isEnabled()) {
            states.add("নিষ্ক্রিয়");
        }
'''
new_state = '''        if (!node.isEnabled()) {
            states.add("নিষ্ক্রিয়");
        }
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            CharSequence error = node.getError();
            if (error != null && error.toString().trim().length() > 0) {
                states.add(error.toString().trim());
            }
        }
'''
if old_state not in s:
    raise SystemExit('state block missing')
s = s.replace(old_state, new_state, 1)

p.write_text(s)
print('Missing button labels and focus fallback applied')
