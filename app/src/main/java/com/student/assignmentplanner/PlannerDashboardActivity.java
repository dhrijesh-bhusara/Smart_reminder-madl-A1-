package com.student.assignmentplanner;

import android.app.TimePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.hiten.smartreminder.R;
import java.util.Calendar;
import java.util.Locale;
import java.util.concurrent.Executors;

public class PlannerDashboardActivity extends AppCompatActivity {

    private EditText etDueTime, etCategory, etSubjectName, etAssignmentDesc;
    private TextView tvStudyLocation;
    private Button btnFetchPin, btnCommitAssignment, btnLaunchRoster;
    private AssignmentSqlHelper dbHelper;
    private String currentLocation = "UNAVAILABLE";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_planner_dashboard);

        dbHelper = AssignmentSqlHelper.getInstance(this);

        etDueTime = findViewById(R.id.etDueTime);
        etCategory = findViewById(R.id.etCategory);
        etSubjectName = findViewById(R.id.etSubjectName);
        etAssignmentDesc = findViewById(R.id.etAssignmentDesc);
        tvStudyLocation = findViewById(R.id.tvStudyLocation);
        btnFetchPin = findViewById(R.id.btnFetchPin);
        btnCommitAssignment = findViewById(R.id.btnCommitAssignment);
        btnLaunchRoster = findViewById(R.id.btnLaunchRoster);

        etDueTime.setOnClickListener(v -> {
            Calendar calendar = Calendar.getInstance();
            int hour = calendar.get(Calendar.HOUR_OF_DAY);
            int minute = calendar.get(Calendar.MINUTE);

            TimePickerDialog timePickerDialog = new TimePickerDialog(this,
                    (view, hourOfDay, minuteOfHour) -> {
                        String formattedTime = String.format(Locale.getDefault(), "%02d:%02d", hourOfDay, minuteOfHour);
                        etDueTime.setText(formattedTime);
                    }, hour, minute, true);
            timePickerDialog.show();
        });

        btnFetchPin.setOnClickListener(v -> {
            // Mocking location fetch as in the other activity for simplicity or if permission is not handled here
            currentLocation = "Lat: 40.712, Lng: -74.006"; // Mock coordinates
            tvStudyLocation.setText("LOC: " + currentLocation);
        });

        btnCommitAssignment.setOnClickListener(v -> {
            String subject = etSubjectName.getText().toString().trim();
            String desc = etAssignmentDesc.getText().toString().trim();
            String time = etDueTime.getText().toString().trim();
            String category = etCategory.getText().toString().trim();

            if (subject.isEmpty() || desc.isEmpty() || time.isEmpty() || category.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            } else {
                AssignmentEntity entity = new AssignmentEntity(subject, desc, time, currentLocation, category);
                Executors.newSingleThreadExecutor().execute(() -> {
                    dbHelper.commitAssignment(entity);
                    runOnUiThread(() -> {
                        Toast.makeText(this, "Assignment Saved Successfully!", Toast.LENGTH_SHORT).show();
                        clearFields();
                    });
                });
            }
        });

        btnLaunchRoster.setOnClickListener(v -> {
            Intent intent = new Intent(this, PlannerRosterActivity.class);
            startActivity(intent);
        });
    }

    private void clearFields() {
        etSubjectName.setText("");
        etAssignmentDesc.setText("");
        etDueTime.setText("");
        etCategory.setText("");
        tvStudyLocation.setText("LOC: UNAVAILABLE");
        currentLocation = "UNAVAILABLE";
    }
}
