package com.example.planningapp;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    DBHelper db;
    ArrayList<Task> taskList;

    RecyclerView recyclerViewTasks;
    TaskAdapter taskAdapter;
    Button btnGoToAdd; // Type de composant dans activity_main.xml

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        db = new DBHelper(this);
        taskList = new ArrayList<>();

        // Assurez-vous que les IDs existent dans activity_main.xml (Vérifié)
        btnGoToAdd = findViewById(R.id.btnGoToAdd);
        recyclerViewTasks = findViewById(R.id.recyclerViewTasks);

        // RecyclerView Setup
        recyclerViewTasks.setLayoutManager(new LinearLayoutManager(this));

        // Set up the click listener for the ADD button
        btnGoToAdd.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AddTaskActivity.class);
            startActivity(intent);
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadData(); // This is called every time the activity comes to the foreground
    }

    private void loadData() {
        taskList.clear(); // Clear the old data

        Cursor cursor = db.getTasks();

        if (cursor.getCount() == 0) {
            Toast.makeText(this, "No tasks found", Toast.LENGTH_SHORT).show();
        } else {
            while (cursor.moveToNext()) {
                // Read data from the Cursor and create a Task object
                int id = cursor.getInt(0);          // ID is index 0
                String title = cursor.getString(1); // Title is index 1
                String date = cursor.getString(2);  // Date is index 2

                // Add the new Task object to the list
                taskList.add(new Task(id, title, date));
            }
            cursor.close();
        }

        // Update the adapter with the new data list
        taskAdapter = new TaskAdapter(this, taskList);
        recyclerViewTasks.setAdapter(taskAdapter);
    }
}