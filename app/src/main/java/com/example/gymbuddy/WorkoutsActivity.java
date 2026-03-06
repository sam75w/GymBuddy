package com.example.gymbuddy;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class WorkoutsActivity extends AppCompatActivity {

    private ListView listWorkouts;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_workouts);

        listWorkouts = findViewById(R.id.listWorkouts);

        ArrayList<Workout> workouts = new ArrayList<>();
        workouts.add(new Workout("Push Day", "Chest + Triceps", 45));
        workouts.add(new Workout("Pull Day", "Back + Biceps", 50));
        workouts.add(new Workout("Leg Day", "Quads + Hamstrings", 55));
        workouts.add(new Workout("Shoulders", "Delts + Traps", 40));
        workouts.add(new Workout("Full Body", "Strength Training", 60));

        WorkoutAdapter adapter = new WorkoutAdapter(this, workouts);
        listWorkouts.setAdapter(adapter);

        listWorkouts.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Workout selected = workouts.get(position);

                Intent intent = new Intent(WorkoutsActivity.this, WorkoutDetailsActivity.class);
                intent.putExtra(WorkoutDetailsActivity.EXTRA_TITLE, selected.getTitle());
                intent.putExtra(WorkoutDetailsActivity.EXTRA_FOCUS, selected.getFocus());
                intent.putExtra(WorkoutDetailsActivity.EXTRA_MINUTES, selected.getMinutes());

                WorkoutsActivity.this.startActivity(intent);
            }
        });
    }
}