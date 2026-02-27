package com.example.librarymanagementsystem;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DB extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "Library.db";
    private static final String TABLE_NAME = "books";
    private static final String COL_1 = "ID";
    private static final String COL_2 = "BOOK_NAME";
    private static final String COL_3 = "AUTHOR";
    private static final String COL_4 = "LOCATION";

    public DB(Context context) {
        super(context, "Library.db", null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("create table " + TABLE_NAME + " (ID INTEGER PRIMARY KEY AUTOINCREMENT, BOOK_NAME TEXT, AUTHOR TEXT, LOCATION TEXT)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME);
        onCreate(db);
    }

    public void saveBook(String name, String author, String location) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put(COL_2, name);
        contentValues.put(COL_3, author);
        contentValues.put(COL_4, location);
        db.insert(TABLE_NAME, null, contentValues);
    }

    public String findBook(String name) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("select * from " + TABLE_NAME + " where " + COL_2 + "='" + name + "'", null);
        
        String result = "Book Not Found";
        if (cursor.moveToFirst()) {
            result = "Author: " + cursor.getString(2) + "\nLocation: " + cursor.getString(3);
        }
        cursor.close();
        return result;
    }
}