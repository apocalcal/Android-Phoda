package com.example.asdsad;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;

public class DiaryDB {

    private static final String TAG = "DiaryDB";
    private static com.example.asdsad.DiaryDB database;
    public static String TABLE_DIARY = "Diary";
    public static int DATEBASE_VERSION = 1;

    private DatabaseHelper helper;
    private SQLiteDatabase db;
    private Context context;

    private DiaryDB(Context context) {

        this.context = context;
    }

    public static com.example.asdsad.DiaryDB getInstance(Context context) {
        if (database == null) {
            database = new com.example.asdsad.DiaryDB(context);
        }
        return database;
    }

    public boolean open() {
        helper = new DatabaseHelper(context);
        db = helper.getWritableDatabase();
        return true;
    }

    public void close() {
        database = null;
    }

    public Cursor rawQuery(String SQL) {
        Cursor c = null;
        try {
            c = db.rawQuery(SQL, null);
        } catch (Exception e) {
            Log.e(TAG, "Exception in rawQuery", e);
        }
        return c;
    }

    public boolean execSQL(String SQL) {
        try {
            Log.d(TAG, "SQL: " + SQL);
            db.execSQL(SQL);
        } catch (Exception e) {
            Log.e(TAG, "Exception in executeQuery", e);
            return false;
        }
        return true;
    }

    private class DatabaseHelper extends SQLiteOpenHelper {
        public DatabaseHelper(Context context) {
            super(context, AppConstants.DATABASE_NAME, null, DATEBASE_VERSION);
        }

        @Override
        public void onCreate(SQLiteDatabase db) {
            String CREATE_SQL = "CREATE TABLE " + TABLE_DIARY + "("
                    + "LOCATION TEXT, "
                    + "TITLE TEXT, "
                    + "CONTENTS TEXT, "
                    + "PIC TEXT"
                    + ")";
            db.execSQL(CREATE_SQL);
        }

        @Override
        public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
            db.execSQL("DROP TABLE IF EXISTS " + TABLE_DIARY);
            onCreate(db);
        }
    }
}
