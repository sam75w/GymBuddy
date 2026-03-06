package com.example.gymbuddy;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import java.util.ArrayList;

public class ExerciseAdapter extends ArrayAdapter<Exercise> {

    public ExerciseAdapter(Context context, ArrayList<Exercise> items) {
        super(context, 0, items);
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        View row = convertView;
        if (row == null) {
            row = LayoutInflater.from(getContext()).inflate(R.layout.row_exercise, parent, false);
        }

        Exercise ex = getItem(position);

        TextView tvName = row.findViewById(R.id.tvExerciseName);
        TextView tvMeta = row.findViewById(R.id.tvExerciseMeta);

        if (ex != null) {
            tvName.setText(ex.getName());
            tvMeta.setText(ex.getMuscle() + " • " + ex.getScheme());
        }

        return row;
    }
}