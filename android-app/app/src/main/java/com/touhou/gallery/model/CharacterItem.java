package com.touhou.gallery.model;

public class CharacterItem {
    private long id;
    private String name;
    private String title;
    private String description;
    private String imageUrl;
    private String audioUrl;
    private boolean favorite;

    public long getId() { return id; }
    public String getName() { return name; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getImageUrl() { return imageUrl; }
    public String getAudioUrl() { return audioUrl; }
    public boolean isFavorite() { return favorite; }
    public void setFavorite(boolean favorite) { this.favorite = favorite; }
}

