package com.example.gymbuddy;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class MainMenuActivity extends AppCompatActivity {

    private Button btnWorkouts, btnExercises, btnProgress, btnNotes, btnTools, btnAbout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main_menu);

        btnWorkouts = findViewById(R.id.btnWorkouts);
        btnExercises = findViewById(R.id.btnExercises);
        btnProgress = findViewById(R.id.btnProgress);
        btnNotes = findViewById(R.id.btnNotes);
        btnTools = findViewById(R.id.btnTools);
        btnAbout = findViewById(R.id.btnAbout);

        btnWorkouts.setOnClickListener(v ->
                startActivity(new Intent(MainMenuActivity.this, WorkoutsActivity.class))
        );

        btnExercises.setOnClickListener(v ->
                startActivity(new Intent(MainMenuActivity.this, ExercisesActivity.class))
        );

        btnProgress.setOnClickListener(v ->
                startActivity(new Intent(MainMenuActivity.this, ProgressActivity.class))
        );

        btnNotes.setOnClickListener(v ->
                startActivity(new Intent(MainMenuActivity.this, NotesActivity.class))
        );

        btnTools.setOnClickListener(v ->
                startActivity(new Intent(MainMenuActivity.this, ToolsActivity.class))
        );

        btnAbout.setOnClickListener(v ->
                startActivity(new Intent(MainMenuActivity.this, AboutActivity.class))
        );
    }
}