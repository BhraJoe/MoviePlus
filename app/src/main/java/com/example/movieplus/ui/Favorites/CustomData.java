package com.example.movieplus.ui.Favorites;

public class data {
  String name;
  String description;
  String title;
  String image;
  String url;

    public data(String name, String description, String title, String image, String url) {
        this.name = name;
        this.description = description;
        this.title = title;
        this.image = image;
        this.url = url;
    }

    // Getters and setters
    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public String getTitle() {
        return title;
    }

    public String getImage() {
        return image;
    }

    public String getUrl() {
        return url;
    }


}