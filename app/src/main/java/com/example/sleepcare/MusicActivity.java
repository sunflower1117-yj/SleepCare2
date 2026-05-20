package com.example.sleepcare;

import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MusicActivity extends AppCompatActivity {

    Button rainButton, waveButton, calmButton, stopButton, backHomeButton;
    MediaPlayer mediaPlayer;

    boolean isPaused = false;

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
                pauseOrResumeMusic();
            }
        });

        backHomeButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                releaseMusic();
                finish();
            }
        });
    }

    void playMusic(int musicId) {
        releaseMusic();

        mediaPlayer = MediaPlayer.create(this, musicId);

        if (mediaPlayer != null) {
            mediaPlayer.setLooping(true);
            mediaPlayer.start();

            isPaused = false;
            stopButton.setText("일시정지");
        }
    }

    void pauseOrResumeMusic() {
        if (mediaPlayer == null) {
            Toast.makeText(this, "먼저 음악을 선택해주세요.", Toast.LENGTH_SHORT).show();
            return;
        }

        if (mediaPlayer.isPlaying()) {
            mediaPlayer.pause();
            isPaused = true;
            stopButton.setText("다시 재생");
        } else if (isPaused) {
            mediaPlayer.start();
            isPaused = false;
            stopButton.setText("일시정지");
        }
    }

    void releaseMusic() {
        if (mediaPlayer != null) {
            mediaPlayer.release();
            mediaPlayer = null;
        }

        isPaused = false;
        stopButton.setText("일시정지");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        releaseMusic();
    }
}