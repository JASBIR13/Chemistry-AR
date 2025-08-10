package com.fyp.ARChemistry;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

public class StudyMaterialActivity extends AppCompatActivity{
    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_study_material);

        CardView cvClass7 = findViewById(R.id.cvClass7);
        CardView cvClass8 = findViewById(R.id.cvClass8);
        CardView cvClass9 = findViewById(R.id.cvClass9);
        CardView cvClass10 = findViewById(R.id.cvClass10);

        cvClass7.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(StudyMaterialActivity.this, Class7Study.class);
                startActivity(intent);
            }
        });

        cvClass8.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(StudyMaterialActivity.this, Class8Study.class);
                startActivity(intent);
            }
        });

        cvClass9.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(StudyMaterialActivity.this, Class9Study.class);
                startActivity(intent);
            }
        });

        cvClass10.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(StudyMaterialActivity.this, Class10Study.class);
                startActivity(intent);
            }
        });

    }
}
