package com.example.courseslistapp;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.courseslistapp.databinding.ItemCategoryBinding;

import java.util.ArrayList;

public class CategoryAdapter extends RecyclerView.Adapter<CategoryAdapter.CategoryViewHolder> {

    private Context context;
    private ArrayList<String> categoryList;
    private ArrayList<Integer> imageList;
    private ArrayList<Integer> countList;

    public CategoryAdapter(Context context, ArrayList<String> categoryList,
                           ArrayList<Integer> imageList, ArrayList<Integer> countList) {

        this.context = context;
        this.categoryList = categoryList;
        this.imageList = imageList;
        this.countList = countList;
    }

    @NonNull
    @Override
    public CategoryViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        ItemCategoryBinding binding = ItemCategoryBinding.inflate(
                LayoutInflater.from(context), parent, false);

        return new CategoryViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull CategoryViewHolder holder, int position) {

        holder.binding.categoryName.setText(categoryList.get(position));
        holder.binding.categoryImage.setImageResource(imageList.get(position));
        holder.binding.courseCount.setText(countList.get(position) + " Lessons");
    }

    @Override
    public int getItemCount() {
        return categoryList.size();
    }

    public class CategoryViewHolder extends RecyclerView.ViewHolder {

        ItemCategoryBinding binding;

        public CategoryViewHolder(ItemCategoryBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }
}