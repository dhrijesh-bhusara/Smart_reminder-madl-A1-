package com.student.assignmentplanner;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.hiten.smartreminder.R;
import java.util.List;
import java.util.concurrent.Executors;

public class PlannerRosterActivity extends AppCompatActivity {

    private RecyclerView rvAssignmentRoster;
    private AssignmentRosterAdapter rosterAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_planner_roster);

        rvAssignmentRoster = findViewById(R.id.rvAssignmentRoster);
        rvAssignmentRoster.setLayoutManager(new LinearLayoutManager(this));

        Executors.newSingleThreadExecutor().execute(() -> {
            List<AssignmentEntity> rosterList = AssignmentSqlHelper.getInstance(this).fetchRoster();
            runOnUiThread(() -> {
                rosterAdapter = new AssignmentRosterAdapter(rosterList, this);
                rvAssignmentRoster.setAdapter(rosterAdapter);
            });
        });
    }
}
