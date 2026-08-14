package com.example.blooddonornetwork;

public class VideoModel {

    private int thumbnail;
    private String title;
    private String duration;
    private int video;

    public VideoModel(int thumbnail, String title, String duration, int video) {
        this.thumbnail = thumbnail;
        this.title = title;
        this.duration = duration;
        this.video = video;
    }
    public int getThumbnail() {
        return thumbnail;
    }

    public String getTitle() {
        return title;
    }

    public String getDuration() {
        return duration;
    }

    public int getVideo() {
        return video;
    }
}