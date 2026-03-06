package com.example.gymbuddy;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class NotesActivity extends AppCompatActivity {

    private EditText etNotes;
    private Button btnSaveNotes;
    private SharedPreferences preferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_notes);

        etNotes = findViewById(R.id.etNotes);
        btnSaveNotes = findViewById(R.id.btnSaveNotes);

        preferences = getSharedPreferences("GymBuddyPrefs", MODE_PRIVATE);

        // load saved notes
        etNotes.setText(preferences.getString("workout_notes", ""));

        btnSaveNotes.setOnClickListener(v -> {
            String notes = etNotes.getText().toString();
            preferences.edit().putString("workout_notes", notes).apply();
            Toast.makeText(this, "Notes saved", Toast.LENGTH_SHORT).show();
        });
    }
}