package com.example.planningapp;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DBHelper extends SQLiteOpenHelper {

    public static final String DBNAME = "Planning.db";
    public static final String TABLE_NAME = "tasks";
    public static final String COL_ID = "ID";
    public static final String COL_TITLE = "TITRE";
    public static final String COL_DATE = "DATE";

    public DBHelper(Context context) {
        super(context, DBNAME, null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase MyDB) {
        MyDB.execSQL("create Table " + TABLE_NAME + "(" + COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " + COL_TITLE + " TEXT, " + COL_DATE + " TEXT)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase MyDB, int i, int i1) {
        MyDB.execSQL("drop Table if exists " + TABLE_NAME);
        onCreate(MyDB);
    }

    public Boolean insertTask(String titre, String date) {
        SQLiteDatabase MyDB = this.getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put(COL_TITLE, titre);
        contentValues.put(COL_DATE, date);
        long result = MyDB.insert(TABLE_NAME, null, contentValues);
        return result != -1;
    }

    public Cursor getTasks() {
        SQLiteDatabase MyDB = this.getWritableDatabase();
        return MyDB.rawQuery("Select * from " + TABLE_NAME, null);
    }

    public Boolean updateTask(String id, String titre, String date) {
        SQLiteDatabase MyDB = this.getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put(COL_TITLE, titre);
        contentValues.put(COL_DATE, date);
        long result = MyDB.update(TABLE_NAME, contentValues, "ID=?", new String[]{id});
        return result != -1;
    }

    public Boolean deleteTask(String id) {
        SQLiteDatabase MyDB = this.getWritableDatabase();
        long result = MyDB.delete(TABLE_NAME, "ID=?", new String[]{id});
        return result != -1;
    }
}