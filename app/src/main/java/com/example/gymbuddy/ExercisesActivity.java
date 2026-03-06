package com.example.gymbuddy;

import android.os.Bundle;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class ExercisesActivity extends AppCompatActivity {

    private ListView listExercises;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_exercises);

        listExercises = findViewById(R.id.listExercises);

        ArrayList<Exercise> exercises = new ArrayList<>();
        exercises.add(new Exercise("Bench Press", "Chest", "3–4 sets • 6–10 reps"));
        exercises.add(new Exercise("Incline DB Press", "Chest", "3 sets • 8–12 reps"));
        exercises.add(new Exercise("Lat Pulldown", "Back", "4 sets • 8–12 reps"));
        exercises.add(new Exercise("Barbell Row", "Back", "4 sets • 6–10 reps"));
        exercises.add(new Exercise("Overhead Press", "Shoulders", "3–4 sets • 6–10 reps"));
        exercises.add(new Exercise("Lateral Raises", "Shoulders", "3 sets • 12–15 reps"));
        exercises.add(new Exercise("Squats", "Legs", "4 sets • 5–8 reps"));
        exercises.add(new Exercise("RDL", "Hamstrings", "3–4 sets • 6–10 reps"));
        exercises.add(new Exercise("Cable Triceps Pushdown", "Triceps", "3 sets • 10–15 reps"));
        exercises.add(new Exercise("DB Curls", "Biceps", "3 sets • 10–15 reps"));

        ExerciseAdapter adapter = new ExerciseAdapter(this, exercises);
        listExercises.setAdapter(adapter);

        listExercises.setOnItemClickListener((parent, view, position, id) -> {

            Exercise selected = exercises.get(position);

            android.content.Intent intent =
                    new android.content.Intent(ExercisesActivity.this, ExerciseDetailsActivity.class);

            intent.putExtra(ExerciseDetailsActivity.EXTRA_NAME, selected.getName());
            intent.putExtra(ExerciseDetailsActivity.EXTRA_MUSCLE, selected.getMuscle());
            intent.putExtra(ExerciseDetailsActivity.EXTRA_SETS_REPS, selected.getScheme());

            startActivity(intent);
        });
    }
}