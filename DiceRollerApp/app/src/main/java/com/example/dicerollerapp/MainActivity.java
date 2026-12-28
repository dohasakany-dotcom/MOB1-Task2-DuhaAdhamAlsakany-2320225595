package com.example.dicerollerapp;

import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.dicerollerapp.databinding.ActivityMainBinding;

import java.util.Random;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {

    public static ActivityMainBinding mainBinding;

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

        mainBinding.rollButton.setOnClickListener(this);
    }

    @Override
    public void onClick(View view) {
        int id = view.getId();

        if (id == R.id.rollButton) {
            rollDice();
        }
    }

    void rollDice() {
        Random random = new Random();
        int randomNumber = random.nextInt(6) + 1;

        switch (randomNumber) {
            case 1:
                mainBinding.diceImage.setImageResource(R.drawable.dice_1);
                break;

            case 2:
                mainBinding.diceImage.setImageResource(R.drawable.dice_2);
                break;

            case 3:
                mainBinding.diceImage.setImageResource(R.drawable.dice_3);
                break;

            case 4:
                mainBinding.diceImage.setImageResource(R.drawable.dice_4);
                break;

            case 5:
                mainBinding.diceImage.setImageResource(R.drawable.dice_5);
                break;

            case 6:
                mainBinding.diceImage.setImageResource(R.drawable.dice_6);
                break;
        }
    }
}
