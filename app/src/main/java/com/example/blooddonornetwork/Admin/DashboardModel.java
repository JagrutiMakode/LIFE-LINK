package com.example.blooddonornetwork.Admin;

public class DashboardModel {
    private int image;
    private String title;

    public DashboardModel(int image, String title) {
        this.image = image;
        this.title = title;
    }
    public int getImage() {
        return image;
    }

    public String getTitle() {
        return title;
    }
}
