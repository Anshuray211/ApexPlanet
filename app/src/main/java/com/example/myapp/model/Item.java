package com.example.myapp.model;

import com.google.gson.annotations.SerializedName;

public class Item {
    @SerializedName("albumId")
    private int albumId;
    @SerializedName("id")
    private int id;
    @SerializedName("title")
    private String title;
    @SerializedName("thumbnailUrl")
    private String imageUrl;

    public int getAlbumId() { return albumId; }
    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getImageUrl() { return imageUrl; }

    public String getDescription() {
        return "Album " + albumId + " • ID " + id;
    }
}
