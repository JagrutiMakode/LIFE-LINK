package com.example.blooddonornetwork.utils;

public interface UploadCallback {
    void onSuccess(String imageUrl);
    void onFaliure(String error);

}
