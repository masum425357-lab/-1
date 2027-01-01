package com.masum.screenreader;

import android.accessibilityservice.AccessibilityService;
import android.accessibilityservice.AccessibilityServiceInfo;
import android.accessibilityservice.GestureDescription;
import android.app.KeyguardManager;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Path;
import android.graphics.Rect;
import android.media.AudioAttributes;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.ResultReceiver;
import android.os.SystemClock;
import android.speech.tts.TextToSpeech;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class MasumAccessibilityService extends AccessibilityService {
    private static final long REPEAT_WINDOW_MS = 2000L;
    private static final int MAX_NODES = 500;
    private static final int MAX_GROUP_DEPTH = 6;
    private static final int MAX_GROUP_ITEMS = 20;
    private static final int MAX_GROUP_CHARS = Integer.MAX_VALUE;
    private static final int MAX_GROUP_ANCESTORS = 4;

    private final Handler focusHandler = new Handler(Looper.getMainLooper());
    private final Runnable announcePhysicalFocus = this::announceCurrentFocus;

    private TextToSpeech tts;
    private String lastTtsLanguage = "";
    private boolean ttsReady;
    private SharedPreferences prefs;
    private String lastSpoken = "";
    private long lastSpokenAt;
    private String lastAnnouncedKey = "";
    private long lastAnnouncedAt;
    private AccessibilityNodeInfo currentFocus;
    private int textIndex = -1;
    private boolean suspended;
    private String lastEditedKey = "";
    private String lastEditedText = "";

    @Override
    protected void onServiceConnected() {
        super.onServiceConnected();
        prefs = getSharedPreferences(SettingsActivity.PREFS_NAME, MODE_PRIVATE);

        initializeTts("com.google.android.tts");
    }

    private void initializeTts(String engine) {
        if (tts != null) {
            tts.shutdown();
            tts = null;
        }
        ttsReady = false;
        lastTtsLanguage = "";
        tts = new TextToSpeech(this, status -> {
            if (status != TextToSpeech.SUCCESS || tts == null) {
                if (engine != null) {
                    initializeTts(null);
                }
                return;
            }
            tts.setAudioAttributes(new AudioAttributes.Builder()
                    .setUsage(AudioAttributes.USAGE_ASSISTANCE_ACCESSIBILITY)
                    .setContentType(AudioAttributes.CONTENT_TYPE_SPEECH)
                    .build());
            applyIndianBengaliVoice();
            applySpeechSettings();
            ttsReady = true;
            speak("মাসুম স্ক্রিন রিডার চালু হয়েছে", true);
        }, engine);
    }

    private void applyIndianBengaliVoice() {
        if (tts == null || "bn-IN".equals(lastTtsLanguage)) {
            return;
        }
        int result = tts.setLanguage(new Locale("bn", "IN"));
        if (result == TextToSpeech.LANG_MISSING_DATA
                || result == TextToSpeech.LANG_NOT_SUPPORTED) {
            return;
        }
        android.speech.tts.Voice fallback = null;
        android.speech.tts.Voice female = null;
        android.speech.tts.Voice femaleOffline = null;
        java.util.Set<android.speech.tts.Voice> voices = tts.getVoices();
        if (voices != null) {
            for (android.speech.tts.Voice voice : voices) {
                Locale locale = voice.getLocale();
                if (!"bn".equals(locale.getLanguage()) || !"IN".equals(locale.getCountry())) {
                    continue;
                }
                String name = voice.getName() == null
                        ? "" : voice.getName().toLowerCase(Locale.US);
                boolean isFemale = name.contains("female")
                        || name.contains("bnf")
                        || name.contains("bn-in-x-bnf");
                if (isFemale && !voice.isNetworkConnectionRequired()) {
                    femaleOffline = voice;
                    break;
                }
                if (isFemale && female == null) {
                    female = voice;
                }
                if (!isFemale && fallback == null) {
                    fallback = voice;
                }
            }
        }
        android.speech.tts.Voice best = femaleOffline != null
                ? femaleOffline : (female != null ? female : fallback);
        if (best != null) {
            tts.setVoice(best);
        }
        lastTtsLanguage = "bn-IN";
    }

    private boolean isBengaliText(String text) {
        if (text == null) {
            return false;
        }
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (c >= '\u0980' && c <= '\u09FF') {
                return true;
            }
        }
        return false;
    }

    private void applyLanguageForText(String text) {
        applyIndianBengaliVoice();
    }

    private void applySpeechSettings() {
        if (tts == null) {
            return;
        }
        int rate = prefs == null ? 95 : prefs.getInt(SettingsActivity.KEY_SPEECH_RATE, 95);
        int pitch = prefs == null ? 100 : prefs.getInt(SettingsActivity.KEY_SPEECH_PITCH, 100);
        tts.setSpeechRate(Math.max(0.5f, Math.min(2.0f, rate / 100f)));
        tts.setPitch(Math.max(0.5f, Math.min(2.0f, pitch / 100f)));
    }


    @Override
    public void onAccessibilityEvent(AccessibilityEvent event) {
        if (event == null || suspended) {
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

        if (type == AccessibilityEvent.TYPE_ANNOUNCEMENT) {
            for (CharSequence text : event.getText()) {
                if (text != null && text.toString().trim().length() > 0) {
                    speak(text.toString(), true);
                    break;
                }
            }
            return;
        }

        if (type == AccessibilityEvent.TYPE_WINDOW_STATE_CHANGED) {
            announceWindow(event);
            return;
        }

        if (type == AccessibilityEvent.TYPE_VIEW_TEXT_CHANGED) {
            announceTextChange(event);
            return;
        }

        if (type == AccessibilityEvent.TYPE_VIEW_TEXT_TRAVERSED_AT_MOVEMENT_GRANULARITY) {
            announceTraversedText(event);
            return;
        }

        if (type == AccessibilityEvent.TYPE_VIEW_SCROLLED) {
            return;
        }

        if (type != AccessibilityEvent.TYPE_VIEW_HOVER_ENTER
                && type != AccessibilityEvent.TYPE_VIEW_FOCUSED
                && type != AccessibilityEvent.TYPE_VIEW_ACCESSIBILITY_FOCUSED
                && type != AccessibilityEvent.TYPE_WINDOW_CONTENT_CHANGED) {
            return;
        }

        AccessibilityNodeInfo node = event.getSource();
        if (node == null) {
            node = getRootInActiveWindow();
        }
        if (node == null || !node.isVisibleToUser()) {
            return;
        }


        setFocus(node);
        announceItem(node);
    }

    private void announceWindow(AccessibilityEvent event) {
        textIndex = -1;
        lastAnnouncedKey = "";
        boolean announceTitles = prefs == null
                || prefs.getBoolean(SettingsActivity.KEY_ANNOUNCE_WINDOW_TITLES, true);
        String title = null;
        for (CharSequence text : event.getText()) {
            if (text != null && text.toString().trim().length() > 0) {
                title = text.toString().trim();
                break;
            }
        }

        if (announceTitles && title != null) {
            applyLanguageForText(title);
            applyLanguageForText(title);
            applyLanguageForText(title);
            applyLanguageForText(title);
            applyLanguageForText(title);
            applyLanguageForText(title);
            applyLanguageForText(title);
            applyLanguageForText(title);
            applyLanguageForText(title);
            applyLanguageForText(title);
            applyLanguageForText(title);
            applyLanguageForText(title);
            applyLanguageForText(title);
            applyLanguageForText(title);
            applyLanguageForText(title);
            applyLanguageForText(title);
            applyLanguageForText(title);
            applyLanguageForText(title);
            applyLanguageForText(title);
            applyLanguageForText(title);
            applyLanguageForText(title);
            applyLanguageForText(title);
            applyLanguageForText(title);
            applyLanguageForText(title);
            applyLanguageForText(title);
            applyLanguageForText(title);
            applyLanguageForText(title);
            applyLanguageForText(title);
            speak(title, true);
        }
    }

    private void announceTextChange(AccessibilityEvent event) {
        AccessibilityNodeInfo source = event.getSource();
        if (source == null) {
            return;
        }

        setFocus(source);
        boolean passwordField = source.isPassword();
        if (passwordField && (prefs == null
                || !prefs.getBoolean(SettingsActivity.KEY_READ_PASSWORD_CHARS, false))) {
            return;
        }

        String current = "";
        for (CharSequence text : event.getText()) {
            if (text != null) {
                current = text.toString();
                break;
            }
        }
        if (current.isEmpty() && source.getText() != null) {
            current = source.getText().toString();
        }

        String key = editedNodeKey(source);
        if (!key.equals(lastEditedKey)) {
            lastEditedKey = key;
            lastEditedText = "";
        }

        String previous = lastEditedText;
        lastEditedText = current;
        if (current.equals(previous)) {
            return;
        }

        if (passwordField) {
            announcePasswordChange(previous, current);
            return;
        }

        if (current.length() > previous.length() && current.startsWith(previous)) {
            speak(current.substring(previous.length()), true);
        } else if (previous.length() > current.length() && previous.startsWith(current)) {
            speak("মুছে ফেলা হয়েছে", true);
        } else if (!current.isEmpty()) {
            speak(String.valueOf(current.charAt(current.length() - 1)), true);
        } else {
            speak("খালি", true);
        }
    }

    private void announcePasswordChange(String previous, String current) {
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

    private void announceTraversedText(AccessibilityEvent event) {
        String text = "";
        for (CharSequence value : event.getText()) {
            if (value != null && value.length() > 0) {
                text = value.toString();
                break;
            }
        }

        if (text.trim().isEmpty()) {
            if (!text.isEmpty()) {
                speak("স্পেস", true);
            }
            return;
        }
        speak(text.trim(), true);
    }

    private String editedNodeKey(AccessibilityNodeInfo node) {
        String viewId = node.getViewIdResourceName();
        if (viewId == null) {
            viewId = "";
        }
        Rect bounds = new Rect();
        node.getBoundsInScreen(bounds);
        return viewId + ":" + bounds.flattenToString();
    }

    @Override
    public boolean onKeyEvent(KeyEvent event) {
        if (event.getAction() != KeyEvent.ACTION_DOWN || event.getRepeatCount() > 0) {
            return super.onKeyEvent(event);
        }

        int keyCode = event.getKeyCode();
        int toggleKey = shortcut(SettingsActivity.KEY_SHORTCUT_SUSPEND);
        if (toggleKey == -1) {
            toggleKey = shortcut(SettingsActivity.KEY_SHORTCUT_RESUME);
        }
        if (keyCode == toggleKey) {
            toggleSuspend();
            return true;
        }
        if (suspended) {
            return super.onKeyEvent(event);
        }
        if (keyCode == shortcut(SettingsActivity.KEY_SHORTCUT_NEXT)) {
            moveFocus(true);
            return true;
        }
        if (keyCode == shortcut(SettingsActivity.KEY_SHORTCUT_PREVIOUS)) {
            moveFocus(false);
            return true;
        }
        if (keyCode == shortcut(SettingsActivity.KEY_SHORTCUT_SCROLL)) {
            scroll(true);
            return true;
        }

        if (isNavigationKey(keyCode)) {
            schedulePhysicalFocusAnnouncement();
        }
        return super.onKeyEvent(event);
    }

    private boolean isNavigationKey(int keyCode) {
        return keyCode == KeyEvent.KEYCODE_DPAD_UP
                || keyCode == KeyEvent.KEYCODE_DPAD_DOWN
                || keyCode == KeyEvent.KEYCODE_DPAD_LEFT
                || keyCode == KeyEvent.KEYCODE_DPAD_RIGHT
                || keyCode == KeyEvent.KEYCODE_TAB
                || keyCode == KeyEvent.KEYCODE_MOVE_HOME
                || keyCode == KeyEvent.KEYCODE_MOVE_END
                || keyCode == KeyEvent.KEYCODE_PAGE_UP
                || keyCode == KeyEvent.KEYCODE_PAGE_DOWN;
    }

    private void schedulePhysicalFocusAnnouncement() {
        focusHandler.removeCallbacks(announcePhysicalFocus);
        focusHandler.postDelayed(announcePhysicalFocus, 300);
    }

    private void announceCurrentFocus() {
        if (suspended) {
            return;
        }

        AccessibilityNodeInfo root = getRootInActiveWindow();
        if (root == null) {
            return;
        }

        AccessibilityNodeInfo focused = findInputFocus(root);
        if (focused == null) {
            focused = findAccessibilityFocus(root);
        }
        if (focused == null || sameNode(focused, currentFocus)) {
            return;
        }

        setFocus(focused);
        announceItem(focused);
    }

    private AccessibilityNodeInfo findInputFocus(AccessibilityNodeInfo node) {
        if (node == null) {
            return null;
        }
        if (node.isFocused()) {
            return node;
        }
        for (int i = 0; i < node.getChildCount(); i++) {
            AccessibilityNodeInfo focused = findInputFocus(node.getChild(i));
            if (focused != null) {
                return focused;
            }
        }
        return null;
    }

    private AccessibilityNodeInfo currentEditableNode() {
        AccessibilityNodeInfo node = currentFocus;
        while (node != null && !node.isEditable()) {
            node = node.getParent();
        }
        if (node != null) {
            return node;
        }

        AccessibilityNodeInfo root = getRootInActiveWindow();
        if (root == null) {
            return null;
        }
        AccessibilityNodeInfo focused = root.findFocus(AccessibilityNodeInfo.FOCUS_INPUT);
        if (focused != null && focused.isEditable()) {
            return focused;
        }
        return null;
    }

    private boolean openTextEditor() {
        AccessibilityNodeInfo node = currentEditableNode();
        if (node == null) {
            speak("আগে লেখার জায়গা নির্বাচন করুন", true);
            return false;
        }
        if (node.isPassword()) {
            speak("পাসওয়ার্ড সম্পাদনা করা যাবে না", true);
            return false;
        }

        CharSequence currentText = node.getText();
        String text = currentText == null ? "" : currentText.toString();
        ResultReceiver receiver = new ResultReceiver(new Handler(Looper.getMainLooper())) {
            @Override
            protected void onReceiveResult(int resultCode, Bundle resultData) {
                if (resultCode != android.app.Activity.RESULT_OK || resultData == null) {
                    return;
                }
                String updated = resultData.getString(TextEditorActivity.EXTRA_TEXT);
                if (updated == null) {
                    return;
                }
                Bundle arguments = new Bundle();
                arguments.putCharSequence(
                        AccessibilityNodeInfo.ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE,
                        updated);
                boolean applied = node.performAction(
                        AccessibilityNodeInfo.ACTION_SET_TEXT, arguments);
                speak(applied ? "লেখা প্রয়োগ হয়েছে" : "লেখা প্রয়োগ করা যায়নি", true);
            }
        };

        Intent intent = new Intent(this, TextEditorActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        intent.putExtra(TextEditorActivity.EXTRA_TEXT, text);
        intent.putExtra(TextEditorActivity.EXTRA_RECEIVER, receiver);
        startActivity(intent);
        return true;
    }

    private boolean moveTextCursor(int granularity, boolean forward) {
        AccessibilityNodeInfo node = currentEditableNode();
        if (node == null) {
            speak("আগে লেখার জায়গা নির্বাচন করুন", true);
            return false;
        }

        Bundle arguments = new Bundle();
        arguments.putInt(
                AccessibilityNodeInfo.ACTION_ARGUMENT_MOVEMENT_GRANULARITY_INT,
                granularity);

        boolean moved = node.performAction(
                forward
                        ? AccessibilityNodeInfo.ACTION_NEXT_AT_MOVEMENT_GRANULARITY
                        : AccessibilityNodeInfo.ACTION_PREVIOUS_AT_MOVEMENT_GRANULARITY,
                arguments);

        if (!moved) {
            speak(forward ? "লেখার শেষে পৌঁছেছে" : "লেখার শুরুতে পৌঁছেছে", true);
        }
        return moved;
    }

    private int shortcut(String prefKey) {
        return prefs == null ? -1 : prefs.getInt(prefKey, -1);
    }

    private void toggleSuspend() {
        if (suspended) {
            resumeReading();
        } else {
            suspendReading();
        }
    }

    private void suspendReading() {
        suspended = true;
        setTouchExplorationEnabled(false);
        if (tts != null) {
            tts.stop();
        }
        speakControl("স্ক্রিন রিডার স্থগিত");
    }

    private void resumeReading() {
        suspended = false;
        setTouchExplorationEnabled(true);
        speakControl("স্ক্রিন রিডার আবার চালু");
        lastAnnouncedKey = "";
        if (currentFocus != null) {
            announceItem(currentFocus);
        }
    }

    private void setTouchExplorationEnabled(boolean enabled) {
        AccessibilityServiceInfo info = getServiceInfo();
        if (info == null) {
            return;
        }
        if (enabled) {
            info.flags |= AccessibilityServiceInfo.FLAG_REQUEST_TOUCH_EXPLORATION_MODE;
        } else {
            info.flags &= ~AccessibilityServiceInfo.FLAG_REQUEST_TOUCH_EXPLORATION_MODE;
        }
        setServiceInfo(info);
    }

    private boolean longClickFocused() {
        AccessibilityNodeInfo node = currentFocus;
        while (node != null && !node.isLongClickable()) {
            node = node.getParent();
        }
        if (node == null) {
            speak("এই আইটেমে লং প্রেস করা যায় না", true);
            return false;
        }
        boolean clicked = node.performAction(AccessibilityNodeInfo.ACTION_LONG_CLICK);
        if (!clicked) {
            speak("লং প্রেস করা যায়নি", true);
        }
        return clicked;
    }

    private boolean scroll(boolean forward) {
        if (isKeyguardLocked()) {
            return forward && unlockWithSwipe();
        }

        AccessibilityNodeInfo root = getRootInActiveWindow();
        if (root == null) {
            return false;
        }

        if (isYouTubePackage(root)) {
            return swipeForYouTube(forward);
        }

        AccessibilityNodeInfo node = currentFocus != null ? currentFocus : root;
        while (node != null && !node.isScrollable()) {
            node = node.getParent();
        }

        if (node == null) {
            speak("স্ক্রল করার মতো কিছু নেই", true);
            return false;
        }

        boolean moved = node.performAction(forward
                ? AccessibilityNodeInfo.ACTION_SCROLL_FORWARD
                : AccessibilityNodeInfo.ACTION_SCROLL_BACKWARD);
        if (!moved) {
            speak(forward ? "শেষ পর্যন্ত পৌঁছেছে" : "শুরুতে পৌঁছেছে", true);
        }
        return moved;
    }

    private boolean isKeyguardLocked() {
        KeyguardManager keyguardManager =
                (KeyguardManager) getSystemService(KEYGUARD_SERVICE);
        return keyguardManager != null && keyguardManager.isKeyguardLocked();
    }

    private boolean unlockWithSwipe() {
        int width = getResources().getDisplayMetrics().widthPixels;
        int height = getResources().getDisplayMetrics().heightPixels;

        Path path = new Path();
        path.moveTo(width / 2f, height * 0.88f);
        path.lineTo(width / 2f, height * 0.20f);

        GestureDescription gesture = new GestureDescription.Builder()
                .addStroke(new GestureDescription.StrokeDescription(
                        path, SystemClock.uptimeMillis(), 240))
                .build();
        return dispatchGesture(gesture, null, null);
    }

    private boolean isYouTubePackage(AccessibilityNodeInfo root) {
        CharSequence packageName = root.getPackageName();
        return packageName != null
                && packageName.toString().toLowerCase(Locale.US).contains("youtube");
    }

    private boolean isBrowserPackage(AccessibilityNodeInfo node) {
        CharSequence packageName = node.getPackageName();
        if (packageName == null) {
            return false;
        }
        String name = packageName.toString().toLowerCase(Locale.US);
        return name.contains("chrome")
                || name.contains("firefox")
                || name.contains("browser")
                || name.contains("brave")
                || name.contains("opera")
                || name.contains("edge")
                || name.contains("sbrowser");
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
                .addStroke(new GestureDescription.StrokeDescription(
                        path, SystemClock.uptimeMillis(), 280))
                .build();
        return dispatchGesture(gesture, null, null);
    }

    private boolean moveFocus(boolean forward) {
        if (suspended) {
            speakControl("স্ক্রিন রিডার স্থগিত আছে");
            return false;
        }

        AccessibilityNodeInfo root = getRootInActiveWindow();
        if (root == null) {
            return false;
        }

        List<AccessibilityNodeInfo> nodes = new ArrayList<>();
        collectFocusableNodes(root, nodes);
        addMissingClickableNodes(root, nodes);
        if (nodes.isEmpty()) {
            speak("পড়ার মতো কিছু পাওয়া যায়নি", true);
            return false;
        }

        int current = -1;
        for (int i = 0; i < nodes.size(); i++) {
            if (sameNode(nodes.get(i), currentFocus)) {
                current = i;
                break;
            }
        }

        if (current < 0 && lastAnnouncedKey != null && !lastAnnouncedKey.isEmpty()) {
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
        setFocus(target);
        target.performAction(AccessibilityNodeInfo.ACTION_ACCESSIBILITY_FOCUS);
        announceItem(target);
        return true;
    }

    private boolean navigateText(boolean forward, boolean sentenceMode) {
        if (currentFocus == null) {
            speak("আগে কোনো লেখা নির্বাচন করুন", true);
            return false;
        }

        String text = itemLabel(resolveAnnouncementNode(currentFocus));
        if (text == null) {
            speak("এই উপাদানে পড়ার মতো লেখা নেই", true);
            return false;
        }

        List<String> units = splitSentences(text);
        if (units.isEmpty()) {
            speak("এই উপাদানে পড়ার মতো লেখা নেই", true);
            return false;
        }

        if (textIndex < 0 || textIndex >= units.size()) {
            textIndex = forward ? 0 : units.size() - 1;
        } else {
            textIndex = Math.max(0, Math.min(units.size() - 1,
                    textIndex + (forward ? 1 : -1)));
        }

        speak(units.get(textIndex), true);
        return true;
    }

    private List<String> splitSentences(String text) {
        List<String> sentences = new ArrayList<>();
        for (String sentence : text.split("(?<=[।.!?])\\s+")) {
            if (!sentence.trim().isEmpty()) {
                sentences.add(sentence.trim());
            }
        }
        return sentences;
    }

    private boolean activateFocused() {
        AccessibilityNodeInfo node = currentFocus;
        while (node != null && !node.isClickable()) {
            node = node.getParent();
        }

        if (node == null) {
            speak("কোনো বাটন নির্বাচিত নেই", true);
            return false;
        }

        boolean clicked = node.performAction(AccessibilityNodeInfo.ACTION_CLICK);
        if (!clicked) {
            speak("এটি চালু করা যায়নি", true);
        }
        return clicked;
    }

    private void setFocus(AccessibilityNodeInfo node) {
        currentFocus = node;
        textIndex = -1;
    }

    private AccessibilityNodeInfo resolveAnnouncementNode(AccessibilityNodeInfo source) {
        if (source == null) {
            return null;
        }

        if (source.isClickable() && nodeOwnLabel(source) != null) {
            return source;
        }

        if (isBrowserPackage(source) && nodeOwnLabel(source) != null) {
            return source;
        }

        AccessibilityNodeInfo best = source;
        AccessibilityNodeInfo candidate = source;
        int screenHeight = getResources().getDisplayMetrics().heightPixels;

        for (int level = 0; level < MAX_GROUP_ANCESTORS; level++) {
            AccessibilityNodeInfo parent = candidate.getParent();
            if (parent == null || parent.isScrollable()) {
                break;
            }

            Rect bounds = new Rect();
            parent.getBoundsInScreen(bounds);
            if (bounds.height() <= 0 || bounds.height() > screenHeight * 0.5f) {
                break;
            }

            boolean canGroup = parent.isClickable() || parent.isFocusable();
            if (canGroup && countDescendantLabels(parent) >= 2) {
                best = parent;
            }
            candidate = parent;
        }

        return best;
    }

    private void announceItem(AccessibilityNodeInfo source) {
        AccessibilityNodeInfo item = resolveAnnouncementNode(source);
        if (item == null) {
            return;
        }

        String key = nodeKey(item);
        long now = SystemClock.uptimeMillis();
        if (key.equals(lastAnnouncedKey) && now - lastAnnouncedAt < REPEAT_WINDOW_MS) {
            return;
        }
        lastAnnouncedKey = key;
        lastAnnouncedAt = now;
        announceLabel(item, bestButtonLabel(item));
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
        return viewId + ":" + bounds.flattenToString() + ":" + itemLabel(node);
    }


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

    private void announceLabel(AccessibilityNodeInfo node, String label) {
        if (node == null || label == null) {
            return;
        }

        boolean verbose = prefs == null
                || prefs.getBoolean(SettingsActivity.KEY_VERBOSE_DESCRIPTIONS, true);
        String role = verbose ? describeRole(node) : "";
        String state = verbose ? describeState(node) : "";
        StringBuilder message = new StringBuilder(label);
        if (role.length() > 0) {
            message.append(", ").append(role);
        }
        if (state.length() > 0) {
            message.append(", ").append(state);
        }

        String spoken = message.toString();
        long now = System.currentTimeMillis();
        if (spoken.equals(lastSpoken) && now - lastSpokenAt < 1200) {
            return;
        }

        lastSpoken = spoken;
        lastSpokenAt = now;
        applyLanguageForText(spoken);
        applyLanguageForText(spoken);
        applyLanguageForText(spoken);
        applyLanguageForText(spoken);
        applyLanguageForText(spoken);
        applyLanguageForText(spoken);
        applyLanguageForText(spoken);
        applyLanguageForText(spoken);
        applyLanguageForText(spoken);
        applyLanguageForText(spoken);
        applyLanguageForText(spoken);
        applyLanguageForText(spoken);
        applyLanguageForText(spoken);
        applyLanguageForText(spoken);
        applyLanguageForText(spoken);
        applyLanguageForText(spoken);
        applyLanguageForText(spoken);
        applyLanguageForText(spoken);
        applyLanguageForText(spoken);
        applyLanguageForText(spoken);
        applyLanguageForText(spoken);
        applyLanguageForText(spoken);
        applyLanguageForText(spoken);
        applyLanguageForText(spoken);
        applyLanguageForText(spoken);
        applyLanguageForText(spoken);
        applyLanguageForText(spoken);
        applyLanguageForText(spoken);
        speak(spoken, false);
    }

    private void collectFocusableNodes(AccessibilityNodeInfo node, List<AccessibilityNodeInfo> nodes) {
        if (node == null || !node.isVisibleToUser() || nodes.size() >= MAX_NODES) {
            return;
        }

        boolean hasLabel = nodeOwnLabel(node) != null;
        boolean screenReaderFocusable = Build.VERSION.SDK_INT >= Build.VERSION_CODES.P
                && node.isScreenReaderFocusable();
        if (hasLabel || node.isFocusable() || node.isClickable() || node.isEditable()
                || screenReaderFocusable) {
            boolean duplicate = false;
            for (AccessibilityNodeInfo existing : nodes) {
                if (sameNode(existing, node)) {
                    duplicate = true;
                    break;
                }
            }
            if (!duplicate) {
                nodes.add(node);
            }
        }

        for (int i = 0; i < node.getChildCount() && nodes.size() < MAX_NODES; i++) {
            collectFocusableNodes(node.getChild(i), nodes);
        }

        nodes.sort((first, second) -> {
            Rect firstBounds = new Rect();
            Rect secondBounds = new Rect();
            first.getBoundsInScreen(firstBounds);
            second.getBoundsInScreen(secondBounds);
            int topCompare = Integer.compare(firstBounds.top, secondBounds.top);
            return topCompare != 0 ? topCompare : Integer.compare(firstBounds.left, secondBounds.left);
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
        if (first == null || second == null) {
            return false;
        }

        Rect firstBounds = new Rect();
        Rect secondBounds = new Rect();
        first.getBoundsInScreen(firstBounds);
        second.getBoundsInScreen(secondBounds);

        return TextUtils.equals(first.getViewIdResourceName(), second.getViewIdResourceName())
                && firstBounds.equals(secondBounds)
                && TextUtils.equals(nodeOwnLabel(first), nodeOwnLabel(second));
    }

    private String itemLabel(AccessibilityNodeInfo node) {
        if (node == null) {
            return null;
        }
        if (node.isPassword()) {
            return "পাসওয়ার্ড";
        }

        List<String> parts = new ArrayList<>();
        String ownLabel = nodeOwnLabel(node);
        if (ownLabel != null && !ownLabel.isEmpty()) {
            parts.add(ownLabel);
        }
        collectDescendantLabels(node, parts, 0);
        if (parts.isEmpty()) {
            return node.isClickable() ? "বাটন" : null;
        }

        StringBuilder grouped = new StringBuilder();
        for (String part : parts) {
            if (grouped.length() > 0) {
                grouped.append(". ");
            }
            if (grouped.length() + part.length() > MAX_GROUP_CHARS) {
                break;
            }
            grouped.append(part);
        }
        return grouped.length() > 0 ? grouped.toString() : null;
    }

    private String nodeOwnLabel(AccessibilityNodeInfo node) {
        if (node == null) {
            return null;
        }
        return firstNonEmpty(node.getContentDescription(), node.getText(), node.getHintText());
    }

    private void collectDescendantLabels(AccessibilityNodeInfo node, List<String> labels, int depth) {
        if (node == null || depth > MAX_GROUP_DEPTH || labels.size() >= MAX_GROUP_ITEMS) {
            return;
        }

        for (int i = 0; i < node.getChildCount() && labels.size() < MAX_GROUP_ITEMS; i++) {
            AccessibilityNodeInfo child = node.getChild(i);
            if (child == null || !child.isVisibleToUser()) {
                continue;
            }

            String label = firstNonEmpty(child.getContentDescription(), child.getText(), child.getHintText());
            if (label != null) {
                label = label.trim();
                if (!label.isEmpty() && !labels.contains(label)) {
                    labels.add(label);
                }
            }

            collectDescendantLabels(child, labels, depth + 1);
        }
    }

    private int countDescendantLabels(AccessibilityNodeInfo node) {
        List<String> labels = new ArrayList<>();
        collectDescendantLabels(node, labels, 0);
        return labels.size();
    }

    private String describeRole(AccessibilityNodeInfo node) {
        CharSequence roleDescription = node.getExtras()
                .getCharSequence("AccessibilityNodeInfo.roleDescription");
        String translatedRole = translateRoleDescription(roleDescription);
        if (!translatedRole.isEmpty()) {
            return translatedRole;
        }

        CharSequence classNameValue = node.getClassName();
        String className = classNameValue == null ? "" : classNameValue.toString();

        if (className.contains("EditText")) {
            return "এডিট বক্স";
        }
        if (className.contains("CheckBox")) {
            return "চেক বক্স";
        }
        if (className.contains("RadioButton")) {
            return "রেডিও বাটন";
        }
        if (className.contains("Switch") || className.contains("ToggleButton")) {
            return "সুইচ";
        }
        if (className.contains("SeekBar") || className.contains("ProgressBar")) {
            return "স্লাইডার";
        }
        if (className.contains("Tab")) {
            return "ট্যাব";
        }
        if (className.contains("Link")) {
            return "লিংক";
        }
        if (className.contains("ImageButton")) {
            return "বাটন";
        }
        if (className.contains("Image")) {
            return "ছবি";
        }
        if (className.contains("Button") || node.isClickable()) {
            return "বাটন";
        }
        if (node.isEditable()) {
            return "লেখার জায়গা";
        }
        return "";
    }

    private String translateRoleDescription(CharSequence value) {
        if (value == null) {
            return "";
        }

        String role = value.toString().trim().toLowerCase(Locale.US);
        if (role.isEmpty()) {
            return "";
        }

        if (role.contains("link")) {
            return "লিংক";
        }
        if (role.contains("heading")) {
            return "শিরোনাম";
        }
        if (role.contains("list item")) {
            return "তালিকার আইটেম";
        }
        if (role.contains("list")) {
            return "তালিকা";
        }
        if (role.contains("button")) {
            return "বাটন";
        }
        if (role.contains("image")) {
            return "ছবি";
        }
        if (role.contains("check box") || role.contains("checkbox")) {
            return "চেক বক্স";
        }
        if (role.contains("radio")) {
            return "রেডিও বাটন";
        }
        if (role.contains("text box") || role.contains("textbox") || role.contains("edit")) {
            return "টেক্সট বক্স";
        }
        if (role.contains("combo") || role.contains("dropdown")) {
            return "ড্রপডাউন";
        }
        if (role.contains("tab")) {
            return "ট্যাব";
        }
        return "";
    }

    private String describeState(AccessibilityNodeInfo node) {
        StringBuilder state = new StringBuilder();

        if (node.isCheckable()) {
            state.append(node.isChecked() ? "চেক করা" : "চেক করা নেই");
        } else if (node.isSelected()) {
            state.append("নির্বাচিত");
        }

        if (!node.isEnabled()) {
            if (state.length() > 0) {
                state.append(", ");
            }
            state.append("নিষ্ক্রিয়");
        }

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            CharSequence description = node.getStateDescription();
            if (description != null && description.toString().trim().length() > 0) {
                if (state.length() > 0) {
                    state.append(", ");
                }
                state.append(description.toString().trim());
            }
        }

        return state.toString();
    }

    private String firstNonEmpty(CharSequence... values) {
        for (CharSequence value : values) {
            if (value != null && value.toString().trim().length() > 0) {
                return value.toString().trim();
            }
        }
        return null;
    }

    private void speak(String text, boolean interrupt) {
        if (suspended) {
            return;
        }
        speakInternal(text, interrupt);
    }

    private void speakControl(String text) {
        speakInternal(text, true);
    }

    private void speakInternal(String text, boolean interrupt) {
        if (!ttsReady || tts == null || text == null || text.trim().length() == 0) {
            return;
        }

        applySpeechSettings();

        int max = Math.min(TextToSpeech.getMaxSpeechInputLength() - 100, 3500);
        if (text.length() <= max) {
            tts.speak(text, interrupt ? TextToSpeech.QUEUE_FLUSH : TextToSpeech.QUEUE_ADD,
                    null, "masum-screen-reader");
            return;
        }

        int start = 0;
        boolean first = true;
        while (start < text.length()) {
            int end = Math.min(text.length(), start + max);
            if (end < text.length()) {
                int split = Math.max(text.lastIndexOf(' ', end), text.lastIndexOf('\n', end));
                if (split > start + max / 2) {
                    end = split + 1;
                }
            }
            String chunk = text.substring(start, end).trim();
            if (!chunk.isEmpty()) {
                tts.speak(chunk, (interrupt && first) ? TextToSpeech.QUEUE_FLUSH : TextToSpeech.QUEUE_ADD,
                        null, "masum-screen-reader-" + start);
                first = false;
            }
            start = end;
        }
    }

    @Override
    public void onInterrupt() {
        if (tts != null) {
            tts.stop();
        }
    }

    @Override
    public void onDestroy() {
        focusHandler.removeCallbacks(announcePhysicalFocus);
        if (tts != null) {
            tts.stop();
            tts.shutdown();
        }
        super.onDestroy();
    }
}
