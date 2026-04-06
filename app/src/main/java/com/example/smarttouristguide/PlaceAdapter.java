package com.example.smarttouristguide;

import android.widget.Toast;
import android.content.Intent;
import android.net.Uri;
import android.widget.ImageButton;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.ImageView;

import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class PlaceAdapter extends RecyclerView.Adapter<PlaceAdapter.ViewHolder> {

    Context context;
    ArrayList<Place> list;

    public PlaceAdapter(Context context, ArrayList<Place> list) {
        this.context = context;
        this.list = list;
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView name, desc;
        ImageButton btnMap, btnFav;
        ImageView placeImage;   // ✅ ADD THIS

        public ViewHolder(View itemView) {
            super(itemView);
            name = itemView.findViewById(R.id.placeName);
            desc = itemView.findViewById(R.id.placeDesc);
            btnMap = itemView.findViewById(R.id.btnMap);
            btnFav = itemView.findViewById(R.id.btnFav);
            placeImage = itemView.findViewById(R.id.placeImage); // ✅ ADD
        }
    }



    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_place, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        Place p = list.get(position);

        holder.name.setText(p.name);
        holder.desc.setText(p.description);
        holder.placeImage.setImageResource(p.image); // ⭐ THIS FIXES YOUR ISSUE

        holder.itemView.setOnClickListener(v -> {
            Toast.makeText(context, "Opening " + p.name, Toast.LENGTH_SHORT).show();
        });

        holder.btnMap.setOnClickListener(v -> {
            Uri uri = Uri.parse("geo:" + p.latitude + "," + p.longitude);
            Intent intent = new Intent(Intent.ACTION_VIEW, uri);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            context.startActivity(intent);
        });

        holder.btnFav.setOnClickListener(v -> {
            holder.btnFav.setImageResource(android.R.drawable.btn_star_big_on);
        });
    }

    @Override
    public int getItemCount() {
        return list.size();
    }
}