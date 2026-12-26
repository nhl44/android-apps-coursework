package com.example.loginregisterapp;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {

    // 1. Define Database and Table Names
    public static final String DATABASE_NAME = "User.db";
    public static final String TABLE_NAME = "user_table";

    // 2. Define Column Names
    public static final String COL_1 = "ID";
    public static final String COL_2 = "NAME";
    public static final String COL_3 = "USERNAME";
    public static final String COL_4 = "PASSWORD";
    public static final String COL_5 = "GENDER";
    public static final String COL_6 = "YEAR";

    // Constructor
    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // This SQL command creates the table automatically
        db.execSQL("create table " + TABLE_NAME + " (ID INTEGER PRIMARY KEY AUTOINCREMENT, NAME TEXT, USERNAME TEXT, PASSWORD TEXT, GENDER TEXT, YEAR TEXT)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME);
        onCreate(db);
    }

    // --- METHOD TO REGISTER USER ---
    public boolean insertData(String name, String username, String password, String gender, String year) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues contentValues = new ContentValues();

        // Match the data to the columns
        contentValues.put(COL_2, name);
        contentValues.put(COL_3, username);
        contentValues.put(COL_4, password);
        contentValues.put(COL_5, gender);
        contentValues.put(COL_6, year);

        // Insert and check if it worked (returns -1 if failed)
        long result = db.insert(TABLE_NAME, null, contentValues);
        return result != -1;
    }

    // --- METHOD TO CHECK IF USERNAME EXISTS ---
    public boolean checkUsername(String username) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("Select * from " + TABLE_NAME + " where USERNAME = ?", new String[]{username});
        return cursor.getCount() > 0; // True if user exists
    }

    // --- METHOD TO LOGIN ---
    public boolean checkLogin(String username, String password) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("Select * from " + TABLE_NAME + " where USERNAME = ? AND PASSWORD = ?", new String[]{username, password});
        return cursor.getCount() > 0; // True if username & password match
    }
    // --- METHOD TO GET USER DETAILS ---
    public Cursor getUserDetails(String username) {
        SQLiteDatabase db = this.getReadableDatabase();
        // Select all columns for the specific username
        Cursor cursor = db.rawQuery("Select * from " + TABLE_NAME + " where USERNAME = ?", new String[]{username});
        return cursor;
    }}