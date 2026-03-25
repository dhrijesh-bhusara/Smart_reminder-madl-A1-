package com.hiten.smartreminder;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.ArrayList;
import java.util.List;

public class ReminderDatabaseHelper extends SQLiteOpenHelper {

    private static ReminderDatabaseHelper instance;
    private static final String DATABASE_NAME = "SmartDesk_v3.db";
    private static final int DATABASE_VERSION = 3; 
    private static final String TABLE_NAME = "master_reminders";

    private static final String COLUMN_ID = "id";
    private static final String COLUMN_TITLE = "title";
    private static final String COLUMN_DESCRIPTION = "description";
    private static final String COLUMN_TIME = "time";
    private static final String COLUMN_LOCATION = "location";
    private static final String COLUMN_CATEGORY = "category";
    private static final String COLUMN_PRIORITY = "priority";

    public static synchronized ReminderDatabaseHelper getInstance(Context context) {
        if (instance == null) {
            instance = new ReminderDatabaseHelper(context.getApplicationContext());
        }
        return instance;
    }

    private ReminderDatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String CREATE_TABLE = "CREATE TABLE " + TABLE_NAME + "("
                + COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                + COLUMN_TITLE + " TEXT,"
                + COLUMN_DESCRIPTION + " TEXT,"
                + COLUMN_TIME + " TEXT,"
                + COLUMN_LOCATION + " TEXT,"
                + COLUMN_CATEGORY + " TEXT,"
                + COLUMN_PRIORITY + " TEXT" + ")";
        db.execSQL(CREATE_TABLE);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME);
        onCreate(db);
    }

    public long insertReminder(ReminderModel reminder) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_TITLE, reminder.getTitle());
        values.put(COLUMN_DESCRIPTION, reminder.getDescription());
        values.put(COLUMN_TIME, reminder.getTime());
        values.put(COLUMN_LOCATION, reminder.getLocation());
        values.put(COLUMN_CATEGORY, reminder.getCategory());
        values.put(COLUMN_PRIORITY, reminder.getPriority());
        return db.insert(TABLE_NAME, null, values);
    }

    public List<ReminderModel> getAllReminders() {
        List<ReminderModel> reminders = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        
        // UPS Logic: Custom sort order (High -> Medium -> Low)
        String orderBy = "CASE " + COLUMN_PRIORITY + 
                         " WHEN 'High' THEN 1 " +
                         " WHEN 'high' THEN 1 " +
                         " WHEN 'Medium' THEN 2 " +
                         " WHEN 'med' THEN 2 " +
                         " WHEN 'Low' THEN 3 " +
                         " WHEN 'low' THEN 3 " +
                         " ELSE 4 END ASC";

        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_NAME + " ORDER BY " + orderBy, null);

        if (cursor != null && cursor.moveToFirst()) {
            do {
                reminders.add(new ReminderModel(
                        cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ID)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_TITLE)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_DESCRIPTION)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_TIME)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_LOCATION)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_CATEGORY)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_PRIORITY))
                ));
            } while (cursor.moveToNext());
            cursor.close();
        }
        return reminders;
    }
}
