package com.student.assignmentplanner;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.ArrayList;
import java.util.List;

public class AssignmentSqlHelper extends SQLiteOpenHelper {

    private static AssignmentSqlHelper instance;
    private static final String DATABASE_NAME = "PlannerDB_4";
    private static final int DATABASE_VERSION = 1;
    private static final String TABLE_NAME = "assignments_4";

    private static final String COL_ID = "id";
    private static final String COL_SUBJECT = "subject";
    private static final String COL_DESC = "description";
    private static final String COL_TIME = "due_time";
    private static final String COL_LOC = "location_pin";
    private static final String COL_CAT = "category";

    public static synchronized AssignmentSqlHelper getInstance(Context context) {
        if (instance == null) {
            instance = new AssignmentSqlHelper(context.getApplicationContext());
        }
        return instance;
    }

    private AssignmentSqlHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String CREATE_QUERY = "CREATE TABLE " + TABLE_NAME + "("
                + COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                + COL_SUBJECT + " TEXT,"
                + COL_DESC + " TEXT,"
                + COL_TIME + " TEXT,"
                + COL_LOC + " TEXT,"
                + COL_CAT + " TEXT" + ")";
        db.execSQL(CREATE_QUERY);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME);
        onCreate(db);
    }

    public long commitAssignment(AssignmentEntity entity) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(COL_SUBJECT, entity.getSubjectName());
        cv.put(COL_DESC, entity.getAssignmentDesc());
        cv.put(COL_TIME, entity.getDueTime());
        cv.put(COL_LOC, entity.getStudyLocationPin());
        cv.put(COL_CAT, entity.getCategory());
        return db.insert(TABLE_NAME, null, cv);
    }

    public List<AssignmentEntity> fetchRoster() {
        List<AssignmentEntity> roster = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_NAME, null);

        if (cursor != null && cursor.moveToFirst()) {
            do {
                roster.add(new AssignmentEntity(
                        cursor.getInt(cursor.getColumnIndexOrThrow(COL_ID)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COL_SUBJECT)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COL_DESC)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COL_TIME)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COL_LOC)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COL_CAT))
                ));
            } while (cursor.moveToNext());
            cursor.close();
        }
        return roster;
    }
}
