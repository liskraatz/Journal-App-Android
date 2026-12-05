package com.example.finalproject;

import android.content.Intent;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ImageButton;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Home extends AppCompatActivity {

    ImageButton logout;
    SharedPreferences pref;
    ImageButton newEntry;
    ListView entryList;
    SQLiteDatabase db;

    String dates[];
    String entries[];
    int rowIds[];

    String currentUser;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_home);

        logout = findViewById(R.id.lock);
        pref = PreferenceManager.getDefaultSharedPreferences(this);
        newEntry = findViewById(R.id.newEntry);
        entryList = findViewById(R.id.list);

        currentUser = pref.getString("username", "");


        // Load Entries
        db = openOrCreateDatabase("EntriesDB", MODE_PRIVATE, null);
        String stmt = "Create table if not exists EntriesTBL (username varchar(30), date varchar(10), entry varchar(1000));";
        db.execSQL(stmt);

        int count = 0;

        String query = "SELECT rowId, date, entry FROM EntriesTBL WHERE username = ?;";
        Cursor c = db.rawQuery(query, new String[]{currentUser}); // contains all rows from table8 with current logged-in username
        dates = new String[c.getCount()]; // Determine length
        entries = new String[c.getCount()];
        rowIds = new int[c.getCount()];


        // Populate arrays for list
        while (c.moveToNext()){ // Every row the cursor visits
            rowIds[count] = c.getInt(0);
            entries[count] = "Entry #" + (count + 1);
            dates[count] = c.getString(1);
            count ++;
        }
        c.close();

        ListAdapter adapter = new ListAdapter(Home.this, entries, dates);
        entryList.setAdapter(adapter);


        // Logout
        logout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(Home.this, "You are logged out.", Toast.LENGTH_SHORT).show();

                SharedPreferences.Editor edit = pref.edit();
                edit.remove("username");
                edit.remove("password");
                edit.apply();

                Intent i = new Intent(Home.this, MainActivity.class);
                startActivity(i);
            }
        });

        // New Entry
        newEntry.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

            Intent i = new Intent(Home.this, NewEntry.class);
            startActivity(i);


            }
        });

        entryList.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {

                String selectedDate = dates[position];
                String selectedEntry = entries[position];
                int selectedRowId = rowIds[position];

                Intent i = new Intent(Home.this, Details.class);
                i.putExtra("date", selectedDate);
                i.putExtra("entry", selectedEntry);
                i.putExtra("rowId", selectedRowId);
                startActivity(i);


            }
        });

        String username = pref.getString("username", "n/a");
        String password = pref.getString("password", "n/a");

    }
}