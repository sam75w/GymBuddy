package com.example.gymbuddy;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class WorkoutDetailsActivity extends AppCompatActivity {

    public static final String EXTRA_TITLE = "extra_title";
    public static final String EXTRA_FOCUS = "extra_focus";
    public static final String EXTRA_MINUTES = "extra_minutes";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_workout_details);

        TextView tvTitle = findViewById(R.id.tvDetailsTitle);
        TextView tvFocus = findViewById(R.id.tvDetailsFocus);
        TextView tvMinutes = findViewById(R.id.tvDetailsMinutes);
        Button btnBack = findViewById(R.id.btnBack);

        String title = getIntent().getStringExtra(EXTRA_TITLE);
        String focus = getIntent().getStringExtra(EXTRA_FOCUS);
        int minutes = getIntent().getIntExtra(EXTRA_MINUTES, 0);

        tvTitle.setText(title != null ? title : "Workout");
        tvFocus.setText(focus != null ? focus : "—");
        tvMinutes.setText(minutes + " min");

        btnBack.setOnClickListener(v -> finish());
    }
}