package com.example.musiclibrarydb11;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;

import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import android.content.Intent;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this); //ispod statusne trake
        setContentView(R.layout.activity_main);

        EditText etUsername = findViewById(R.id.etUsername);
        EditText etPassword = findViewById(R.id.etPassword);
        Button btnLogin = findViewById(R.id.btnLogin);

        DatabaseHelper dbHelper = new DatabaseHelper(this); //konekcija ka bazi

        // Set click listener
        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // logika
                String username = etUsername.getText().toString().trim();
                String password = etPassword.getText().toString().trim();

                SQLiteDatabase db = dbHelper.getReadableDatabase();

                Cursor cursor = db.rawQuery(
                        "SELECT * FROM Users WHERE username = ?",
                        new String[]{username}
                );

                if (cursor.moveToFirst()) {
                    // Korisnik POSTOJI u bazi
                    String passwordFromDb = cursor.getString(cursor.getColumnIndexOrThrow("password"));
                    // cursor.getColumnIndexOrThrow - pozicija kolone koja se zove password

                    if (passwordFromDb.equals(password)) {
                        Toast.makeText(MainActivity.this, "Uspešna prijava!", Toast.LENGTH_SHORT).show();
                        startActivity(new Intent(MainActivity.this, ArtistsActivity.class));
                        // ovde ćemo kasnije dodati prelazak na sledeći ekran
                    } else {
                        Toast.makeText(MainActivity.this, "Pogrešna šifra!", Toast.LENGTH_SHORT).show();
                    }

                } else {
                    // Korisnik NE POSTOJI - pravimo novog
                    ContentValues values = new ContentValues();
                    values.put("username", username);
                    values.put("password", password);

                    SQLiteDatabase dbWrite = dbHelper.getWritableDatabase();
                    dbWrite.insert("Users", null, values);

                    Toast.makeText(MainActivity.this, "Novi korisnik napravljen, uspjzešna prijava!", Toast.LENGTH_SHORT).show();
                    startActivity(new Intent(MainActivity.this, GenresActivity.class));
                }

                cursor.close(); // Oslobadjanje memorije
            }
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}