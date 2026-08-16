package com.example.musiclibrarydb11;

import android.content.ContentValues;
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
    public void addGenre(String naziv) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        // funkcije su iste kao kod login-a
        values.put("naziv", naziv);
        db.insert("Genres", null, values);
    }

    // Prikaz svih zanrova
    public Cursor getAllGenres() {
        SQLiteDatabase db = this.getReadableDatabase();
        // rawQuery metoda uvijek trazi dva argumenta
        // nas upit nema dodatne parametre, nema ?
        return db.rawQuery("SELECT id AS _id, naziv FROM Genres", null); // daj mi sve redove iz Cursor-a
    }

    // Pretraga zanrova po nazivu ili dijelu naziva
    public Cursor searchGenres(String query) {
        SQLiteDatabase db = this.getReadableDatabase();
        // iz uputstva zadatka, pretraga po sadrzaju iz unesenog teksta
        return db.rawQuery("SELECT id AS _id, naziv FROM Genres WHERE naziv LIKE ?", new String[]{"%" + query + "%"});
    }

    // Brisanje zanra po id-u
    public void deleteGenre(int id) {
        // da mozemo modifikovati
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete("Genres", "id = ?", new String[]{String.valueOf(id)});
    }

    // Dodavanje izvodjaca
    public void addArtist(String naziv, int genreId) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("naziv", naziv);
        values.put("genre_id", genreId);
        db.insert("Artists", null, values);
    }

    // Brisanje izvodjaca po id-u
    public void deleteArtist(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete("Artists", "id = ?", new String[]{String.valueOf(id)});
    }

    // Prikaz svih izvodjaca (sa nazivom zanra spojenim iz Genres tabele)
    public Cursor getAllArtists() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery(
                "SELECT Artists.id AS _id, Artists.naziv, Genres.naziv AS genre_naziv " +
                        "FROM Artists LEFT JOIN Genres ON Artists.genre_id = Genres.id", null);
    }

    // Pretraga izvodjaca po nazivu
    public Cursor searchArtists(String query) {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery(
                "SELECT Artists.id AS _id, Artists.naziv, Genres.naziv AS genre_naziv " +
                        "FROM Artists LEFT JOIN Genres ON Artists.genre_id = Genres.id " +
                        "WHERE Artists.naziv LIKE ?", new String[]{"%" + query + "%"});
    }

}