package com.masum.screenreader;

import android.accessibilityservice.GestureDescription;
import android.app.KeyguardManager;
import android.content.SharedPreferences;
import android.graphics.Path;
import android.graphics.Rect;
import android.media.AudioAttributes;
import android.media.AudioManager;
import android.media.ToneGenerator;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.provider.Settings;
import android.speech.tts.TextToSpeech;
import android.speech.tts.Voice;
import android.view.KeyEvent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class TalkBackStyleAccessibilityService extends MasumAccessibilityService {
    private static final long HOVER_FOCUS_WINDOW_MS = 1200L;
    private static final long CONTENT_ANNOUNCE_DELAY_MS = 500L;
    private static final int MAX_LEGACY_NODES = 500;
    private static final int DEFAULT_SPEECH_RATE = 100;
    private static final long WINDOW_DEDUPE_MS = 1200L;

    private static final int LEGACY_SWIPE_UP = 1;
    private static final int LEGACY_SWIPE_DOWN = 2;
    private static final int LEGACY_SWIPE_LEFT = 3;
    private static final int LEGACY_SWIPE_RIGHT = 4;
    private static final int LEGACY_DOUBLE_TAP = 5;

    private static final int API_30_DOUBLE_TAP = 17;
    private static final int API_30_DOUBLE_TAP_AND_HOLD = 18;
    private static final int API_30_TWO_FINGER_SWIPE_UP = 25;
    private static final int API_30_TWO_FINGER_SWIPE_DOWN = 26;

    private final Handler focusHandler = new Handler(Looper.getMainLooper());
    private final Runnable scrollAnnounce = this::announceScrolledItem;
    private final Runnable windowAnnounce = this::announceCurrentItem;
    private final Runnable contentAnnounce = this::announceChangedContent;
    private long lastHoverAt;
    private String lastHoverKey = "";
    private boolean internalFocusMove;
    private String lastFocusedKey = "";
    private String lastSpokenBase = "";
    private String lastSpokenNodeKey = "";
    private String lastWindowKey = "";
    private long lastWindowAt;
    private ToneGenerator tickGenerator;
    private SharedPreferences prefs;
    private final SharedPreferences.OnSharedPreferenceChangeListener speechPrefListener =
            (sharedPreferences, key) -> {
                if (SettingsActivity.KEY_SPEECH_RATE.equals(key)
                        || SettingsActivity.KEY_SPEECH_PITCH.equals(key)) {
                    refreshSpeechSettings();
                }
            };

    @Override
    protected void onServiceConnected() {
        super.onServiceConnected();
        prefs = getSharedPreferences(SettingsActivity.PREFS_NAME, MODE_PRIVATE);
        if (!prefs.contains(SettingsActivity.KEY_SPEECH_RATE)) {
            prefs.edit().putInt(SettingsActivity.KEY_SPEECH_RATE, DEFAULT_SPEECH_RATE).apply();
        }
        prefs.registerOnSharedPreferenceChangeListener(speechPrefListener);
        preferGoogleTts();
        tickGenerator = new ToneGenerator(AudioManager.STREAM_MUSIC, 35);
    }

    @Override
    public void onDestroy() {
        if (prefs != null) {
            prefs.unregisterOnSharedPreferenceChangeListener(speechPrefListener);
        }
        if (tickGenerator != null) {
            tickGenerator.release();
            tickGenerator = null;
        }
        super.onDestroy();
    }

    private void refreshSpeechSettings() {
        try {
            Method apply = MasumAccessibilityService.class.getDeclaredMethod("applySpeechSettings");
            apply.setAccessible(true);
            apply.invoke(this);
        } catch (Exception ignored) {
        }
    }

    private void preferGoogleTts() {
        try {
            final TextToSpeech[] holder = new TextToSpeech[1];
            holder[0] = new TextToSpeech(this, status -> {
                TextToSpeech google = holder[0];
                if (status != TextToSpeech.SUCCESS || google == null) {
                    return;
                }
                try {
                    google.setAudioAttributes(new AudioAttributes.Builder()
                            .setUsage(AudioAttributes.USAGE_ASSISTANCE_ACCESSIBILITY)
                            .setContentType(AudioAttributes.CONTENT_TYPE_SPEECH)
                            .build());
                    applyPreferredLanguage(google);

                    Field ttsField = MasumAccessibilityService.class.getDeclaredField("tts");
                    ttsField.setAccessible(true);
                    Object oldEngine = ttsField.get(this);
                    ttsField.set(this, google);

                    Method apply = MasumAccessibilityService.class.getDeclaredMethod("applySpeechSettings");
                    apply.setAccessible(true);
                    apply.invoke(this);

                    if (oldEngine instanceof TextToSpeech) {
                        ((TextToSpeech) oldEngine).stop();
                    }
                } catch (Exception ignored) {
                }
            }, "com.google.android.tts");
        } catch (Exception ignored) {
        }
    }

    // MASUM_BN_IN_NAV_SOUND_V1
    private void applyPreferredLanguage(TextToSpeech engine) {
        int result = engine.setLanguage(new Locale("bn", "IN"));
        if (result == TextToSpeech.LANG_MISSING_DATA
                || result == TextToSpeech.LANG_NOT_SUPPORTED) {
            result = engine.setLanguage(new Locale("bn", "BD"));
        }
        if (result == TextToSpeech.LANG_MISSING_DATA
                || result == TextToSpeech.LANG_NOT_SUPPORTED) {
            engine.setLanguage(Locale.getDefault());
            return;
        }
        selectFemaleVoice(engine);
    }

    private void selectFemaleVoice(TextToSpeech engine) {
        try {
            java.util.Set<Voice> voices = engine.getVoices();
            if (voices == null) {
                return;
            }

            Voice offlineFemale = null;
            Voice onlineFemale = null;
            Voice neutralBengali = null;
            Voice anyBengali = null;

            for (Voice voice : voices) {
                Locale locale = voice.getLocale();
                if (locale == null || !"bn".equals(locale.getLanguage())) {
                    continue;
                }

                String name = voice.getName() == null
                        ? ""
                        : voice.getName().toLowerCase(Locale.US);
                boolean offline = !voice.isNetworkConnectionRequired();
                boolean female = (voice.getFeatures() != null
                        && voice.getFeatures().contains("female"))
                        || name.contains("female")
                        || name.contains("nabanita")
                        || name.contains("woman")
                        || name.contains("bnf")
                        || name.contains("-f-");
                boolean male = !female
                        && (name.contains("male") || name.contains("#male") || name.contains("man"));

                if (anyBengali == null) {
                    anyBengali = voice;
                }
                if (female && offline && offlineFemale == null) {
                    offlineFemale = voice;
                }
                if (female && onlineFemale == null) {
                    onlineFemale = voice;
                }
                if (!male && !female && offline && neutralBengali == null) {
                    neutralBengali = voice;
                }
            }

            Voice chosen = null;
            if (offlineFemale != null) {
                chosen = offlineFemale;
            } else if (onlineFemale != null) {
                chosen = onlineFemale;
            } else if (neutralBengali != null) {
                chosen = neutralBengali;
            } else {
                chosen = anyBengali;
            }

            if (chosen != null) {
                engine.setVoice(chosen);
            }
        } catch (Exception ignored) {
        }
    }

    @Override
    public void onAccessibilityEvent(AccessibilityEvent event) {
        if (event == null) {
            return;
        }

        int type = event.getEventType();
        long now = SystemClock.uptimeMillis();

        if (type == AccessibilityEvent.TYPE_WINDOW_STATE_CHANGED) {
            String windowKey = String.valueOf(event.getPackageName()) + ":"
                    + String.valueOf(event.getClassName());
            if (windowKey.equals(lastWindowKey) && now - lastWindowAt < WINDOW_DEDUPE_MS) {
                return;
            }
            lastWindowKey = windowKey;
            lastWindowAt = now;
            lastFocusedKey = "";
            focusHandler.removeCallbacks(scrollAnnounce);
            focusHandler.removeCallbacks(windowAnnounce);
            focusHandler.removeCallbacks(contentAnnounce);
            super.onAccessibilityEvent(event);
            focusHandler.postDelayed(windowAnnounce, 450L);
            return;
        }

        if (type == AccessibilityEvent.TYPE_VIEW_SCROLLED) {
            scheduleScrollAnnouncement();
            return;
        }

        if (type == AccessibilityEvent.TYPE_VIEW_HOVER_ENTER) {
            focusHandler.removeCallbacks(windowAnnounce);
            focusHandler.removeCallbacks(contentAnnounce);
            lastHoverAt = now;
            AccessibilityNodeInfo node = event.getSource();
            if (node != null) {
                playTick();
                lastHoverKey = nodeKey(node);
                lastFocusedKey = lastHoverKey;
                lastSpokenNodeKey = "";
                lastSpokenBase = "";
                internalFocusMove = true;
                node.performAction(AccessibilityNodeInfo.ACTION_ACCESSIBILITY_FOCUS);
                focusHandler.postDelayed(() -> internalFocusMove = false, 700L);
                sayNode(node);
            }
            return;
        }

        if (type == AccessibilityEvent.TYPE_VIEW_ACCESSIBILITY_FOCUSED) {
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

        if (type == AccessibilityEvent.TYPE_WINDOW_CONTENT_CHANGED) {
            scheduleContentAnnouncement();
            return;
        }

        super.onAccessibilityEvent(event);
    }

    @Override
    public boolean onKeyEvent(KeyEvent event) {
        if (event.getAction() != KeyEvent.ACTION_DOWN || event.getRepeatCount() > 0) {
            return super.onKeyEvent(event);
        }
        int keyCode = event.getKeyCode();
        SharedPreferences p = getSharedPreferences(SettingsActivity.PREFS_NAME, MODE_PRIVATE);
        int next = p.getInt(SettingsActivity.KEY_SHORTCUT_NEXT, -1);
        int previous = p.getInt(SettingsActivity.KEY_SHORTCUT_PREVIOUS, -1);
        int scroll = p.getInt(SettingsActivity.KEY_SHORTCUT_SCROLL, -1);
        if (next != -1 && keyCode == next) {
            moveAccessibilityFocus(true);
            return true;
        }
        if (previous != -1 && keyCode == previous) {
            moveAccessibilityFocus(false);
            return true;
        }
        if (scroll != -1 && keyCode == scroll && isKeyguardLocked()) {
            return unlockWithCorrectedSwipe();
        }
        return super.onKeyEvent(event);
    }

    @Override
    public boolean onGesture(int gestureId) {
        switch (gestureId) {
            case LEGACY_SWIPE_RIGHT:
                return moveAccessibilityFocus(true);
            case LEGACY_SWIPE_LEFT:
                return moveAccessibilityFocus(false);
            case LEGACY_DOUBLE_TAP:
                return clickAccessibilityFocus();
            case API_30_DOUBLE_TAP:
                return clickAccessibilityFocus();
            case LEGACY_SWIPE_DOWN:
                return scrollAccessibilityFocus(true);
            case LEGACY_SWIPE_UP:
                return scrollAccessibilityFocus(false);
            default:
                break;
        }

        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.R) {
            if (gestureId == API_30_DOUBLE_TAP
                    || gestureId == API_30_DOUBLE_TAP_AND_HOLD
                    || gestureId == API_30_TWO_FINGER_SWIPE_UP
                    || gestureId == API_30_TWO_FINGER_SWIPE_DOWN) {
                return false;
            }
        }
        return super.onGesture(gestureId);
    }

    private boolean isKeyguardLocked() {
        KeyguardManager manager = (KeyguardManager) getSystemService(KEYGUARD_SERVICE);
        return manager != null && manager.isKeyguardLocked();
    }

    private boolean unlockWithCorrectedSwipe() {
        int width = getResources().getDisplayMetrics().widthPixels;
        int height = getResources().getDisplayMetrics().heightPixels;
        Path path = new Path();
        path.moveTo(width / 2f, height * 0.88f);
        path.lineTo(width / 2f, height * 0.20f);
        GestureDescription gesture = new GestureDescription.Builder()
                .addStroke(new GestureDescription.StrokeDescription(path, 0, 300))
                .build();
        return dispatchGesture(gesture, null, null);
    }

    private boolean moveAccessibilityFocus(boolean forward) {
        AccessibilityNodeInfo root = getRootInActiveWindow();
        if (root == null) {
            return false;
        }

        List<AccessibilityNodeInfo> nodes = new ArrayList<>();
        collectFocusableNodes(root, nodes);
        if (nodes.isEmpty()) {
            speakLabel("Nothing to read");
            return false;
        }

        sortByPosition(nodes);

        AccessibilityNodeInfo focused = findAccessibilityFocus(root);
        int current = -1;
        for (int i = 0; i < nodes.size(); i++) {
            if (focused != null && sameNode(nodes.get(i), focused)) {
                current = i;
                break;
            }
            if (current < 0 && focused == null && !lastFocusedKey.isEmpty()
                    && nodeKey(nodes.get(i)).equals(lastFocusedKey)) {
                current = i;
            }
        }

        int step = forward ? 1 : -1;
        int index = current < 0 ? (forward ? 0 : nodes.size() - 1) : current + step;

        while (index >= 0 && index < nodes.size()) {
            AccessibilityNodeInfo target = nodes.get(index);
            if (target.isVisibleToUser()) {
                internalFocusMove = true;
                boolean moved = target.performAction(AccessibilityNodeInfo.ACTION_ACCESSIBILITY_FOCUS);
                if (moved) {
                    focusHandler.postDelayed(() -> internalFocusMove = false, 700L);
                    lastFocusedKey = nodeKey(target);
                    lastSpokenBase = "";
                    lastSpokenNodeKey = "";
                    playNavigationTick();
                    sayNode(target);
                    return true;
                }
                internalFocusMove = false;
            }
            index += step;
        }

        if (scrollAccessibilityFocus(forward)) {
            focusHandler.postDelayed(() -> {
                AccessibilityNodeInfo r = getRootInActiveWindow();
                if (r == null) {
                    return;
                }
                AccessibilityNodeInfo first = findFirstVisibleItem(r);
                if (first != null) {
                    first.performAction(AccessibilityNodeInfo.ACTION_ACCESSIBILITY_FOCUS);
                    lastFocusedKey = nodeKey(first);
                    lastSpokenBase = "";
                    lastSpokenNodeKey = "";
                    playNavigationTick();
                    sayNode(first);
                }
            }, 350L);
            return true;
        }

        speakLabel(forward ? "End of list" : "Start of list");
        return false;
    }

    private boolean clickAccessibilityFocus() {
        AccessibilityNodeInfo node = findAccessibilityFocus(getRootInActiveWindow());
        while (node != null && !node.isClickable()) {
            node = node.getParent();
        }
        return node != null && node.performAction(AccessibilityNodeInfo.ACTION_CLICK);
    }

    private boolean scrollAccessibilityFocus(boolean forward) {
        AccessibilityNodeInfo root = getRootInActiveWindow();
        if (root == null) {
            return false;
        }

        if (isYouTubePackage(root)) {
            return swipeForYouTube(forward);
        }

        AccessibilityNodeInfo node = findAccessibilityFocus(root);
        if (node == null) {
            node = root;
        }
        while (node != null && !node.isScrollable()) {
            node = node.getParent();
        }
        if (node == null) {
            return false;
        }
        boolean moved = node.performAction(forward
                ? AccessibilityNodeInfo.ACTION_SCROLL_FORWARD
                : AccessibilityNodeInfo.ACTION_SCROLL_BACKWARD);
        if (moved) {
            scheduleScrollAnnouncement();
        }
        return moved;
    }

    private void scheduleScrollAnnouncement() {
        focusHandler.removeCallbacks(scrollAnnounce);
        focusHandler.postDelayed(scrollAnnounce, 220L);
    }

    private void scheduleContentAnnouncement() {
        focusHandler.removeCallbacks(contentAnnounce);
        focusHandler.postDelayed(contentAnnounce, CONTENT_ANNOUNCE_DELAY_MS);
    }

    private void announceChangedContent() {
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
    }

    private void announceScrolledItem() {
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
    }

    private AccessibilityNodeInfo findFirstVisibleItem(AccessibilityNodeInfo root) {
        List<AccessibilityNodeInfo> nodes = new ArrayList<>();
        collectFocusableNodes(root, nodes);
        sortByPosition(nodes);

        int screenHeight = getResources().getDisplayMetrics().heightPixels;

        for (AccessibilityNodeInfo node : nodes) {
            if (!node.isVisibleToUser()) {
                continue;
            }
            if (resolveSpokenLabel(node, 0) == null) {
                continue;
            }

            Rect bounds = new Rect();
            node.getBoundsInScreen(bounds);
            if (bounds.height() <= 0 || bounds.width() <= 0) {
                continue;
            }
            if (bounds.height() > screenHeight * 0.6f) {
                continue;
            }
            if (bounds.bottom <= 0 || bounds.top >= screenHeight) {
                continue;
            }
            return node;
        }
        return null;
    }

    private void announceCurrentItem() {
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
    }

    private void playTick() {
        try {
            if (tickGenerator == null) {
                tickGenerator = new ToneGenerator(AudioManager.STREAM_MUSIC, 35);
            }
            tickGenerator.startTone(ToneGenerator.TONE_PROP_BEEP, 25);
        } catch (Exception ignored) {
        }
    }

    private void playNavigationTick() {
        SharedPreferences p = getSharedPreferences(
                SettingsActivity.PREFS_NAME, MODE_PRIVATE);
        if (!p.getBoolean(SettingsActivity.KEY_NAVIGATION_SOUND, true)) {
            return;
        }
        try {
            if (tickGenerator == null) {
                tickGenerator = new ToneGenerator(AudioManager.STREAM_MUSIC, 35);
            }
            tickGenerator.startTone(ToneGenerator.TONE_PROP_ACK, 35);
        } catch (Exception ignored) {
        }
    }

    private void sayNode(AccessibilityNodeInfo node) {
        if (node == null) {
            return;
        }

        String label = resolveSpokenLabel(node, 0);
        if (label == null || label.trim().isEmpty()) {
            label = fallbackRole(node);
        }
        label = label.trim();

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

    private String describeState(AccessibilityNodeInfo node) {
        if (node == null) {
            return "";
        }

        boolean toggle = node.isCheckable();
        CharSequence className = node.getClassName();
        if (className != null) {
            String name = className.toString();
            if (name.contains("Switch") || name.contains("ToggleButton")) {
                toggle = true;
            }
        }

        if (toggle) {
            return node.isChecked() ? "on" : "off";
        }
        return "";
    }

    private boolean hasStateSuffix(String label) {
        return label.matches("(?i).*(off|on)\\s*$");
    }

    private String normalizeForRepeat(String label) {
        return label.toLowerCase(Locale.US)
                .replaceAll("(?i)(,\\s*)?(off|on)\\s*$", "")
                .replaceAll("\\s+", " ")
                .trim();
    }

    private String resolveSpokenLabel(AccessibilityNodeInfo node, int depth) {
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

        return null;
    }

    private String fallbackRole(AccessibilityNodeInfo node) {
        if (node.isEditable()) {
            return "edit field";
        }
        if (node.isCheckable()) {
            return "checkbox";
        }
        if (node.isClickable()) {
            return "button";
        }
        if (node.isScrollable()) {
            return "scroll area";
        }

        CharSequence className = node.getClassName();
        if (className != null) {
            String name = className.toString();
            if (name.contains("Button")) {
                return "button";
            }
            if (name.contains("ImageView")) {
                return "image";
            }
            if (name.contains("TextView")) {
                return "text";
            }
        }

        return "item";
    }

    private String ownLabel(AccessibilityNodeInfo node) {
        if (node == null) {
            return null;
        }
        try {
            Method method = MasumAccessibilityService.class.getDeclaredMethod(
                    "nodeOwnLabel", AccessibilityNodeInfo.class);
            method.setAccessible(true);
            Object result = method.invoke(this, node);
            if (result instanceof CharSequence) {
                String text = result.toString().trim();
                if (text.length() > 0) {
                    return text;
                }
            }
        } catch (Exception ignored) {
        }

        CharSequence description = node.getContentDescription();
        if (description != null && description.toString().trim().length() > 0) {
            return description.toString().trim();
        }
        CharSequence text = node.getText();
        if (text != null && text.toString().trim().length() > 0) {
            return text.toString().trim();
        }
        return null;
    }

    private boolean isCompactReadableGroup(AccessibilityNodeInfo node) {
        if (node == null || ownLabel(node) != null
                || node.getChildCount() == 0 || node.getChildCount() > 12) {
            return false;
        }

        Rect bounds = new Rect();
        node.getBoundsInScreen(bounds);
        int screenHeight = getResources().getDisplayMetrics().heightPixels;
        if (bounds.height() <= 0 || bounds.width() <= 0
                || bounds.height() > screenHeight * 0.30f) {
            return false;
        }

        return resolveSpokenLabel(node, 1) != null;
    }

    private void speakLabel(String text) {
        if (text == null || text.trim().length() == 0) {
            return;
        }
        try {
            Field field = MasumAccessibilityService.class.getDeclaredField("tts");
            field.setAccessible(true);
            Object engine = field.get(this);
            if (engine instanceof TextToSpeech) {
                TextToSpeech tts = (TextToSpeech) engine;
                tts.speak(text, TextToSpeech.QUEUE_FLUSH, null,
                        "masum-" + SystemClock.uptimeMillis());
            }
        } catch (Exception ignored) {
        }
    }

    private boolean isYouTubePackage(AccessibilityNodeInfo root) {
        CharSequence packageName = root.getPackageName();
        return packageName != null
                && packageName.toString().toLowerCase(Locale.US).contains("youtube");
    }

    private boolean swipeForYouTube(boolean forward) {
        int width = getResources().getDisplayMetrics().widthPixels;
        int height = getResources().getDisplayMetrics().heightPixels;
        float x = width / 2f;
        float startY = forward ? height * 0.78f : height * 0.22f;
        float endY = forward ? height * 0.22f : height * 0.78f;

        Path path = new Path();
        path.moveTo(x, startY);
        path.lineTo(x, endY);

        GestureDescription gesture = new GestureDescription.Builder()
                .addStroke(new GestureDescription.StrokeDescription(path, 0, 280))
                .build();
        return dispatchGesture(gesture, null, null);
    }

    private void collectFocusableNodes(AccessibilityNodeInfo node, List<AccessibilityNodeInfo> nodes) {
        if (node == null || !node.isVisibleToUser() || nodes.size() >= MAX_LEGACY_NODES) {
            return;
        }

        if (ownLabel(node) != null
                || isCompactReadableGroup(node)
                || node.isFocusable()
                || node.isClickable()
                || node.isEditable()
                || node.isAccessibilityFocused()) {
            nodes.add(node);
        }

        for (int i = 0; i < node.getChildCount() && nodes.size() < MAX_LEGACY_NODES; i++) {
            collectFocusableNodes(node.getChild(i), nodes);
        }
    }

    private void sortByPosition(List<AccessibilityNodeInfo> nodes) {
        nodes.sort((first, second) -> {
            Rect firstBounds = new Rect();
            Rect secondBounds = new Rect();
            first.getBoundsInScreen(firstBounds);
            second.getBoundsInScreen(secondBounds);

            int topCompare = Integer.compare(firstBounds.top, secondBounds.top);
            return topCompare != 0
                    ? topCompare
                    : Integer.compare(firstBounds.left, secondBounds.left);
        });
    }

    private AccessibilityNodeInfo findAccessibilityFocus(AccessibilityNodeInfo node) {
        if (node == null) {
            return null;
        }
        if (node.isAccessibilityFocused()) {
            return node;
        }
        for (int i = 0; i < node.getChildCount(); i++) {
            AccessibilityNodeInfo focused = findAccessibilityFocus(node.getChild(i));
            if (focused != null) {
                return focused;
            }
        }
        return null;
    }

    private boolean sameNode(AccessibilityNodeInfo first, AccessibilityNodeInfo second) {
        return first != null && second != null && nodeKey(first).equals(nodeKey(second));
    }

    private String nodeKey(AccessibilityNodeInfo node) {
        if (node == null) {
            return "";
        }
        String viewId = node.getViewIdResourceName();
        if (viewId == null) {
            viewId = "";
        }
        Rect bounds = new Rect();
        node.getBoundsInScreen(bounds);
        return viewId + ":" + bounds.flattenToString();
    }
}