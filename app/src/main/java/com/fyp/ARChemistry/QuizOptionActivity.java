package com.fyp.ARChemistry;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import com.fyp.ARChemistry.other.Constants;

public class QuizOptionActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quiz_option);

        CardView cv1 = findViewById(R.id.cv1);
        CardView cv2 = findViewById(R.id.cv2);
        CardView cv3 = findViewById(R.id.cv3);
        CardView cv4 = findViewById(R.id.cv4);

        findViewById(R.id.imageViewQuizOption).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });

        cv1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(QuizOptionActivity.this, QuizActivity.class);
                intent.putExtra(Constants.SUBJECT,getString(R.string.class7));
                startActivity(intent);
            }
        });

        cv2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(QuizOptionActivity.this, QuizActivity.class);
                intent.putExtra(Constants.SUBJECT,getString(R.string.class8));
                startActivity(intent);
            }
        });

        cv3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(QuizOptionActivity.this, QuizActivity.class);
                intent.putExtra(Constants.SUBJECT,getString(R.string.class9));
                startActivity(intent);
            }
        });

        cv4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(QuizOptionActivity.this, QuizActivity.class);
                intent.putExtra(Constants.SUBJECT,getString(R.string.class10));
                startActivity(intent);
            }
        });

    }
}