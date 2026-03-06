package com.example.gymbuddy;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ProgressActivity extends AppCompatActivity {

    private static final String PREFS = "gymbuddy_prefs";
    private static final String KEY_BENCH_PR = "bench_pr";

    private TextView tvSavedPr;
    private EditText etPr;
    private Button btnSavePr;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_progress);

        tvSavedPr = findViewById(R.id.tvSavedPr);
        etPr = findViewById(R.id.etPr);
        btnSavePr = findViewById(R.id.btnSavePr);

        SharedPreferences prefs = getSharedPreferences(PREFS, MODE_PRIVATE);

        // show saved value on open
        float saved = prefs.getFloat(KEY_BENCH_PR, -1f);
        if (saved == -1f) {
            tvSavedPr.setText("Current Bench PR: Not set");
        } else {
            tvSavedPr.setText("Current Bench PR: " + saved + " kg");
        }

        btnSavePr.setOnClickListener(v -> {
            String input = etPr.getText().toString().trim();

            if (input.isEmpty()) {
                Toast.makeText(this, "Enter a PR value first", Toast.LENGTH_SHORT).show();
                return;
            }

            try {
                float pr = Float.parseFloat(input);

                prefs.edit().putFloat(KEY_BENCH_PR, pr).apply();

                tvSavedPr.setText("Current Bench PR: " + pr + " kg");
                etPr.setText("");

                Toast.makeText(this, "Saved!", Toast.LENGTH_SHORT).show();
            } catch (NumberFormatException e) {
                Toast.makeText(this, "Invalid number", Toast.LENGTH_SHORT).show();
            }
        });
    }
}