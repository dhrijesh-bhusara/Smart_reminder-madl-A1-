package com.hiten.smartreminder;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import java.util.concurrent.Executors;

public class ViewRemindersActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private ReminderRecyclerAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_reminders);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Your Reminders");
        }

        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setPadding(0, 16, 0, 16);
        recyclerView.setClipToPadding(false);

        // BACKGROUND THREAD: Fixes the Black Screen / ANR!
        Executors.newSingleThreadExecutor().execute(() -> {
            List<ReminderModel> reminderList = ReminderDatabaseHelper.getInstance(this).getAllReminders();

            // Bring the data back to the UI Thread to draw the list
            runOnUiThread(() -> {
                adapter = new ReminderRecyclerAdapter(reminderList, this);
                recyclerView.setAdapter(adapter);
            });
        });
    }
}