package com.example.finalproject;

import android.content.Intent;
import android.content.SharedPreferences;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class NewEntry extends AppCompatActivity {

    EditText date;
    EditText entryText;
    Button save;
    Button discard;
    SQLiteDatabase db;
    SharedPreferences pref;
    String currentUser;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_new_entry);

        date = findViewById(R.id.date);
        entryText = findViewById(R.id.entryText);
        save = findViewById(R.id.save);
        discard = findViewById(R.id.discard);
        pref = PreferenceManager.getDefaultSharedPreferences(this);
        currentUser = pref.getString("username", "");


    }

    public void Save(View v) {
        db = openOrCreateDatabase("EntriesDB", MODE_PRIVATE, null);
        String stmt = "Create table if not exists EntriesTBL (username varchar(30), date varchar(10), entry varchar(1000));";
        db.execSQL(stmt);

        String insert = "INSERT into EntriesTBL VALUES (?,?,?)";

        // Compile the statement
        SQLiteStatement compile = db.compileStatement(insert);

        // Add to Table
        compile.bindString(1, currentUser);
        compile.bindString(2, date.getText().toString());
        compile.bindString(3, entryText.getText().toString());
        compile.executeInsert();

        Toast.makeText(NewEntry.this, "Entry added.", Toast.LENGTH_SHORT).show();
        Intent i = new Intent(NewEntry.this, Home.class);
        startActivity(i);
    }

    public void Discard(View v) {
        Toast.makeText(NewEntry.this, "Entry discarded.", Toast.LENGTH_SHORT).show();
        Intent i = new Intent(NewEntry.this, Home.class);
        startActivity(i);
    }

}
