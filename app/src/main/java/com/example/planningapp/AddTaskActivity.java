package com.example.planningapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class AddTaskActivity extends AppCompatActivity {

    EditText etTitre, etDate;
    Button btnSave;
    DBHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_task);

        etTitre = findViewById(R.id.etTitre);
        etDate = findViewById(R.id.etDate);
        btnSave = findViewById(R.id.btnSave);
        db = new DBHelper(this);

        btnSave.setOnClickListener(v -> {
            String titre = etTitre.getText().toString();
            String date = etDate.getText().toString();

            if (titre.isEmpty() || date.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            } else {
                if (db.insertTask(titre, date)) {
                    Toast.makeText(this, "Saved!", Toast.LENGTH_SHORT).show();
                    finish(); // Go back to Main
                } else {
                    Toast.makeText(this, "Error saving task", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}