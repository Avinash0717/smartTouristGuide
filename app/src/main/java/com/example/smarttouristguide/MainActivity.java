package com.example.smarttouristguide;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    PlaceAdapter adapter;
    ArrayList<Place> places;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.recyclerView);

        places = new ArrayList<>();

        // Sample Data (Bhopal)
        places.add(new Place("Taj-ul-Masajid", "Huge mosque", R.drawable.mosque, 23.2599, 77.4126));
        places.add(new Place("Upper Lake", "Sunset view", R.drawable.lake, 23.2380, 77.3791));
        places.add(new Place("Van Vihar", "Wildlife park", R.drawable.park, 23.2250, 77.3920));

        adapter = new PlaceAdapter(this, places);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);
    }
}