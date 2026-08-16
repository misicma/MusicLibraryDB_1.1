package com.example.musiclibrarydb11;

import android.os.Bundle;
import android.database.Cursor;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.SimpleCursorAdapter;
import android.widget.Toast;
import android.content.Intent;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class GenresActivity extends AppCompatActivity {

    private DatabaseHelper dbHelper;
    private ListView listView;
    private EditText etGenres, etFilterGenre;
    private Button btnAddGenre, btnSearch;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_genres); //ovaj XML fajl je izgled ovog ekrana

        // Povezivanje sa XML elementima
        etGenres = findViewById(R.id.etGenres);
        etFilterGenre = findViewById(R.id.etFilterGenre);
        btnAddGenre = findViewById(R.id.btnAddGenre);
        btnSearch = findViewById(R.id.btnSearch);
        listView = findViewById(R.id.genres_view);
        Button btnGoToArtists = findViewById(R.id.btnGoToArtists);

        // Konekcija ka bazi
        dbHelper = new DatabaseHelper(this);

        // Ucitaj sve zanrove odmah pri otvaranju ekrana
        loadGenres(null);

        // Klik na "AddGenre" dugme
        btnAddGenre.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String naziv = etGenres.getText().toString().trim();

                if(naziv.isEmpty()) {
                    Toast.makeText(GenresActivity.this, "Input name of genre!", Toast.LENGTH_SHORT).show();
                    return;
                }

                dbHelper.addGenre(naziv);
                etGenres.setText(""); //isprazni polje nakon dodavanja da korisnik moze da kuca sledeci zanr
                loadGenres(null);
                Toast.makeText(GenresActivity.this, "Genre added!", Toast.LENGTH_SHORT).show();
            }
        });

        // Klik na "Pretrazi"
        btnSearch.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String query = etFilterGenre.getText().toString().trim();
                loadGenres(query); // osvezi listu, ali filtrirano
            }
        });

        // Long-click na stavku u listi = brisanje
        listView.setOnItemLongClickListener(new android.widget.AdapterView.OnItemLongClickListener() {
            @Override
            public boolean onItemLongClick(android.widget.AdapterView<?> parent, View view, int position, long id) {
                dbHelper.deleteGenre((int) id);
                loadGenres(null);
                Toast.makeText(GenresActivity.this, "Genre deleted!", Toast.LENGTH_SHORT).show();
                return true;
            }
        });

        btnGoToArtists.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(GenresActivity.this, ArtistsActivity.class));
            }
        });
    }

    // Metoda koja "puni" listu - ako je query null, prikazuje sve, inace filtrira
    private void loadGenres(String query) {
        Cursor cursor;

        if(query == null) {
            cursor = dbHelper.getAllGenres();
        } else {
            cursor = dbHelper.searchGenres(query);
        }

        // Prolazi kroz svaki red i prikazuje nam u ovom slucaju naziv zanra
        SimpleCursorAdapter adapter = new SimpleCursorAdapter(
                this,
                android.R.layout.simple_list_item_1,
                cursor,
                new String[]{"naziv"}, // uzmi kolonu "naziv" iz baze
                new int[]{android.R.id.text1}, // stavi taj tekst u text1 polje na ekranu
                0
        );

        listView.setAdapter(adapter);
    }
}