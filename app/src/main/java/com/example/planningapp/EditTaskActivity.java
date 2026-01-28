package com.example.planningapp;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class EditTaskActivity extends AppCompatActivity {

    EditText etTitre, etDate;
    Button btnUpdate, btnDelete;
    DBHelper db;
    String taskId; // ID stored as a String for use in DBHelper methods

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_task);

        etTitre = findViewById(R.id.etEditTitre);
        etDate = findViewById(R.id.etEditDate);
        btnUpdate = findViewById(R.id.btnUpdate);
        btnDelete = findViewById(R.id.btnDelete);
        db = new DBHelper(this);

        // Get the ID sent from TaskAdapter
        int idInt = getIntent().getIntExtra("task_id", -1);
        taskId = String.valueOf(idInt);

        if (idInt == -1) {
            Toast.makeText(this, "Error: Task ID missing.", Toast.LENGTH_LONG).show();
            finish();
            return;
        }

        // Load existing data into the fields
        loadTaskData(taskId);

        // UPDATE BUTTON
        btnUpdate.setOnClickListener(v -> {
            String titre = etTitre.getText().toString();
            String date = etDate.getText().toString();

            if (titre.isEmpty() || date.isEmpty()) {
                Toast.makeText(this, "Please fill both fields.", Toast.LENGTH_SHORT).show();
                return;
            }

            if(db.updateTask(taskId, titre, date)){
                Toast.makeText(this, "Task Updated successfully!", Toast.LENGTH_SHORT).show();
                finish();
            } else {
                Toast.makeText(this, "Error Updating", Toast.LENGTH_SHORT).show();
            }
        });

        // DELETE BUTTON
        btnDelete.setOnClickListener(v -> {
            if(db.deleteTask(taskId)){
                Toast.makeText(this, "Task Deleted", Toast.LENGTH_SHORT).show();
                finish();
            } else {
                Toast.makeText(this, "Error Deleting", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void loadTaskData(String id) {
        SQLiteDatabase MyDB = db.getReadableDatabase();
        Cursor cursor = MyDB.rawQuery("SELECT * FROM " + DBHelper.TABLE_NAME + " WHERE " + DBHelper.COL_ID + " = ?", new String[]{id});

        if (cursor != null && cursor.moveToFirst()) {
            // Retrieve data using column indices (must match DBHelper's creation order)
            String title = cursor.getString(1); // Title is column 1
            String date = cursor.getString(2);  // Date is column 2

            etTitre.setText(title);
            etDate.setText(date);
            cursor.close();
        } else {
            Toast.makeText(this, "Task not found.", Toast.LENGTH_SHORT).show();
        }
    }
}