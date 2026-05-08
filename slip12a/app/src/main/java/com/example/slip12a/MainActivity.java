package com.example.slip12a;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.ToggleButton;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ImageView bulbImage = findViewById(R.id.bulbImage);
        ToggleButton toggleButton = findViewById(R.id.toggleButton);

        toggleButton.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                // When button is ON
                bulbImage.setImageResource(R.drawable.bulb_on);
            } else {
                // When button is OFF
                bulbImage.setImageResource(R.drawable.bulb_off);
            }
        });
    }
}
