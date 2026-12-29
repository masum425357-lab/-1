package com.masum.screenreader;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.provider.Settings;
import android.widget.Button;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button openSettings = findViewById(R.id.open_accessibility_settings);
        openSettings.setOnClickListener(v -> startActivity(new Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS)));

        Button readerSettings = findViewById(R.id.open_reader_settings);
        readerSettings.setOnClickListener(v -> startActivity(new Intent(this, SettingsActivity.class)));
    }
}
