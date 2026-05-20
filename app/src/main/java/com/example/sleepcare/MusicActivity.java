package com.example.sleepcare;

import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class MusicActivity extends AppCompatActivity {

    Button rainButton, waveButton, calmButton, stopButton, backHomeButton;
    MediaPlayer mediaPlayer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_music);

        rainButton = findViewById(R.id.rainButton);
        waveButton = findViewById(R.id.waveButton);
        calmButton = findViewById(R.id.calmButton);
        stopButton = findViewById(R.id.stopButton);
        backHomeButton = findViewById(R.id.backHomeButton);

        rainButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                playMusic(R.raw.rain_sound);
            }
        });

        waveButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                playMusic(R.raw.wave_sound);
            }
        });

        calmButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                playMusic(R.raw.calm_sleep);
            }
        });

        stopButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                stopMusic();
            }
        });

        backHomeButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                stopMusic();
                finish();
            }
        });
    }

    void playMusic(int musicId) {
        stopMusic();

        mediaPlayer = MediaPlayer.create(this, musicId);

        if (mediaPlayer != null) {
            mediaPlayer.setLooping(true);
            mediaPlayer.start();
        }
    }

    void stopMusic() {
        if (mediaPlayer != null) {
            if (mediaPlayer.isPlaying()) {
                mediaPlayer.stop();
            }

            mediaPlayer.release();
            mediaPlayer = null;
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        stopMusic();
    }
}