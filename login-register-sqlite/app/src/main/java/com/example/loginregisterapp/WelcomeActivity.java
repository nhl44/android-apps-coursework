package com.example.loginregisterapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Calendar;

public class WelcomeActivity extends AppCompatActivity {

    TextView tvWelcomeName, tvSex, tvAge;
    Button btnLogout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_welcome);

        tvWelcomeName = findViewById(R.id.tvWelcomeName);
        tvSex = findViewById(R.id.tvSex);
        tvAge = findViewById(R.id.tvAge);
        btnLogout = findViewById(R.id.btnLogout);

        // Get the Intent that started this activity
        Intent intent = getIntent();

        // Retrieve data from the Intent
        String name = intent.getStringExtra("NAME");
        String sex = intent.getStringExtra("SEX");
        int birthYear = intent.getIntExtra("BIRTH_YEAR", 1900); // 1900 is a default value

        // Calculate age
        int currentYear = Calendar.getInstance().get(Calendar.YEAR);
        int age = currentYear - birthYear;

        // Set the data to the TextViews
        tvWelcomeName.setText("Welcome, \n" + name);
        tvSex.setText(sex);
        tvAge.setText(String.valueOf(age));

        // Logout button
        btnLogout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(WelcomeActivity.this, LoginActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                startActivity(intent);
                finish(); // Close WelcomeActivity
            }
        });
    }
}