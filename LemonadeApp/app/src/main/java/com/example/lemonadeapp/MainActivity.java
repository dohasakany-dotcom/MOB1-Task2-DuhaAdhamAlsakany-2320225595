package com.example.lemonadeapp;

import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.lemonadeapp.databinding.ActivityMainBinding;

import java.util.Random;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {

    public static ActivityMainBinding mainBinding;

    int step = 1;
    int squeezeCount = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);

        mainBinding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(mainBinding.getRoot());

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        mainBinding.lemonImage.setOnClickListener(this);
    }

    @Override
    public void onClick(View view) {

        if (step == 1) {
            selectLemon();

        } else if (step == 2) {
            squeezeLemon();

        } else if (step == 3) {
            drinkLemonade();

        } else if (step == 4) {
            restart();
        }
    }

    void selectLemon() {
        step = 2;

        Random random = new Random();
        squeezeCount = random.nextInt(3) + 2;

        mainBinding.lemonImage.setImageResource(R.drawable.lemon_squeeze);
        mainBinding.instructionText.setText(R.string.tap_squeeze);
    }

    void squeezeLemon() {
        squeezeCount--;

        if (squeezeCount == 0) {
            step = 3;

            mainBinding.lemonImage.setImageResource(R.drawable.lemon_drink);
            mainBinding.instructionText.setText(R.string.tap_drink);
        }
    }

    void drinkLemonade() {
        step = 4;

        mainBinding.lemonImage.setImageResource(R.drawable.lemon_restart);
        mainBinding.instructionText.setText(R.string.tap_restart);
    }

    void restart() {
        step = 1;

        mainBinding.lemonImage.setImageResource(R.drawable.lemon_tree);
        mainBinding.instructionText.setText(R.string.tap_tree);
    }
}
