package com.example.affirmationsapp;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.affirmationsapp.databinding.ItemAffirmationBinding;

import java.util.ArrayList;

public class AffirmationAdapter extends RecyclerView.Adapter<AffirmationAdapter.AffirmationViewHolder> {

    private Context context;
    private ArrayList<String> affirmationList;
    private ArrayList<Integer> imageList;

    public AffirmationAdapter(Context context, ArrayList<String> affirmationList, ArrayList<Integer> imageList) {
        this.context = context;
        this.affirmationList = affirmationList;
        this.imageList = imageList;
    }

    @NonNull
    @Override
    public AffirmationViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        ItemAffirmationBinding itemBinding = ItemAffirmationBinding
                .inflate(LayoutInflater.from(context), parent, false);

        return new AffirmationViewHolder(itemBinding);
    }

    @Override
    public void onBindViewHolder(@NonNull AffirmationViewHolder holder, int position) {

        String affirmation = affirmationList.get(position);
        int image = imageList.get(position);

        holder.itemBinding.affirmationText.setText(affirmation);
        holder.itemBinding.affirmationImage.setImageResource(image);
        holder.itemBinding.affirmationImage.setContentDescription(affirmation);
    }

    @Override
    public int getItemCount() {
        return affirmationList.size();
    }

    public static class AffirmationViewHolder extends RecyclerView.ViewHolder {

        private final ItemAffirmationBinding itemBinding;

        public AffirmationViewHolder(ItemAffirmationBinding itemBinding) {
            super(itemBinding.getRoot());
            this.itemBinding = itemBinding;
        }
    }
}
