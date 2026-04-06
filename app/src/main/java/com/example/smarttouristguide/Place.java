package com.example.smarttouristguide;

public class Place {
    String name, description;
    int image;
    double latitude, longitude;

    public Place(String name, String description, int image, double lat, double lng) {
        this.name = name;
        this.description = description;
        this.image = image;
        this.latitude = lat;
        this.longitude = lng;
    }
}
