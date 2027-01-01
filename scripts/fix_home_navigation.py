from pathlib import Path

base = Path('app/src/main/java/com/masum/screenreader')
p = base / 'LifecycleSafeTalkBackService.java'
s = p.read_text()

if 'awaitingScrollForward' not in s:
    s = s.replace(
        '    private boolean awaitingScroll;\n',
        '    private boolean awaitingScroll;\n    private boolean awaitingScrollForward = true;\n',
        1,
    )

old_settle = '''    private final Runnable scrollSettle = () -> {
        if (awaitingScroll) {
            awaitingScroll = false;
            moveRapidLogicalFocus(true);
        }
    };
    private final Runnable scrollFallback = () -> {
        if (awaitingScroll) {
            awaitingScroll = false;
            moveRapidLogicalFocus(true);
        }
    };'''
new_settle = '''    private final Runnable scrollSettle = () -> {
        if (awaitingScroll) {
            awaitingScroll = false;
            boolean direction = awaitingScrollForward;
            resetLogicalAnchor();
            moveRapidLogicalFocus(direction);
        }
    };
    private final Runnable scrollFallback = () -> {
        if (awaitingScroll) {
            awaitingScroll = false;
            boolean direction = awaitingScrollForward;
            resetLogicalAnchor();
            moveRapidLogicalFocus(direction);
        }
    };'''
if old_settle in s:
    s = s.replace(old_settle, new_settle, 1)

old_edge = '''        if (targetIndex < 0 || targetIndex >= nodes.size()) {
            if (forward && scrollForward(root)) {
                awaitingScroll = true;
                scrollHandler.removeCallbacks(scrollSettle);
                scrollHandler.removeCallbacks(scrollFallback);
                scrollHandler.postDelayed(scrollFallback, SCROLL_FALLBACK_MS);
                return true;
            }
            speak(forward ? "শেষ আইটেম" : "প্রথম আইটেম");
            playTick();
            return false;
        }'''
new_edge = '''        if (targetIndex < 0 || targetIndex >= nodes.size()) {
            if (scrollDirectional(root, forward)) {
                awaitingScroll = true;
                awaitingScrollForward = forward;
                scrollHandler.removeCallbacks(scrollSettle);
                scrollHandler.removeCallbacks(scrollFallback);
                scrollHandler.postDelayed(scrollFallback, SCROLL_FALLBACK_MS);
                return true;
            }

            final boolean endDirection = forward;
            final int visibleCount = nodes.size();
            new Handler(Looper.getMainLooper()).postDelayed(() -> {
                AccessibilityNodeInfo retryRoot = getRootInActiveWindow();
                if (retryRoot == null) {
                    speak(endDirection ? "শেষ আইটেম" : "প্রথম আইটেম");
                    playTick();
                    return;
                }
                List<AccessibilityNodeInfo> retryNodes = new ArrayList<>();
                collectLogicalNodes(retryRoot, retryNodes);
                if (retryNodes.size() > visibleCount
                        && scrollDirectional(retryRoot, endDirection)) {
                    awaitingScroll = true;
                    awaitingScrollForward = endDirection;
                    scrollHandler.removeCallbacks(scrollSettle);
                    scrollHandler.removeCallbacks(scrollFallback);
                    scrollHandler.postDelayed(scrollFallback, SCROLL_FALLBACK_MS);
                } else {
                    speak(endDirection ? "শেষ আইটেম" : "প্রথম আইটেম");
                    playTick();
                }
            }, 300L);
            return false;
        }'''
if old_edge in s:
    s = s.replace(old_edge, new_edge, 1)

old_focus = '''        AccessibilityNodeInfo target = nodes.get(targetIndex);
        rapidFocusMove = true;
        boolean moved = target.performAction(
                AccessibilityNodeInfo.ACTION_ACCESSIBILITY_FOCUS);
        logicalAnchorIndex = targetIndex;
        logicalAnchorKey = stableKey(target);
        lastLogicalMoveAt = now;
        playTick();
        speak(logicalLabel(target));
        new Handler(Looper.getMainLooper()).postDelayed(
                () -> rapidFocusMove = false, 700L);
        return moved;'''
new_focus = '''        AccessibilityNodeInfo target = nodes.get(targetIndex);
        rapidFocusMove = true;
        boolean moved = target.performAction(
                AccessibilityNodeInfo.ACTION_ACCESSIBILITY_FOCUS);
        if (!moved) {
            rapidFocusMove = false;
            return false;
        }
        logicalAnchorIndex = targetIndex;
        logicalAnchorKey = stableKey(target);
        lastLogicalMoveAt = now;
        playTick();
        speak(logicalLabel(target));
        new Handler(Looper.getMainLooper()).postDelayed(
                () -> rapidFocusMove = false, 700L);
        return true;'''
if old_focus in s:
    s = s.replace(old_focus, new_focus, 1)

old_scroll = '''    private boolean scrollForward(AccessibilityNodeInfo root) {
        AccessibilityNodeInfo scrollable = findScrollable(root);
        if (scrollable == null) {
            return false;
        }
        return scrollable.performAction(
                AccessibilityNodeInfo.ACTION_SCROLL_FORWARD);
    }'''
new_scroll = '''    private boolean scrollDirectional(AccessibilityNodeInfo root, boolean forward) {
        AccessibilityNodeInfo scrollable = findScrollable(root);
        if (scrollable == null) {
            return false;
        }
        return scrollable.performAction(forward
                ? AccessibilityNodeInfo.ACTION_SCROLL_FORWARD
                : AccessibilityNodeInfo.ACTION_SCROLL_BACKWARD);
    }

    private boolean scrollForward(AccessibilityNodeInfo root) {
        return scrollDirectional(root, true);
    }'''
if old_scroll in s:
    s = s.replace(old_scroll, new_scroll, 1)

if 'if (!moved) {' not in s or 'scrollDirectional' not in s:
    raise SystemExit('home navigation patch did not apply')

p.write_text(s)

q = base / 'TalkBackSettledAccessibilityService.java'
t = q.read_text()
old_focus2 = '''        boolean moved = target.performAction(
                AccessibilityNodeInfo.ACTION_ACCESSIBILITY_FOCUS);
        lastLogicalKey = nodeKey(target);
        speakLogicalNode(target);
        suspendHandler.postDelayed(() -> logicalFocusMove = false, 700L);
        return moved || true;'''
new_focus2 = '''        boolean moved = target.performAction(
                AccessibilityNodeInfo.ACTION_ACCESSIBILITY_FOCUS);
        if (moved) {
            lastLogicalKey = nodeKey(target);
            speakLogicalNode(target);
        }
        suspendHandler.postDelayed(() -> logicalFocusMove = false, 700L);
        return moved;'''
if old_focus2 in t:
    t = t.replace(old_focus2, new_focus2, 1)
q.write_text(t)
print('patched home navigation')
