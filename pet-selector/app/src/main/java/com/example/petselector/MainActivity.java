package com.example.petselector;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    // 1. Declare the views
    private LinearLayout mainView;
    private ImageView imageView;
    private Button btnRed, btnGreen, btnBlue, btnYellow;
    private Button btnCat, btnDog, btnBird, btnFish;
    private Button btnReset;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 2. Initialize the views (link variables to XML IDs)
        mainView = findViewById(R.id.main_view);
        imageView = findViewById(R.id.imageView);

        btnRed = findViewById(R.id.btn_red);
        btnGreen = findViewById(R.id.btn_green);
        btnBlue = findViewById(R.id.btn_blue);
        btnYellow = findViewById(R.id.btn_yellow);

        btnCat = findViewById(R.id.btn_cat);
        btnDog = findViewById(R.id.btn_dog);
        btnBird = findViewById(R.id.btn_bird);
        btnFish = findViewById(R.id.btn_fish);

        btnReset = findViewById(R.id.btn_reset);

        // 3. Set OnClickListeners for Color Buttons
        // We use Color.parseColor to match the exact HEX codes used in your XML
        btnRed.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mainView.setBackgroundColor(Color.parseColor("#F44336"));
            }
        });

        btnGreen.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mainView.setBackgroundColor(Color.parseColor("#4CAF50"));
            }
        });

        btnBlue.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mainView.setBackgroundColor(Color.parseColor("#2196F3"));
            }
        });

        btnYellow.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mainView.setBackgroundColor(Color.parseColor("#FFEB3B"));
            }
        });

        // 4. Set OnClickListeners for Pet Buttons
        btnCat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                imageView.setImageResource(R.drawable.cat);
            }
        });

        btnDog.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                imageView.setImageResource(R.drawable.dog);
            }
        });

        btnBird.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                imageView.setImageResource(R.drawable.bird);
            }
        });

        btnFish.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                imageView.setImageResource(R.drawable.fish);
            }
        });

        // 5. Set OnClickListener for Reset Button
        btnReset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Reset background to White
                mainView.setBackgroundColor(Color.WHITE);

                // Set to a custom image you added (make sure R.drawable.question exists)
                // imageView.setImageResource(R.drawable.question_mark);

                // OR use this built-in Android system icon temporarily:
                imageView.setImageResource(android.R.drawable.ic_menu_help);
            }
        });
    }
}