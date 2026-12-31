from pathlib import Path

p = Path('app/src/main/java/com/masum/screenreader/TalkBackStyleAccessibilityService.java')
s = p.read_text()

start = s.index('    private void sayNode(AccessibilityNodeInfo node) {')
end = s.index('    private String describeState', start)
s = s[:start] + '''    private void sayNode(AccessibilityNodeInfo node) {
        if (node == null) {
            return;
        }

        String label = resolveSpokenLabel(node, 0);
        boolean unnamed = label == null || label.trim().isEmpty();
        if (unnamed) {
            label = "নামহীন " + fallbackRole(node);
        }
        label = label.trim();

        if (!unnamed) {
            String role = fallbackRole(node);
            if (!label.contains(role)) {
                label = label + ", " + role;
            }
        }

        String state = describeState(node);
        if (state.length() > 0 && !hasStateSuffix(label)) {
            label = label + ", " + state;
        }

        String base = normalizeForRepeat(label);
        String currentKey = nodeKey(node);

        if (currentKey.equals(lastSpokenNodeKey) && base.equals(lastSpokenBase)) {
            return;
        }

        lastSpokenNodeKey = currentKey;
        lastSpokenBase = base;
        speakLabel(label);
    }

''' + s[end:]

start = s.index('    private String describeState(AccessibilityNodeInfo node) {')
end = s.index('    private boolean hasStateSuffix', start)
s = s[:start] + '''    private String describeState(AccessibilityNodeInfo node) {
        if (node == null) {
            return "";
        }

        List<String> states = new ArrayList<>();
        boolean hasStateDescription = false;

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            CharSequence stateDescription = node.getStateDescription();
            if (stateDescription != null && stateDescription.toString().trim().length() > 0) {
                states.add(stateDescription.toString().trim());
                hasStateDescription = true;
            }
        }

        boolean toggle = node.isCheckable();
        CharSequence className = node.getClassName();
        if (className != null) {
            String name = className.toString();
            if (name.contains("Switch") || name.contains("ToggleButton")) {
                toggle = true;
            }
        }

        if (toggle && !hasStateDescription) {
            states.add(node.isChecked() ? "চালু" : "বন্ধ");
        }
        if (node.isSelected()) {
            states.add("নির্বাচিত");
        }
        if (!node.isEnabled()) {
            states.add("নিষ্ক্রিয়");
        }

        StringBuilder out = new StringBuilder();
        for (String state : states) {
            if (state == null || state.trim().length() == 0) {
                continue;
            }
            if (out.length() > 0) {
                out.append(", ");
            }
            out.append(state.trim());
        }
        return out.toString();
    }

''' + s[end:]

start = s.index('    private boolean hasStateSuffix(String label) {')
end = s.index('    private String normalizeForRepeat', start)
s = s[:start] + '''    private boolean hasStateSuffix(String label) {
        return label.matches("(?i).*(off|on|চালু|বন্ধ|নির্বাচিত|নিষ্ক্রিয়)\\s*$");
    }

''' + s[end:]

start = s.index('    private String normalizeForRepeat(String label) {')
end = s.index('    private String resolveSpokenLabel', start)
s = s[:start] + '''    private String normalizeForRepeat(String label) {
        return label.toLowerCase(Locale.US)
                .replaceAll("\\s+", " ")
                .trim();
    }

''' + s[end:]

start = s.index('    private String fallbackRole(AccessibilityNodeInfo node) {')
end = s.index('    private String ownLabel', start)
s = s[:start] + '''    private String fallbackRole(AccessibilityNodeInfo node) {
        if (node.isEditable()) {
            return "সম্পাদনার ঘর";
        }

        CharSequence className = node.getClassName();
        if (className != null) {
            String name = className.toString();
            if (name.contains("EditText")) {
                return "সম্পাদনার ঘর";
            }
            if (name.contains("CheckBox")) {
                return "চেকবক্স";
            }
            if (name.contains("RadioButton")) {
                return "রেডিও অপশন";
            }
            if (name.contains("Switch") || name.contains("ToggleButton")) {
                return "সুইচ";
            }
            if (name.contains("Spinner")) {
                return "ড্রপডাউন";
            }
            if (name.contains("Tab")) {
                return "ট্যাব";
            }
            if (name.contains("Image")) {
                return "ছবি";
            }
            if (name.contains("Button")) {
                return "বোতাম";
            }
            if (name.contains("TextView")) {
                return "লেখা";
            }
            if (name.contains("List") || name.contains("Recycler")) {
                return "তালিকা";
            }
        }

        if (node.isCheckable()) {
            return "চেকবক্স";
        }
        if (node.isClickable()) {
            return "বোতাম";
        }
        if (node.isScrollable()) {
            return "স্ক্রল এলাকা";
        }
        return "আইটেম";
    }

''' + s[end:]

start = s.index('    private void announceCurrentItem() {')
end = s.index('    private void playTick', start)
s = s[:start] + '''    private void announceCurrentItem() {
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
    }

''' + s[end:]

marker = '        if (type == AccessibilityEvent.TYPE_WINDOW_CONTENT_CHANGED) {'
insert = '''        if (type == AccessibilityEvent.TYPE_VIEW_SELECTED
                || type == AccessibilityEvent.TYPE_VIEW_FOCUSED) {
            focusHandler.removeCallbacks(windowAnnounce);
            focusHandler.removeCallbacks(contentAnnounce);
            AccessibilityNodeInfo node = event.getSource();
            if (node != null && node.isVisibleToUser()) {
                lastFocusedKey = nodeKey(node);
                sayNode(node);
            }
            return;
        }

''' + marker
if marker not in s:
    raise SystemExit('content marker missing')
s = s.replace(marker, insert, 1)

p.write_text(s)
print('Item type, state, and fallback announcements applied')
