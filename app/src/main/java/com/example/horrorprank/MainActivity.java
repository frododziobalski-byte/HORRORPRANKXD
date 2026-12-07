
package com.example.horrorprank;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Vibrator;
import android.os.VibrationEffect;
import android.content.Context;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Button;
import android.widget.ProgressBar;
import android.media.ToneGenerator;
import android.media.AudioManager;

public class MainActivity extends Activity {

    LinearLayout layout;
    TextView title;
    TextView message;
    ProgressBar progress;
    Handler handler = new Handler(Looper.getMainLooper());
    int step = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(Gravity.CENTER);
        layout.setPadding(25, 30, 25, 30);
        layout.setBackgroundColor(Color.BLACK);

        title = new TextView(this);
        title.setText("⚠ SYSTEM WARNING ⚠");
        title.setTextColor(Color.RED);
        title.setTextSize(30);
        title.setGravity(Gravity.CENTER);

        message = new TextView(this);
        message.setTextColor(Color.WHITE);
        message.setTextSize(20);
        message.setGravity(Gravity.CENTER);
        message.setPadding(0, 35, 0, 35);

        progress = new ProgressBar(this, null,
                android.R.attr.progressBarStyleHorizontal);
        progress.setMax(100);
        progress.setProgress(0);

        Button reveal = new Button(this);
        reveal.setText("POKAŻ PRAWDĘ");
        reveal.setTextSize(18);

        layout.addView(title);
        layout.addView(message);
        layout.addView(progress);
        layout.addView(reveal);

        setContentView(layout);

        message.setText("FAKE VIRUS DETECTED!\n\nRozpoczynam skanowanie...");
        scan();

        reveal.setOnClickListener(v -> showTruth());
    }

    private void scan() {
        if (step >= 10) {
            message.setText("WYKRYTO 999 ZAGROŻEŃ!\n\nTwój telefon jest... 😈");
            return;
        }

        step++;
        progress.setProgress(step * 10);
        message.setText("Skanowanie systemu...\n\n" + (step * 10) + "%");

        handler.postDelayed(this::scan, 700);
    }

    private void showTruth() {
        handler.removeCallbacksAndMessages(null);

        title.setText("😂 ŻART!");
        title.setTextColor(Color.GREEN);
        message.setText(
            "TO TYLKO PRANK!\n\n" +
            "Twój telefon jest bezpieczny.\n" +
            "Nic nie zostało usunięte ani zeskanowane ❤️"
        );
        progress.setProgress(100);

        try {
            ToneGenerator tone = new ToneGenerator(
                AudioManager.STREAM_NOTIFICATION, 70);
            tone.startTone(ToneGenerator.TONE_PROP_BEEP, 250);
            handler.postDelayed(tone::release, 500);
        } catch (Exception ignored) {}

        try {
            Vibrator vibrator = (Vibrator)
                getSystemService(Context.VIBRATOR_SERVICE);
            if (vibrator != null && vibrator.hasVibrator()) {
                if (android.os.Build.VERSION.SDK_INT >= 26) {
                    vibrator.vibrate(VibrationEffect.createOneShot(
                        200, VibrationEffect.DEFAULT_AMPLITUDE));
                } else {
                    vibrator.vibrate(200);
                }
            }
        } catch (Exception ignored) {}
    }

    @Override
    public void onBackPressed() {
        handler.removeCallbacksAndMessages(null);
        super.onBackPressed();
    }
}
