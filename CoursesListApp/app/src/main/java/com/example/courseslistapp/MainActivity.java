package com.example.courseslistapp;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.GridLayoutManager;

import com.example.courseslistapp.databinding.ActivityMainBinding;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    public static ActivityMainBinding mainBinding;

    private ArrayList<String> categoryList = new ArrayList<>();
    private ArrayList<Integer> imageList = new ArrayList<>();
    private ArrayList<Integer> countList = new ArrayList<>();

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

        categoryList.add("Architecture");
        categoryList.add("Programming");
        categoryList.add("Design");
        categoryList.add("Mathematics");
        categoryList.add("Science");
        categoryList.add("Photography");
        categoryList.add("Business");
        categoryList.add("Engineering");
        categoryList.add("Art");
        categoryList.add("Languages");
        categoryList.add("History");
        categoryList.add("Music");
        categoryList.add("Technology");
        categoryList.add("Literature");

        imageList.add(R.drawable.course_1);
        imageList.add(R.drawable.course_2);
        imageList.add(R.drawable.course_3);
        imageList.add(R.drawable.course_4);
        imageList.add(R.drawable.course_5);
        imageList.add(R.drawable.course_6);
        imageList.add(R.drawable.course_7);
        imageList.add(R.drawable.course_8);
        imageList.add(R.drawable.course_9);
        imageList.add(R.drawable.course_10);
        imageList.add(R.drawable.course_11);
        imageList.add(R.drawable.course_12);
        imageList.add(R.drawable.course_13);
        imageList.add(R.drawable.course_14);

        countList.add(58);
        countList.add(42);
        countList.add(35);
        countList.add(26);
        countList.add(31);
        countList.add(18);
        countList.add(24);
        countList.add(47);
        countList.add(22);
        countList.add(30);
        countList.add(16);
        countList.add(20);
        countList.add(39);
        countList.add(28);

        CategoryAdapter adapter = new CategoryAdapter(
                this, categoryList, imageList, countList);

        mainBinding.recyclerView.setAdapter(adapter);
        mainBinding.recyclerView.setLayoutManager(new GridLayoutManager(this, 2));
    }
}
