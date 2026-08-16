package com.example.musiclibrarydb11;

import android.os.Bundle;
import android.content.Intent;
import android.database.Cursor;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.SimpleCursorAdapter;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;

public class ArtistsActivity extends AppCompatActivity {

    private DatabaseHelper dbHelper;
    private ListView listView;
    private EditText etArtist, etFilterArtist;
    private Button btnAddArtist, btnSearchArtist;
    private Spinner spinnerGenre;

    private List<Integer> genreIds = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_artists);

        etArtist = findViewById(R.id.etArtist);
        etFilterArtist = findViewById(R.id.etFilterArtist);
        btnAddArtist = findViewById(R.id.btnAddArtist);
        btnSearchArtist = findViewById(R.id.btnSearchArtist);
        listView = findViewById(R.id.artists_view);
        spinnerGenre = findViewById(R.id.spinnerGenre);

        dbHelper = new DatabaseHelper(this);

        loadGenresIntoSpinner();
        loadArtists(null);

        // Klik na "AddGenre" dugme
        btnAddArtist.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String naziv = etArtist.getText().toString().trim();

                if(naziv.isEmpty() || genreIds.isEmpty()) {
                    Toast.makeText(ArtistsActivity.this, "Input name and pick a genre!", Toast.LENGTH_SHORT).show();
                    return;
                }
                int selectedPosition = spinnerGenre.getSelectedItemPosition();
                int genreId = genreIds.get(selectedPosition);

                dbHelper.addArtist(naziv, genreId);
                etArtist.setText(""); //isprazni polje nakon dodavanja da korisnik moze da kuca sledeci zanr
                loadArtists(null);
                Toast.makeText(ArtistsActivity.this, "Artist added!", Toast.LENGTH_SHORT).show();
            }
        });

        btnSearchArtist.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String query = etFilterArtist.getText().toString().trim();
                loadArtists(query);
            }
        });

        listView.setOnItemLongClickListener(new android.widget.AdapterView.OnItemLongClickListener() {
            @Override
            public boolean onItemLongClick(android.widget.AdapterView<?> parent, View view, int position, long id) {
                dbHelper.deleteArtist((int) id);
                loadArtists(null);
                Toast.makeText(ArtistsActivity.this, "Artist deleted!", Toast.LENGTH_SHORT).show();
                return true;
            }
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    // Puni listu izvodjaca
    private void loadArtists(String query) {
        Cursor cursor;
        if (query == null) {
            cursor = dbHelper.getAllArtists();
        } else {
            cursor = dbHelper.searchArtists(query);
        }

        SimpleCursorAdapter adapter = new SimpleCursorAdapter(
                this,
                android.R.layout.simple_list_item_1,
                cursor,
                new String[]{"naziv"},
                new int[]{android.R.id.text1},
                0
        );
        listView.setAdapter(adapter);
    }

    // Puni Spinner nazivima zanrova iz baze
    private void loadGenresIntoSpinner() {
        genreIds.clear();
        List<String> genreNames = new ArrayList<>();

        Cursor cursor = dbHelper.getAllGenres();
        while (cursor.moveToNext()) {
            int id = cursor.getInt(cursor.getColumnIndexOrThrow("_id"));
            String naziv = cursor.getString(cursor.getColumnIndexOrThrow("naziv"));
            genreIds.add(id);
            genreNames.add(naziv);
        }
        cursor.close();

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, genreNames);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerGenre.setAdapter(adapter);
    }
}