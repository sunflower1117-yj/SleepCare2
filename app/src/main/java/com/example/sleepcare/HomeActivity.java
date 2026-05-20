package com.example.sleepcare;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.content.Intent;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;

public class HomeActivity extends AppCompatActivity {

    TextView resultText;
    Button reSurveyButton, musicButton, hospitalButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        resultText = findViewById(R.id.resultText);
        reSurveyButton = findViewById(R.id.reSurveyButton);
        musicButton = findViewById(R.id.musicButton);
        hospitalButton = findViewById(R.id.hospitalButton);

        int score = getIntent().getIntExtra("score", 0);
        resultText.setText(makeResultText(score));

        musicButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(HomeActivity.this, MusicActivity.class);
                startActivity(intent);
            }
        });

        hospitalButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(HomeActivity.this, HospitalMapActivity.class);
                startActivity(intent);
            }
        });

        reSurveyButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(HomeActivity.this, SleepSurveyActivity.class);
                startActivity(intent);
                finish();
            }
        });
    }

    String makeResultText(int score) {
        if (score <= 2) {
            return "수면 습관이 매우 좋은 편입니다.\n\n"
                    + "현재처럼 규칙적인 취침 시간과 충분한 수면 시간을 유지해보세요.";
        } else if (score <= 4) {
            return "수면 습관이 비교적 좋은 편입니다.\n\n"
                    + "다만 자기 전 스마트폰 사용이나 취침 시간이 조금씩 흐트러지지 않도록 관리하는 것이 좋습니다.";
        } else if (score <= 6) {
            return "수면 습관 관리가 필요한 편입니다.\n\n"
                    + "수면 시간이 부족하거나 수면 리듬이 불규칙할 수 있으니, 취침 시간을 일정하게 맞춰보는 것이 좋습니다.";
        } else if (score <= 8) {
            return "수면 습관 개선이 필요한 편입니다.\n\n"
                    + "자기 전 스마트폰 사용을 줄이고, 잠들기 전 조명을 낮추거나 수면 유도 음악을 활용해보세요.";
        } else {
            return "수면 습관을 적극적으로 개선할 필요가 있습니다.\n\n"
                    + "피로감이 지속되거나 잠들기 어려운 상태가 반복된다면 생활 습관을 점검하고, 필요할 경우 주변 병원을 찾아 상담을 받아보는 것도 좋습니다.";
        }
    }
}