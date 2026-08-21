package com.example.rgbcolormaker;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    EditText redInput;
    EditText greenInput;
    EditText blueInput;

    Button btnCreateColor;

    View createdColor;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main_rgbmaker);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        redInput = findViewById(R.id.redInput);
        greenInput = findViewById(R.id.greenInput);
        blueInput = findViewById(R.id.blueInput);
        btnCreateColor = findViewById(R.id.btnCreateColor);
        createdColor = findViewById(R.id.createdColor);

        btnCreateColor.setOnClickListener(v -> {
            String red = redInput.getText().toString().trim().toUpperCase();
            String green = greenInput.getText().toString().trim().toUpperCase();
            String blue = blueInput.getText().toString().trim().toUpperCase();

            if (!isValidHex(red) || !isValidHex(green) || !isValidHex(blue)) {
                Toast.makeText(MainActivity.this, "Enter Valid 2-digit Hexadecimal value (00-FF)", Toast.LENGTH_SHORT).show();
                return;
            }

            String colorCode = "#" + red + green + blue;

            try {
                createdColor.setBackgroundColor(Color.parseColor(colorCode));

                Toast.makeText(MainActivity.this, "Color Created" + colorCode, Toast.LENGTH_SHORT).show();
            } catch (Exception e) {
                Toast.makeText(MainActivity.this, "Invalid Color", Toast.LENGTH_SHORT).show();
            }
        });

    }

    private boolean isValidHex(String value) {
        return value.matches("^[0-9A-F]{2}$");
    }
}