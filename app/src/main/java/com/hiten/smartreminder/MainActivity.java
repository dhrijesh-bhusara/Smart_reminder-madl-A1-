package com.hiten.smartreminder;

import android.Manifest;
import android.app.TimePickerDialog;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Build;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.work.PeriodicWorkRequest;
import androidx.work.WorkManager;

import com.google.android.material.button.MaterialButton;

import java.util.Calendar;
import java.util.Locale;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class MainActivity extends AppCompatActivity {

    private EditText etTitle, etDescription, etTime, etCategory, etPriority;
    private TextView tvLocation;
    private MaterialButton btnGetLocation, btnAddReminder, btnViewReminders;
    private ReminderDatabaseHelper dbHelper;
    private String currentLocation = "Not fetched yet";

    private static final int LOCATION_PERMISSION_REQUEST_CODE = 100;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        dbHelper = ReminderDatabaseHelper.getInstance(this);

        // Binding IDs from the new professional layout
        etTitle = findViewById(R.id.etTitle);
        etDescription = findViewById(R.id.etDescription);
        etTime = findViewById(R.id.etTime);
        etCategory = findViewById(R.id.etCategory);
        etPriority = findViewById(R.id.etPriority); // UPS Feature field
        tvLocation = findViewById(R.id.tvLocation);
        btnGetLocation = findViewById(R.id.btnGetLocation);
        btnAddReminder = findViewById(R.id.btnAddReminder);
        btnViewReminders = findViewById(R.id.btnViewReminders);

        etTime.setOnClickListener(v -> {
            Calendar calendar = Calendar.getInstance();
            int hour = calendar.get(Calendar.HOUR_OF_DAY);
            int minute = calendar.get(Calendar.MINUTE);

            TimePickerDialog timePickerDialog = new TimePickerDialog(MainActivity.this,
                    (view, hourOfDay, minuteOfHour) -> {
                        String amPm = (hourOfDay >= 12) ? "PM" : "AM";
                        int displayHour = (hourOfDay > 12) ? hourOfDay - 12 : (hourOfDay == 0 ? 12 : hourOfDay);
                        String formattedTime = String.format(Locale.getDefault(), "%02d:%02d %s", displayHour, minuteOfHour, amPm);
                        etTime.setText(formattedTime);
                    }, hour, minute, false);
            timePickerDialog.show();
        });

        btnGetLocation.setOnClickListener(v -> checkLocationPermission());

        btnAddReminder.setOnClickListener(v -> {
            String title = etTitle.getText().toString().trim();
            String desc = etDescription.getText().toString().trim();
            String time = etTime.getText().toString().trim();
            String category = etCategory.getText().toString().trim();
            String priority = etPriority.getText().toString().trim();

            if (title.isEmpty() || desc.isEmpty() || time.isEmpty() || category.isEmpty() || priority.isEmpty()) {
                Toast.makeText(MainActivity.this, "Complete all fields to sync", Toast.LENGTH_SHORT).show();
            } else {
                // Using the updated Model with Priority (UPS)
                ReminderModel reminder = new ReminderModel(title, desc, time, currentLocation, category, priority);

                Executors.newSingleThreadExecutor().execute(() -> {
                    dbHelper.insertReminder(reminder);
                    runOnUiThread(() -> {
                        Toast.makeText(MainActivity.this, "Master Record Synchronized!", Toast.LENGTH_SHORT).show();
                        clearFields();
                        scheduleNotification();
                    });
                });
            }
        });

        btnViewReminders.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, ViewRemindersActivity.class);
            startActivity(intent);
        });

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED) {
                ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.POST_NOTIFICATIONS}, 101);
            }
        }
    }

    private void checkLocationPermission() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.ACCESS_FINE_LOCATION}, LOCATION_PERMISSION_REQUEST_CODE);
        } else {
            getLastLocation();
        }
    }

    private void getLastLocation() {
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            return;
        }

        LocationManager locationManager = (LocationManager) getSystemService(Context.LOCATION_SERVICE);
        
        if (!locationManager.isProviderEnabled(LocationManager.GPS_PROVIDER)) {
            Toast.makeText(this, "Enable GPS for precise tracking", Toast.LENGTH_SHORT).show();
            return;
        }

        Toast.makeText(this, "Detecting GPS...", Toast.LENGTH_SHORT).show();

        locationManager.requestSingleUpdate(LocationManager.GPS_PROVIDER, new LocationListener() {
            @Override
            public void onLocationChanged(@NonNull Location location) {
                currentLocation = String.format(Locale.getDefault(), "Lat: %.3f, Lng: %.3f", location.getLatitude(), location.getLongitude());
                tvLocation.setText("📍 Detected: " + currentLocation);
            }

            @Override
            public void onStatusChanged(String provider, int status, Bundle extras) {}
            @Override
            public void onProviderEnabled(@NonNull String provider) {}
            @Override
            public void onProviderDisabled(@NonNull String provider) {}
        }, null);
    }

    private void clearFields() {
        etTitle.setText("");
        etDescription.setText("");
        etTime.setText("");
        etCategory.setText("");
        etPriority.setText("");
        tvLocation.setText("📍 Pinpoint Location");
        currentLocation = "Not fetched yet";
    }

    private void scheduleNotification() {
        PeriodicWorkRequest notificationWork = new PeriodicWorkRequest.Builder(NotificationWorker.class, 15, TimeUnit.MINUTES).build();
        WorkManager.getInstance(this).enqueue(notificationWork);
    }
}
