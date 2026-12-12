package com.phoenix.dualaudio;

import android.app.Activity;
import android.os.Bundle;
import android.media.AudioTrack;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioAttributes;
import android.media.AudioDeviceInfo;
import android.media.AudioTrack;
import android.widget.*;
import android.view.View;
import java.util.*;

public class MainActivity extends Activity {

    TextView status;
    AudioTrack track1, track2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(1);
        layout.setPadding(30, 40, 30, 30);

        TextView title = new TextView(this);
        title.setText("PHOENIX DUAL AUDIO");
        title.setTextSize(24);
        layout.addView(title);

        status = new TextView(this);
        status.setText("Checking Bluetooth audio devices...");
        layout.addView(status);

        Button check = new Button(this);
        check.setText("CHECK DEVICES");
        layout.addView(check);

        check.setOnClickListener(v -> checkDevices());

        setContentView(layout);
    }

    void checkDevices() {
        AudioManager manager =
            (AudioManager) getSystemService(AUDIO_SERVICE);

        AudioDeviceInfo[] devices =
            manager.getDevices(AudioManager.GET_DEVICES_OUTPUTS);

        StringBuilder result = new StringBuilder();

        for (AudioDeviceInfo device : devices) {
            result.append(device.getProductName())
                  .append("\n");
        }

        status.setText(result.length() == 0 ?
            "No audio output found" : result.toString());
    }
                                 }
