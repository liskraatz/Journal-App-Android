package com.example.finalproject;

import static android.app.ProgressDialog.show;

import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.sql.RowId;

public class Details extends AppCompatActivity {

    ImageButton delete;
    Button back;
    TextView date;
    TextView title;
    TextView entryText;

    SharedPreferences pref;
    SQLiteDatabase db;

    String clickedDate;
    String clickedEntry;
    int clickedRow;

    String currentUser;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_details);

        delete = findViewById(R.id.delete);
        back = findViewById(R.id.back);
        date = findViewById(R.id.date);
        title = findViewById(R.id.title);
        entryText = findViewById(R.id.entryText);

        clickedDate = getIntent().getStringExtra("date");
        clickedEntry = getIntent().getStringExtra("entry");
        clickedRow = getIntent().getIntExtra("rowId", -1);

        date.setText(clickedDate);
        title.setText(clickedEntry);

        pref = PreferenceManager.getDefaultSharedPreferences(this);
        currentUser = pref.getString("username", "");


        db = openOrCreateDatabase("EntriesDB", MODE_PRIVATE, null);
        String stmt = "Create table if not exists EntriesTBL (username varchar(30), date varchar(10), entry varchar(1000));";
        db.execSQL(stmt);

        String query = "SELECT entry FROM EntriesTBL WHERE rowId = ?";
        Cursor c = db.rawQuery(query, new String[]{String.valueOf(clickedRow)});

        if(c.moveToFirst()){ // True if row is found
            String fullEntryText = c.getString(0);
            entryText.setText(fullEntryText);
        }
        c.close();


        // Delete Entry
        delete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                AlertDialog.Builder confirm = new AlertDialog.Builder(Details.this);
                confirm.setTitle("Delete Entry");
                confirm.setMessage("Are you sure you want to delete this entry?");


                // Confirm Deletion
                confirm.setPositiveButton("Yes", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {

                        db.execSQL("DELETE FROM EntriesTBL WHERE rowId = ?", new String[]{String.valueOf(clickedRow)});

                        // Confirmation
                        Toast.makeText(Details.this, "Entry has been deleted.", Toast.LENGTH_SHORT).show();

                        Intent i = new Intent(Details.this, Home.class);
                        startActivity(i);
                    }
                });

                // Don't delete
                confirm.setNegativeButton("No", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {

                        // Dismiss
                        dialog.dismiss();
                    }
                });

                confirm.show();

            }
        });

    }

    public void Back(View v){
        Intent i = new Intent(Details.this, Home.class);
        startActivity(i);
    }

}