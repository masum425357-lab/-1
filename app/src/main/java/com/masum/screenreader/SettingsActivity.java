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

    public static final String KEY_SHORTCUT_NEXT = "shortcut_next";
    public static final String KEY_SHORTCUT_PREVIOUS = "shortcut_previous";
    public static final String KEY_SHORTCUT_SCROLL = "shortcut_scroll";
    public static final String KEY_SHORTCUT_RESUME = "shortcut_resume";
    public static final String KEY_SHORTCUT_SUSPEND = "shortcut_suspend";

    private static final int ACTION_NEXT = 1;
    private static final int ACTION_PREVIOUS = 2;
    private static final int ACTION_SCROLL = 3;
    private static final int ACTION_RESUME = 4;
    private static final int ACTION_SUSPEND = 5;

    private SharedPreferences prefs;
    private SeekBar rateSeek;
    private SeekBar pitchSeek;
    private TextView rateValue;
    private TextView pitchValue;
    private CheckBox verboseDescriptions;
    private CheckBox announceWindowTitles;

    private Button nextButton;
    private Button previousButton;
    private Button scrollButton;
    private Button resumeButton;
    private Button suspendButton;
    private TextView nextStatus;
    private TextView previousStatus;
    private TextView scrollStatus;
    private TextView resumeStatus;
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

        nextButton = findViewById(R.id.shortcut_next_button);
        previousButton = findViewById(R.id.shortcut_previous_button);
        scrollButton = findViewById(R.id.shortcut_scroll_button);
        resumeButton = findViewById(R.id.shortcut_resume_button);
        suspendButton = findViewById(R.id.shortcut_suspend_button);
        nextStatus = findViewById(R.id.shortcut_next_status);
        previousStatus = findViewById(R.id.shortcut_previous_status);
        scrollStatus = findViewById(R.id.shortcut_scroll_status);
        resumeStatus = findViewById(R.id.shortcut_resume_status);
        suspendStatus = findViewById(R.id.shortcut_suspend_status);

        rateSeek.setProgress(prefs.getInt(KEY_SPEECH_RATE, 95) - 50);
        pitchSeek.setProgress(prefs.getInt(KEY_SPEECH_PITCH, 100) - 50);
        verboseDescriptions.setChecked(prefs.getBoolean(KEY_VERBOSE_DESCRIPTIONS, true));
        announceWindowTitles.setChecked(prefs.getBoolean(KEY_ANNOUNCE_WINDOW_TITLES, true));

        updateRateLabel(rateSeek.getProgress() + 50);
        updatePitchLabel(pitchSeek.getProgress() + 50);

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

        nextButton.setOnClickListener(v -> startCapture(ACTION_NEXT));
        previousButton.setOnClickListener(v -> startCapture(ACTION_PREVIOUS));
        scrollButton.setOnClickListener(v -> startCapture(ACTION_SCROLL));
        resumeButton.setOnClickListener(v -> startCapture(ACTION_RESUME));
        suspendButton.setOnClickListener(v -> startCapture(ACTION_SUSPEND));

        Button save = findViewById(R.id.save_settings);
        save.setOnClickListener(v -> saveSettings());

        Button reset = findViewById(R.id.reset_settings);
        reset.setOnClickListener(v -> resetSettings());

        updateShortcutStatuses();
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
                KEY_SHORTCUT_SCROLL,
                KEY_SHORTCUT_RESUME,
                KEY_SHORTCUT_SUSPEND
        };
        SharedPreferences.Editor editor = prefs.edit();
        for (String key : allKeys) {
            if (!key.equals(targetKey) && prefs.getInt(key, -1) == keyCode) {
                editor.remove(key);
            }
        }
        editor.putInt(targetKey, keyCode).apply();
    }

    private void updateShortcutStatuses() {
        nextStatus.setText(statusFor(KEY_SHORTCUT_NEXT));
        previousStatus.setText(statusFor(KEY_SHORTCUT_PREVIOUS));
        scrollStatus.setText(statusFor(KEY_SHORTCUT_SCROLL));
        resumeStatus.setText(statusFor(KEY_SHORTCUT_RESUME));
        suspendStatus.setText(statusFor(KEY_SHORTCUT_SUSPEND));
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
            case ACTION_SCROLL:
                return scrollButton;
            case ACTION_RESUME:
                return resumeButton;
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
            case ACTION_SCROLL:
                return KEY_SHORTCUT_SCROLL;
            case ACTION_RESUME:
                return KEY_SHORTCUT_RESUME;
            case ACTION_SUSPEND:
                return KEY_SHORTCUT_SUSPEND;
            default:
                return null;
        }
    }

    private void resetShortcutButtons() {
        nextButton.setText(R.string.shortcut_set);
        previousButton.setText(R.string.shortcut_set);
        scrollButton.setText(R.string.shortcut_set);
        resumeButton.setText(R.string.shortcut_set);
        suspendButton.setText(R.string.shortcut_set);
    }

    private void updateRateLabel(int value) {
        rateValue.setText(String.format(Locale.US, "%.2fx", value / 100f));
    }

    private void updatePitchLabel(int value) {
        pitchValue.setText(String.format(Locale.US, "%.2fx", value / 100f));
    }

    private void saveSettings() {
        prefs.edit()
                .putInt(KEY_SPEECH_RATE, rateSeek.getProgress() + 50)
                .putInt(KEY_SPEECH_PITCH, pitchSeek.getProgress() + 50)
                .putBoolean(KEY_VERBOSE_DESCRIPTIONS, verboseDescriptions.isChecked())
                .putBoolean(KEY_ANNOUNCE_WINDOW_TITLES, announceWindowTitles.isChecked())
                .apply();
        Toast.makeText(this, R.string.settings_saved, Toast.LENGTH_SHORT).show();
    }

    private void resetSettings() {
        rateSeek.setProgress(45);
        pitchSeek.setProgress(50);
        verboseDescriptions.setChecked(true);
        announceWindowTitles.setChecked(true);
        prefs.edit()
                .remove(KEY_SHORTCUT_NEXT)
                .remove(KEY_SHORTCUT_PREVIOUS)
                .remove(KEY_SHORTCUT_SCROLL)
                .remove(KEY_SHORTCUT_RESUME)
                .remove(KEY_SHORTCUT_SUSPEND)
                .apply();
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
