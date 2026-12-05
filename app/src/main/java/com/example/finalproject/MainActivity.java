package com.example.finalproject;

import android.content.Intent;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    EditText username;
    EditText password;
    Button login;
    TextView signup;

    SQLiteDatabase db;
    String un;
    String pa;
    SharedPreferences pref;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        db = openOrCreateDatabase("LoginDB", MODE_PRIVATE,null);
        String stmt = "Create table if not exists LoginTBL (username varchar(30), password varchar(30));";
        db.execSQL(stmt);

        pref = PreferenceManager.getDefaultSharedPreferences(this);

        username = findViewById(R.id.username);
        password = findViewById(R.id.password);
        signup = findViewById(R.id.signuplink);
        login = findViewById(R.id.loginButton);

        signup.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(MainActivity.this, SignUp.class);
                startActivity(i);
            }
        });

    }

    public void Login(View v){
        un = username.getText().toString();
        pa = password.getText().toString();

        ViewAllF();

    }

    public void ViewAllF(){
        int x = 0;
        String query = "SELECT username, password FROM LoginTBL WHERE username=? AND password = ?";

        String[] selectionArgs = new String[]{un, pa};

        Cursor c = db.rawQuery(query, selectionArgs);
        if(c.getCount()==0){
            // Key does not exist
            showMessage("Username or password", "Don't exist");
        }else{
            // Key exists
            SharedPreferences.Editor edit = pref.edit();
            edit.putString("username", un);
            edit.putString("password", pa);
            edit.apply();

            Intent i = new Intent(this, Home.class);
            startActivity(i);
        }
    }

    public void showMessage(String title, String message){
        AlertDialog.Builder mess = new AlertDialog.Builder(this);
        mess.setCancelable(true);
        mess.setTitle(title);
        mess.setMessage(message);
        mess.show();
    }
}