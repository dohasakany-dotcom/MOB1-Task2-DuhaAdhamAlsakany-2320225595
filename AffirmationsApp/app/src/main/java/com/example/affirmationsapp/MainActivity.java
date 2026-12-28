package com.example.affirmationsapp;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.affirmationsapp.databinding.ActivityMainBinding;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    public static ActivityMainBinding mainBinding;

    private ArrayList<String> affirmationList = new ArrayList<>();
    private ArrayList<Integer> imageList = new ArrayList<>();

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

        affirmationList.add("Every day is a new opportunity to grow.");
        affirmationList.add("You are capable of achieving great things.");
        affirmationList.add("Believe in yourself and keep moving forward.");
        affirmationList.add("You are stronger than you think.");
        affirmationList.add("Small steps lead to big achievements.");

        imageList.add(R.drawable.nature);
        imageList.add(R.drawable.flowers);
        imageList.add(R.drawable.sky);
        imageList.add(R.drawable.nature);
        imageList.add(R.drawable.flowers);

        AffirmationAdapter adapter = new AffirmationAdapter(this, affirmationList, imageList);

        mainBinding.recyclerView.setAdapter(adapter);
        mainBinding.recyclerView.setLayoutManager(new LinearLayoutManager(this));
    }
}
