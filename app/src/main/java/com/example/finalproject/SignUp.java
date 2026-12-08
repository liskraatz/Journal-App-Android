package com.example.finalproject;

import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteStatement;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class SignUp extends AppCompatActivity {

    EditText username;
    EditText password;
    Button signup;
    TextView login;

    SQLiteDatabase db;
    SharedPreferences pref;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_sign_up);

        username = findViewById(R.id.username);
        password = findViewById(R.id.password);
        signup = findViewById(R.id.SignupButton);
        login = findViewById(R.id.loginlink);
        pref = PreferenceManager.getDefaultSharedPreferences(this);

        login.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(SignUp.this, MainActivity.class);
                startActivity(i);
            }
        });

        db = openOrCreateDatabase("LoginDB", MODE_PRIVATE, null);
        String stmt = "Create table if not exists LoginTBL (username varchar(30), password varchar(30));";
        db.execSQL(stmt);
    }


    public void signUp(View v){
        String insertSQL = "Insert into LoginTBL Values(?,?);";

        // Compile the statement
        SQLiteStatement stmt = db.compileStatement(insertSQL);

        // Bind user input to placeholders safely (1- indexed0
        stmt.bindString(1, username.getText().toString());
        stmt.bindString(2,password.getText().toString());

        stmt.executeInsert();
        SharedPreferences.Editor edit = pref.edit();
        edit.putString("username", username.getText().toString());
        edit.putString("password", password.getText().toString());
        edit.apply();

        ClearText();
        showMessage("Thanks for signing up.", "You can now log in with your created username and password");
    }

    public void showMessage(String title, String message){
        AlertDialog.Builder mess = new AlertDialog.Builder(this);
        mess.setCancelable(false);
        mess.setTitle(title);
        mess.setMessage(message);
        mess.setPositiveButton("Ok", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {

                Intent i = new Intent(SignUp.this, MainActivity.class);
                startActivity(i);
            }
        });
        mess.show();
    }

    public void ClearText(){
        username.setText("");
        password.setText("");
    }
}