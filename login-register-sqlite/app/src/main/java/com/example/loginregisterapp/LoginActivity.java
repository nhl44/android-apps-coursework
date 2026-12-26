package com.example.loginregisterapp;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.textfield.TextInputEditText;

public class LoginActivity extends AppCompatActivity {

    TextInputEditText etLoginUsername, etLoginPassword;
    Button btnLogin;
    TextView tvRegister;

    // 1. Declare DatabaseHelper instead of SharedPreferences
    DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        // 2. Initialize the Database
        db = new DatabaseHelper(this);

        etLoginUsername = findViewById(R.id.etLoginUsername);
        etLoginPassword = findViewById(R.id.etLoginPassword);
        btnLogin = findViewById(R.id.btnLogin);
        tvRegister = findViewById(R.id.tvRegister);

        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Get user inputs and TRIM spaces
                String username = etLoginUsername.getText().toString().trim();
                String password = etLoginPassword.getText().toString().trim();

                if (username.isEmpty() || password.isEmpty()) {
                    Toast.makeText(LoginActivity.this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                }
                else {
                    // 3. Check Credentials using DatabaseHelper
                    Boolean checkuserpass = db.checkLogin(username, password);

                    if (checkuserpass) {
                        Toast.makeText(LoginActivity.this, "Sign in successful!", Toast.LENGTH_SHORT).show();

                        // 1. Fetch User Details from Database
                        Cursor cursor = db.getUserDetails(username);

                        if(cursor.getCount() > 0) {
                            cursor.moveToFirst();
                            // Based on table columns: 0=ID, 1=NAME, 2=USERNAME, 3=PASSWORD, 4=GENDER, 5=YEAR
                            String name = cursor.getString(1);   // Column 1 is NAME
                            String gender = cursor.getString(4); // Column 4 is GENDER
                            String year = cursor.getString(5);   // Column 5 is YEAR

                            // 2. Send Data to WelcomeActivity
                            Intent intent = new Intent(LoginActivity.this, WelcomeActivity.class);
                            intent.putExtra("NAME", name);
                            intent.putExtra("SEX", gender); // Make sure your WelcomeActivity expects "SEX" or "GENDER"
                            intent.putExtra("BIRTH_YEAR", Integer.parseInt(year)); // Converting String to Int if needed
                            startActivity(intent);
                            finish();
                        }
                    } else {
                        Toast.makeText(LoginActivity.this, "Invalid Username or Password", Toast.LENGTH_SHORT).show();
                    }
                }
            }
        });

        tvRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Go to RegisterActivity
                Intent intent = new Intent(LoginActivity.this, RegisterActivity.class);
                startActivity(intent);
            }
        });
    }
}