package com.example.musiclibrarydb11;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
public class DatabaseHelper extends SQLiteOpenHelper {

    // 1. Ime fajla baze koji će se napraviti na telefonu
    private static final String DATABASE_NAME = "MusicLibrary.db";

    // 2. Verzija baze - za sad uvek 1
    private static final int DATABASE_VERSION = 1;

    // 3. Konstruktor - poziva se kad u Activity-ju napišemo "new DatabaseHelper(this)"
    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    // 4. Ovo se poziva SAMO JEDNOM, kad se baza prvi put fizički napravi
    // Prvi put pri instalaciji ili prilikom pokretanja aplikacije
    @Override
    public void onCreate(SQLiteDatabase db) {
        String createUsersTable = "CREATE TABLE Users (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "username TEXT, " +
                "password TEXT)";
        db.execSQL(createUsersTable);
    }

    // 5. Poziva se ako promenimo DATABASE_VERSION (npr. dodamo novu kolonu kasnije)
    // Kada tokom razvoja npr dodajemo novu kolonu u tabeli
    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS Users");
        onCreate(db);
    }
}