package com.example.musiclibrarydb11;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
public class DatabaseHelper extends SQLiteOpenHelper {

    // 1. Ime fajla baze koji će se napraviti na telefonu
    private static final String DATABASE_NAME = "MusicLibrary.db";

    // 2. Verzija baze - za sad uvek 1
    private static final int DATABASE_VERSION = 2;

    // 3. Konstruktor - poziva se kad u Activity-ju napišemo "new DatabaseHelper(this)"
    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    // 4. Ovo se poziva SAMO JEDNOM, kad se baza prvi put fizički napravi
    // Prvi put pri instalaciji ili prilikom pokretanja aplikacije
    @Override
    public void onCreate(SQLiteDatabase db) {

        // Users
        String createUsersTable = "CREATE TABLE Users (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "username TEXT, " +
                "password TEXT)";
        db.execSQL(createUsersTable);

        // Zanrovi
        String createGenresTable = "CREATE TABLE Genres (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "naziv TEXT)";
        db.execSQL(createGenresTable);

        // Izvodjaci
        String createArtistsTable = "CREATE TABLE Artists (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "naziv TEXT, " +
                "genre_id INTEGER)";
        db.execSQL(createArtistsTable);

        // Pjesme
        String createSongsTable = "CREATE TABLE Songs (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "naziv TEXT, " +
                "genre_id INTEGER, " +
                "artist_id INTEGER)";
        db.execSQL(createSongsTable);

        // Plejliste
        String createPlaylistsTable = "CREATE TABLE Playlists (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "naziv TEXT, " +
                "user_id INTEGER)";
        db.execSQL(createPlaylistsTable);

        // Pjesme iz plejlisti
        String createPlaylistSongsTable = "CREATE TABLE PlaylistSongs (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "playlist_id INTEGER, " +
                "song_id INTEGER)";
        db.execSQL(createPlaylistSongsTable);

    }

    // 5. Poziva se ako promenimo DATABASE_VERSION (npr. dodamo novu kolonu kasnije)
    // Kada tokom razvoja npr dodajemo novu kolonu u tabeli
    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS Users");
        db.execSQL("DROP TABLE IF EXISTS Genres");
        db.execSQL("DROP TABLE IF EXISTS Artists");
        db.execSQL("DROP TABLE IF EXISTS Songs");
        db.execSQL("DROP TABLE IF EXISTS Playlists");
        db.execSQL("DROP TABLE IF EXISTS PlaylistSongs");
        onCreate(db);
    }

    // Dodavanje novog zanra
    public void AddGenre(String naziv) {

    }

    // Prikaz svih zanrova
    public Cursor getAllGenres() {

    }

    // Pretraga zanrova po nazivu ili dijelu naziva
    public Cursor searchGenres(String query) {

    }

    // Brisanje zanra po id-u
    public void deleteGenre(int id) {

    }

}