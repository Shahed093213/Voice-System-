package com.farhan.voicesystem;

import android.Manifest;
import android.app.Activity;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Switch;
import android.widget.TextView;
import androidx.core.app.ActivityCompat;
import java.io.File;

public class MainActivity extends Activity {

    Switch toggleVoice;
    Button testRecord;
    TextView statusText;
    private final String enableFile = "/data/adb/modules/voicesystem/enable";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        toggleVoice = findViewById(R.id.toggleVoice);
        testRecord = findViewById(R.id.testRecord);
        statusText = findViewById(R.id.statusText);

        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.RECORD_AUDIO)
            != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this,
                    new String[]{Manifest.permission.RECORD_AUDIO}, 1);
        }

        toggleVoice.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if(isChecked) enableVoiceSystem(); else disableVoiceSystem();
        });

        testRecord.setOnClickListener(v -> {
            // TODO: record 2 sec → process via libvoicesystem.so → play back
        });

        updateStatus();
    }

    private void enableVoiceSystem() {
        try {
            File file = new File(enableFile);
            file.createNewFile();
        } catch (Exception e) { e.printStackTrace(); }
        updateStatus();
    }

    private void disableVoiceSystem() {
        File file = new File(enableFile);
        if(file.exists()) file.delete();
        updateStatus();
    }

    private void updateStatus() {
        File file = new File(enableFile);
        if(file.exists()){
            statusText.setText("Module Enabled");
            statusText.setTextColor(0xFF00FF00); // green
        } else {
            statusText.setText("Module Disabled");
            statusText.setTextColor(0xFFFF5252); // red
        }
    }
}