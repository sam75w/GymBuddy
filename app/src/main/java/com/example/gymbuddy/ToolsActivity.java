package com.example.gymbuddy;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ToolsActivity extends AppCompatActivity {

    private EditText etWeight, etReps;
    private TextView tvResult;
    private Button btnCalc;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tools);

        etWeight = findViewById(R.id.etWeight);
        etReps = findViewById(R.id.etReps);
        tvResult = findViewById(R.id.tvResult);
        btnCalc = findViewById(R.id.btnCalc);

        btnCalc.setOnClickListener(v -> {
            String w = etWeight.getText().toString().trim();
            String r = etReps.getText().toString().trim();

            if (w.isEmpty() || r.isEmpty()) {
                Toast.makeText(this, "Enter weight and reps", Toast.LENGTH_SHORT).show();
                return;
            }

            try {
                double weight = Double.parseDouble(w);
                int reps = Integer.parseInt(r);

                if (weight <= 0 || reps <= 0) {
                    Toast.makeText(this, "Values must be greater than 0", Toast.LENGTH_SHORT).show();
                    return;
                }

                double oneRm = weight * (1.0 + reps / 30.0);
                tvResult.setText("Estimated 1RM: " + String.format("%.1f", oneRm) + " kg");
            } catch (Exception e) {
                Toast.makeText(this, "Invalid input", Toast.LENGTH_SHORT).show();
            }
        });
    }
}