package com.example.loginregisterapp;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.textfield.TextInputEditText;
import java.util.ArrayList;
import java.util.Calendar;

public class RegisterActivity extends AppCompatActivity {

    TextInputEditText etName, etUsername, etPassword, etRePassword;
    RadioGroup rgSex;
    RadioButton rbMale, rbFemale;
    Spinner spinnerYear;
    Button btnClear, btnRegister, btnGoBack;

    // Call the DatabaseHelper
    DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        // Initialize Database
        db = new DatabaseHelper(this);

        etName = findViewById(R.id.etName);
        etUsername = findViewById(R.id.etUsername);
        etPassword = findViewById(R.id.etPassword);
        etRePassword = findViewById(R.id.etRePassword);
        rgSex = findViewById(R.id.rgSex);
        rbMale = findViewById(R.id.rbMale);
        rbFemale = findViewById(R.id.rbFemale);
        spinnerYear = findViewById(R.id.spinnerYear);
        btnClear = findViewById(R.id.btnClear);
        btnRegister = findViewById(R.id.btnRegister);
        btnGoBack = findViewById(R.id.btnGoBack);

        // --- Populate Spinner ---
        ArrayList<String> years = new ArrayList<>();
        int currentYear = Calendar.getInstance().get(Calendar.YEAR);
        for (int i = 1970; i <= currentYear; i++) {
            years.add(Integer.toString(i));
        }
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, years);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerYear.setAdapter(adapter);

        //  REGISTER BUTTON LOGIC
        btnRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String name = etName.getText().toString();
                String user = etUsername.getText().toString().trim();
                String pass = etPassword.getText().toString().trim();
                String repass = etRePassword.getText().toString().trim();
                String year = spinnerYear.getSelectedItem().toString();


                // Get Gender
                int selectedId = rgSex.getCheckedRadioButtonId();
                String gender = (selectedId == R.id.rbMale) ? "Male" : "Female";

                // VALIDATION 1: Empty Fields
                if(name.equals("") || user.equals("") || pass.equals("") || repass.equals("")) {
                    Toast.makeText(RegisterActivity.this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                }
                // VALIDATION 2: Passwords Match
                else if (!pass.equals(repass)) {
                    Toast.makeText(RegisterActivity.this, "Passwords do not match", Toast.LENGTH_SHORT).show();
                }
                else {
                    // Check if user already exists in SQLite
                    Boolean checkUser = db.checkUsername(user);
                    if (!checkUser) {
                        // If false, insert data
                        Boolean insert = db.insertData(name, user, pass, gender, year);
                        if(insert) {
                            Toast.makeText(RegisterActivity.this, "Registered Successfully", Toast.LENGTH_SHORT).show();
                            finish(); // Close activity
                        } else {
                            Toast.makeText(RegisterActivity.this, "Registration Failed", Toast.LENGTH_SHORT).show();
                        }
                    } else {
                        // If checkUser is true, block registration
                        Toast.makeText(RegisterActivity.this, "User already exists! Please Sign In", Toast.LENGTH_SHORT).show();
                    }
                }
            }
        });

        // Go Back Logic
        btnGoBack.setOnClickListener(v -> finish());

        // Clear Logic
        btnClear.setOnClickListener(v -> {
            etName.setText("");
            etUsername.setText("");
            etPassword.setText("");
            etRePassword.setText("");
        });
    }
}