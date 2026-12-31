package com.masum.screenreader;

import android.app.Activity;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.KeyEvent;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;

import java.util.Locale;

public class SettingsActivity extends Activity {
    public static final String PREFS_NAME = "screen_reader_settings";
    public static final String KEY_SPEECH_RATE = "speech_rate";
    public static final String KEY_SPEECH_PITCH = "speech_pitch";
    public static final String KEY_VERBOSE_DESCRIPTIONS = "verbose_descriptions";
    public static final String KEY_ANNOUNCE_WINDOW_TITLES = "announce_window_titles";
    public static final String KEY_READING_MODE = "reading_mode";
    public static final String KEY_NAVIGATION_SOUND = "navigation_sound";
    public static final String KEY_READ_PASSWORD_CHARS = "read_password_chars";

    public static final String KEY_SHORTCUT_NEXT = "shortcut_next";
    public static final String KEY_SHORTCUT_PREVIOUS = "shortcut_previous";
    public static final String KEY_SHORTCUT_CLICK = "shortcut_click";
    public static final String KEY_SHORTCUT_SCROLL = "shortcut_scroll";
    public static final String KEY_SHORTCUT_SUSPEND = "shortcut_suspend";
    public static final String KEY_SHORTCUT_RESUME = "shortcut_resume";

    public static final int READING_MODE_ALL = 0;
    public static final int READING_MODE_BUTTONS = 1;
    public static final int READING_MODE_LINKS = 2;

    private static final int ACTION_NEXT = 1;
    private static final int ACTION_PREVIOUS = 2;
    private static final int ACTION_SCROLL = 3;
    private static final int ACTION_SUSPEND = 4;
    private static final int ACTION_CLICK = 5;

    private SharedPreferences prefs;
    private SeekBar rateSeek;
    private SeekBar pitchSeek;
    private TextView rateValue;
    private TextView pitchValue;
    private CheckBox verboseDescriptions;
    private CheckBox announceWindowTitles;
    private CheckBox navigationSound;
    private CheckBox readPasswordChars;
    private Button readingModeButton;
    private TextView readingModeStatus;

    private Button nextButton;
    private Button previousButton;
    private Button clickButton;
    private Button scrollButton;
    private Button suspendButton;
    private TextView nextStatus;
    private TextView previousStatus;
    private TextView clickStatus;
    private TextView scrollStatus;
    private TextView suspendStatus;
    private int captureAction = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);

        prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);

        rateSeek = findViewById(R.id.speech_rate_seek);
        pitchSeek = findViewById(R.id.speech_pitch_seek);
        rateValue = findViewById(R.id.speech_rate_value);
        pitchValue = findViewById(R.id.speech_pitch_value);
        verboseDescriptions = findViewById(R.id.verbose_descriptions);
        announceWindowTitles = findViewById(R.id.announce_window_titles);
        navigationSound = findViewById(R.id.navigation_sound);
        readPasswordChars = findViewById(R.id.read_password_chars);
        readingModeButton = findViewById(R.id.reading_mode_button);
        readingModeStatus = findViewById(R.id.reading_mode_status);

        nextButton = findViewById(R.id.shortcut_next_button);
        previousButton = findViewById(R.id.shortcut_previous_button);
        clickButton = findViewById(R.id.shortcut_click_button);
        scrollButton = findViewById(R.id.shortcut_scroll_button);
        suspendButton = findViewById(R.id.shortcut_suspend_button);
        nextStatus = findViewById(R.id.shortcut_next_status);
        previousStatus = findViewById(R.id.shortcut_previous_status);
        clickStatus = findViewById(R.id.shortcut_click_status);
        scrollStatus = findViewById(R.id.shortcut_scroll_status);
        suspendStatus = findViewById(R.id.shortcut_suspend_status);

        rateSeek.setProgress(prefs.getInt(KEY_SPEECH_RATE, 100) - 50);
        pitchSeek.setProgress(prefs.getInt(KEY_SPEECH_PITCH, 100) - 50);
        verboseDescriptions.setChecked(prefs.getBoolean(KEY_VERBOSE_DESCRIPTIONS, true));
        announceWindowTitles.setChecked(prefs.getBoolean(KEY_ANNOUNCE_WINDOW_TITLES, true));
        navigationSound.setChecked(prefs.getBoolean(KEY_NAVIGATION_SOUND, true));
        readPasswordChars.setChecked(prefs.getBoolean(KEY_READ_PASSWORD_CHARS, false));

        updateRateLabel(rateSeek.getProgress() + 50);
        updatePitchLabel(pitchSeek.getProgress() + 50);
        updateReadingModeLabel();
        setShortcutButtonDescriptions();

        rateSeek.setOnSeekBarChangeListener(new SimpleSeekListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                updateRateLabel(progress + 50);
            }
        });

        pitchSeek.setOnSeekBarChangeListener(new SimpleSeekListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                updatePitchLabel(progress + 50);
            }
        });

        readingModeButton.setOnClickListener(v -> cycleReadingMode());
        nextButton.setOnClickListener(v -> startCapture(ACTION_NEXT));
        previousButton.setOnClickListener(v -> startCapture(ACTION_PREVIOUS));
        clickButton.setOnClickListener(v -> startCapture(ACTION_CLICK));
        scrollButton.setOnClickListener(v -> startCapture(ACTION_SCROLL));
        suspendButton.setOnClickListener(v -> startCapture(ACTION_SUSPEND));

        Button save = findViewById(R.id.save_settings);
        save.setOnClickListener(v -> saveSettings());

        Button reset = findViewById(R.id.reset_settings);
        reset.setOnClickListener(v -> resetSettings());

        updateShortcutStatuses();
    }

    private void cycleReadingMode() {
        int mode = (prefs.getInt(KEY_READING_MODE, READING_MODE_ALL) + 1) % 3;
        prefs.edit().putInt(KEY_READING_MODE, mode).apply();
        updateReadingModeLabel();
        Toast.makeText(this, readingModeLabel(mode), Toast.LENGTH_SHORT).show();
    }

    private void updateReadingModeLabel() {
        int mode = prefs.getInt(KEY_READING_MODE, READING_MODE_ALL);
        readingModeStatus.setText(readingModeLabel(mode));
        readingModeStatus.setContentDescription(
                "Current reading mode: " + readingModeLabel(mode));
    }

    private String readingModeLabel(int mode) {
        switch (mode) {
            case READING_MODE_BUTTONS:
                return "Buttons only";
            case READING_MODE_LINKS:
                return "Links only";
            default:
                return "All items";
        }
    }

    private void startCapture(int action) {
        if (captureAction == action) {
            captureAction = -1;
            resetShortcutButtons();
            return;
        }
        captureAction = action;
        resetShortcutButtons();
        Button active = buttonForAction(action);
        if (active != null) {
            active.setText(R.string.shortcut_press_now);
            active.setContentDescription(
                    "Press a physical button now for " + actionDescription(action));
        }
        Toast.makeText(this, R.string.shortcut_press_hint, Toast.LENGTH_LONG).show();
    }

    @Override
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        if (captureAction != -1 && event.getRepeatCount() == 0) {
            assignShortcut(captureAction, keyCode);
            captureAction = -1;
            resetShortcutButtons();
            updateShortcutStatuses();
            Toast.makeText(this, R.string.shortcut_saved, Toast.LENGTH_SHORT).show();
            return true;
        }
        return super.onKeyDown(keyCode, event);
    }

    private void assignShortcut(int action, int keyCode) {
        String targetKey = prefKeyForAction(action);
        if (targetKey == null) {
            return;
        }

        String[] allKeys = {
                KEY_SHORTCUT_NEXT,
                KEY_SHORTCUT_PREVIOUS,
                KEY_SHORTCUT_CLICK,
                KEY_SHORTCUT_SCROLL,
                KEY_SHORTCUT_SUSPEND
        };
        SharedPreferences.Editor editor = prefs.edit();
        for (String key : allKeys) {
            if (!key.equals(targetKey) && prefs.getInt(key, -1) == keyCode) {
                editor.remove(key);
            }
        }
        editor.remove(KEY_SHORTCUT_RESUME);
        editor.putInt(targetKey, keyCode).apply();
    }

    private void updateShortcutStatuses() {
        String next = statusFor(KEY_SHORTCUT_NEXT);
        String previous = statusFor(KEY_SHORTCUT_PREVIOUS);
        String click = statusFor(KEY_SHORTCUT_CLICK);
        String scroll = statusFor(KEY_SHORTCUT_SCROLL);
        String suspend = statusFor(KEY_SHORTCUT_SUSPEND);

        nextStatus.setText(next);
        previousStatus.setText(previous);
        clickStatus.setText(click);
        scrollStatus.setText(scroll);
        suspendStatus.setText(suspend);

        nextStatus.setContentDescription("Next item shortcut: " + next);
        previousStatus.setContentDescription("Previous item shortcut: " + previous);
        clickStatus.setContentDescription("Click shortcut: " + click);
        scrollStatus.setContentDescription("Scroll shortcut: " + scroll);
        suspendStatus.setContentDescription("Suspend or resume shortcut: " + suspend);
    }

    private String statusFor(String prefKey) {
        int keyCode = prefs.getInt(prefKey, -1);
        if (keyCode == -1) {
            return getString(R.string.shortcut_not_set);
        }
        return keyDisplayName(keyCode);
    }

    private String keyDisplayName(int keyCode) {
        String name = KeyEvent.keyCodeToString(keyCode);
        if (name.startsWith("KEYCODE_")) {
            name = name.substring(8);
        }
        return name.replace('_', ' ');
    }

    private Button buttonForAction(int action) {
        switch (action) {
            case ACTION_NEXT:
                return nextButton;
            case ACTION_PREVIOUS:
                return previousButton;
            case ACTION_CLICK:
                return clickButton;
            case ACTION_SCROLL:
                return scrollButton;
            case ACTION_SUSPEND:
                return suspendButton;
            default:
                return null;
        }
    }

    private String prefKeyForAction(int action) {
        switch (action) {
            case ACTION_NEXT:
                return KEY_SHORTCUT_NEXT;
            case ACTION_PREVIOUS:
                return KEY_SHORTCUT_PREVIOUS;
            case ACTION_CLICK:
                return KEY_SHORTCUT_CLICK;
            case ACTION_SCROLL:
                return KEY_SHORTCUT_SCROLL;
            case ACTION_SUSPEND:
                return KEY_SHORTCUT_SUSPEND;
            default:
                return null;
        }
    }

    private String actionDescription(int action) {
        switch (action) {
            case ACTION_NEXT:
                return "next item";
            case ACTION_PREVIOUS:
                return "previous item";
            case ACTION_CLICK:
                return "click";
            case ACTION_SCROLL:
                return "scroll";
            case ACTION_SUSPEND:
                return "suspend or resume";
            default:
                return "this shortcut";
        }
    }

    private void setShortcutButtonDescriptions() {
        nextButton.setContentDescription("Set shortcut for next item");
        previousButton.setContentDescription("Set shortcut for previous item");
        clickButton.setContentDescription("Set shortcut for click");
        scrollButton.setContentDescription("Set shortcut for scroll");
        suspendButton.setContentDescription("Set shortcut for suspend or resume");
    }

    private void resetShortcutButtons() {
        nextButton.setText(R.string.shortcut_set);
        previousButton.setText(R.string.shortcut_set);
        clickButton.setText(R.string.shortcut_set);
        scrollButton.setText(R.string.shortcut_set);
        suspendButton.setText(R.string.shortcut_set);
        setShortcutButtonDescriptions();
    }

    private void updateRateLabel(int value) {
        rateValue.setText(String.format(Locale.US, "%.2fx", value / 100f));
        rateSeek.setContentDescription("Speech rate, " + value + " percent");
    }

    private void updatePitchLabel(int value) {
        pitchValue.setText(String.format(Locale.US, "%.2fx", value / 100f));
        pitchSeek.setContentDescription("Speech pitch, " + value + " percent");
    }

    private void saveSettings() {
        prefs.edit()
                .putInt(KEY_SPEECH_RATE, rateSeek.getProgress() + 50)
                .putInt(KEY_SPEECH_PITCH, pitchSeek.getProgress() + 50)
                .putBoolean(KEY_VERBOSE_DESCRIPTIONS, verboseDescriptions.isChecked())
                .putBoolean(KEY_ANNOUNCE_WINDOW_TITLES, announceWindowTitles.isChecked())
                .putBoolean(KEY_NAVIGATION_SOUND, navigationSound.isChecked())
                .putBoolean(KEY_READ_PASSWORD_CHARS, readPasswordChars.isChecked())
                .apply();
        Toast.makeText(this, R.string.settings_saved, Toast.LENGTH_SHORT).show();
    }

    private void resetSettings() {
        rateSeek.setProgress(50);
        pitchSeek.setProgress(50);
        verboseDescriptions.setChecked(true);
        announceWindowTitles.setChecked(true);
        navigationSound.setChecked(true);
        readPasswordChars.setChecked(false);
        prefs.edit()
                .remove(KEY_SHORTCUT_NEXT)
                .remove(KEY_SHORTCUT_PREVIOUS)
                .remove(KEY_SHORTCUT_CLICK)
                .remove(KEY_SHORTCUT_SCROLL)
                .remove(KEY_SHORTCUT_SUSPEND)
                .remove(KEY_SHORTCUT_RESUME)
                .putInt(KEY_READING_MODE, READING_MODE_ALL)
                .apply();
        updateReadingModeLabel();
        saveSettings();
        updateShortcutStatuses();
    }

    private abstract static class SimpleSeekListener implements SeekBar.OnSeekBarChangeListener {
        @Override
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override
        public void onStopTrackingTouch(SeekBar seekBar) {
        }
    }
}
