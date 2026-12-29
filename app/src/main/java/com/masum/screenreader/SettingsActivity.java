package com.masum.screenreader;

import android.app.Activity;
import android.content.SharedPreferences;
import android.os.Bundle;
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

    private SharedPreferences prefs;
    private SeekBar rateSeek;
    private SeekBar pitchSeek;
    private TextView rateValue;
    private TextView pitchValue;
    private CheckBox verboseDescriptions;
    private CheckBox announceWindowTitles;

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

        Button save = findViewById(R.id.save_settings);
        save.setOnClickListener(v -> saveSettings());

        Button reset = findViewById(R.id.reset_settings);
        reset.setOnClickListener(v -> resetSettings());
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
        saveSettings();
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
