package com.example.weightconverterapp;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText editTextFromValue;
    private Spinner spinnerFromUnit, spinnerToUnit;
    private Button buttonConvert, buttonClear;
    private TextView textViewResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 1. Initialize Views
        editTextFromValue = findViewById(R.id.editTextFromValue);
        spinnerFromUnit = findViewById(R.id.spinnerFromUnit);
        spinnerToUnit = findViewById(R.id.spinnerToUnit);
        buttonConvert = findViewById(R.id.buttonConvert);
        buttonClear = findViewById(R.id.buttonClear);
        textViewResult = findViewById(R.id.textViewResult);

        // 2. Setup Spinner Items
        String[] units = {
                "Kilograms (kg)",
                "Pounds (lbs)",
                "Stone (st)",
                "Grams (g)",
                "Ounces (oz)",
                "Milligrams (mg)",
                "Tonnes (t)"
        };

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, units);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);

        spinnerFromUnit.setAdapter(adapter);
        spinnerToUnit.setAdapter(adapter);

        // 3. Convert Button Logic
        buttonConvert.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String input = editTextFromValue.getText().toString();

                // Validation: Check if empty to prevent crash
                if (TextUtils.isEmpty(input)) {
                    editTextFromValue.setError("Please enter a value");
                    return;
                }

                try {
                    double inputWeight = Double.parseDouble(input);
                    String fromUnit = spinnerFromUnit.getSelectedItem().toString();
                    String toUnit = spinnerToUnit.getSelectedItem().toString();

                    double result = calculateWeight(inputWeight, fromUnit, toUnit);

                    // Display Result (formatted to 4 decimals max)
                    textViewResult.setText(String.format("%.4f", result));

                } catch (NumberFormatException e) {
                    editTextFromValue.setError("Invalid number");
                }
            }
        });

        // 4. Clear Button Logic
        buttonClear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                editTextFromValue.setText("");
                textViewResult.setText("0.00");
                spinnerFromUnit.setSelection(0); // Reset to first item
                spinnerToUnit.setSelection(0);
            }
        });
    }

    // Helper Method to handle all math logic
    private double calculateWeight(double weight, String from, String to) {
        // Step 1: Convert everything to a base unit (Kilograms)
        double weightInKg = 0;

        if (from.contains("Kilograms")) weightInKg = weight;
        else if (from.contains("Pounds")) weightInKg = weight * 0.453592;
        else if (from.contains("Stone")) weightInKg = weight * 6.35029;
        else if (from.contains("Grams")) weightInKg = weight / 1000;
        else if (from.contains("Ounces")) weightInKg = weight * 0.0283495;
        else if (from.contains("Milligrams")) weightInKg = weight / 1000000;
        else if (from.contains("Tonnes")) weightInKg = weight * 1000;

        // Step 2: Convert from Kilograms to the Target unit
        double finalResult = 0;

        if (to.contains("Kilograms")) finalResult = weightInKg;
        else if (to.contains("Pounds")) finalResult = weightInKg * 2.20462;
        else if (to.contains("Stone")) finalResult = weightInKg * 0.157473;
        else if (to.contains("Grams")) finalResult = weightInKg * 1000;
        else if (to.contains("Ounces")) finalResult = weightInKg * 35.274;
        else if (to.contains("Milligrams")) finalResult = weightInKg * 1000000;
        else if (to.contains("Tonnes")) finalResult = weightInKg / 1000;

        return finalResult;
    }
}