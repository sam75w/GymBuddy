package com.example.gymbuddy;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ExerciseDetailsActivity extends AppCompatActivity {

    public static final String EXTRA_NAME = "extra_name";
    public static final String EXTRA_MUSCLE = "extra_muscle";
    public static final String EXTRA_SETS_REPS = "extra_sets_reps";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_exercise_details);

        TextView tvName = findViewById(R.id.tvExerciseName);
        TextView tvMuscle = findViewById(R.id.tvExerciseMuscle);
        TextView tvSetsReps = findViewById(R.id.tvExerciseSetsReps);

        String name = getIntent().getStringExtra(EXTRA_NAME);
        String muscle = getIntent().getStringExtra(EXTRA_MUSCLE);
        String setsReps = getIntent().getStringExtra(EXTRA_SETS_REPS);

        if (name != null) tvName.setText(name);
        if (muscle != null) tvMuscle.setText(muscle);
        if (setsReps != null) tvSetsReps.setText(setsReps);
    }
}