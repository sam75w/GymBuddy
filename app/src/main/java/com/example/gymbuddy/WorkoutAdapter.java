package com.example.gymbuddy;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.ArrayList;

public class WorkoutAdapter extends ArrayAdapter<Workout> {

    public WorkoutAdapter(Context context, ArrayList<Workout> workouts) {
        super(context, 0, workouts);
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {

        if (convertView == null) {
            convertView = LayoutInflater.from(getContext())
                    .inflate(R.layout.row_workout, parent, false);
        }

        Workout workout = getItem(position);

        TextView tvTitle = convertView.findViewById(R.id.tvWorkoutTitle);
        TextView tvInfo = convertView.findViewById(R.id.tvWorkoutInfo);

        if (workout != null) {
            tvTitle.setText(workout.getTitle());
            tvInfo.setText(workout.getFocus() + " • " + workout.getMinutes() + " min");
        }

        return convertView;
    }
}