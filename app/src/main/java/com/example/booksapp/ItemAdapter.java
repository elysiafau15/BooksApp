package com.example.booksapp;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;

import java.util.ArrayList;

public class ItemAdapter extends RecyclerView.Adapter<ItemAdapter.ViewHolder> {

    Context context;
    ArrayList<ItemData> values;
    LayoutInflater inflater;

    public ItemAdapter(Context context, ArrayList<ItemData> values) {
        this.context = context;
        this.values = values;
        inflater = LayoutInflater.from(context);
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = inflater.inflate(R.layout.item_list, parent, false);

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {

        ItemData data = values.get(position);

        holder.titleText.setText(data.itemTitle);
        holder.authorText.setText(data.itemAuthor);
        holder.yearText.setText("📅 " + data.itemYear);
        holder.publisherText.setText("🏢 " + data.itemPublisher);

        Glide.with(context)
                .load(data.itemImage)
                .placeholder(R.drawable.ic_launcher_foreground)
                .into(holder.imgCover);

    }

    @Override
    public int getItemCount() {
        return values.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {

        ImageView imgCover;
        TextView titleText, authorText, yearText, publisherText;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            imgCover = itemView.findViewById(R.id.imgCover);
            titleText = itemView.findViewById(R.id.text1);
            authorText = itemView.findViewById(R.id.text2);
            yearText = itemView.findViewById(R.id.textYear);
            publisherText = itemView.findViewById(R.id.textPublisher);

        }
    }
}