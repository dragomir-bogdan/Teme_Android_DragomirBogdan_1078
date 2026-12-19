package com.example.seminar12;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "phones.db";
    private static final int DATABASE_VERSION = 1;

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE phone (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "model TEXT, " +
                "year INTEGER, " +
                "price REAL)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS phone");
        onCreate(db);
    }


    public void insertPhone(String model, int year, double price) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("model", model);
        values.put("year", year);
        values.put("price", price);
        db.insert("phone", null, values);
    }


    public List<Phone> getAllPhones() {
        List<Phone> phoneList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM phone", null);

        if (cursor.moveToFirst()) {
            do {
                int id = cursor.getInt(cursor.getColumnIndexOrThrow("id"));
                String model = cursor.getString(cursor.getColumnIndexOrThrow("model"));
                int year = cursor.getInt(cursor.getColumnIndexOrThrow("year"));
                double price = cursor.getDouble(cursor.getColumnIndexOrThrow("price"));
                phoneList.add(new Phone(id, model, year, price));
            } while (cursor.moveToNext());
        }
        cursor.close();
        return phoneList;
    }


    public List<Phone> getPhonesByModel(String modelParam) {
        List<Phone> phoneList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(
                "SELECT * FROM phone WHERE model = ?",
                new String[]{modelParam});

        if (cursor.moveToFirst()) {
            do {
                int id = cursor.getInt(cursor.getColumnIndexOrThrow("id"));
                String model = cursor.getString(cursor.getColumnIndexOrThrow("model"));
                int year = cursor.getInt(cursor.getColumnIndexOrThrow("year"));
                double price = cursor.getDouble(cursor.getColumnIndexOrThrow("price"));
                phoneList.add(new Phone(id, model, year, price));
            } while (cursor.moveToNext());
        }
        cursor.close();
        return phoneList;
    }


    public List<Phone> getPhonesByYearRange(int minYear, int maxYear) {
        List<Phone> phoneList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(
                "SELECT * FROM phone WHERE year BETWEEN ? AND ?",
                new String[]{String.valueOf(minYear), String.valueOf(maxYear)});

        if (cursor.moveToFirst()) {
            do {
                int id = cursor.getInt(cursor.getColumnIndexOrThrow("id"));
                String model = cursor.getString(cursor.getColumnIndexOrThrow("model"));
                int year = cursor.getInt(cursor.getColumnIndexOrThrow("year"));
                double price = cursor.getDouble(cursor.getColumnIndexOrThrow("price"));
                phoneList.add(new Phone(id, model, year, price));
            } while (cursor.moveToNext());
        }
        cursor.close();
        return phoneList;
    }


    public void deletePhonesCheaperThan(double maxPrice) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete("phone", "price < ?", new String[]{String.valueOf(maxPrice)});
    }


    public void incrementYearByModelPrefix(String letter) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.execSQL(
                "UPDATE phone SET year = year + 1 WHERE model LIKE ?",
                new Object[]{letter + "%"});
    }
}