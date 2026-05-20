package com.example.sleepcare;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class SleepSurveyActivity extends AppCompatActivity {

    TextView questionNumberText, questionText;
    Button answerButton1, answerButton2, answerButton3, backButton;

    int questionIndex = 0;

    String[] questions = {
            "평소 몇 시쯤 잠드나요?",
            "하루 평균 수면 시간은 어느 정도인가요?",
            "자기 전 스마트폰을 얼마나 사용하나요?",
            "아침에 일어났을 때 피곤함을 느끼나요?",
            "잠들기까지 시간이 오래 걸리나요?"
    };

    String[][] answers = {
            {"24시 이전", "24시 ~ 2시", "2시 이후"},
            {"8시간 이상", "6시간 ~ 8시간", "6시간 미만"},
            {"거의 사용하지 않는다", "30분 이내 사용한다", "1시간 이상 사용한다"},
            {"거의 느끼지 않는다", "가끔 느낀다", "자주 느낀다"},
            {"15분 이내", "15분 ~ 30분", "30분 이상"}
    };

    int[][] scores = {
            {0, 1, 2},
            {0, 1, 2},
            {0, 1, 2},
            {0, 1, 2},
            {0, 1, 2}
    };

    int[] selectedScores = {-1, -1, -1, -1, -1};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sleep_survey);

        questionNumberText = findViewById(R.id.questionNumberText);
        questionText = findViewById(R.id.questionText);
        answerButton1 = findViewById(R.id.answerButton1);
        answerButton2 = findViewById(R.id.answerButton2);
        answerButton3 = findViewById(R.id.answerButton3);
        backButton = findViewById(R.id.backButton);

        showQuestion();

        answerButton1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                selectAnswer(0);
            }
        });

        answerButton2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                selectAnswer(1);
            }
        });

        answerButton3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                selectAnswer(2);
            }
        });

        backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                goBackQuestion();
            }
        });
    }

    void showQuestion() {
        questionNumberText.setText("Q" + (questionIndex + 1) + " / " + questions.length);
        questionText.setText(questions[questionIndex]);

        answerButton1.setText(answers[questionIndex][0]);
        answerButton2.setText(answers[questionIndex][1]);
        answerButton3.setText(answers[questionIndex][2]);

        if (questionIndex == 0) {
            backButton.setVisibility(View.INVISIBLE);
        } else {
            backButton.setVisibility(View.VISIBLE);
        }
    }

    void selectAnswer(int answerIndex) {
        selectedScores[questionIndex] = scores[questionIndex][answerIndex];
        questionIndex++;

        if (questionIndex < questions.length) {
            showQuestion();
        } else {
            int totalScore = calculateTotalScore();

            Intent intent = new Intent(SleepSurveyActivity.this, HomeActivity.class);
            intent.putExtra("score", totalScore);
            startActivity(intent);
            finish();
        }
    }

    void goBackQuestion() {
        if (questionIndex > 0) {
            questionIndex--;
            showQuestion();
        }
    }

    int calculateTotalScore() {
        int total = 0;

        for (int i = 0; i < selectedScores.length; i++) {
            if (selectedScores[i] != -1) {
                total += selectedScores[i];
            }
        }

        return total;
    }
}