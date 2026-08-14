package com.example.blooddonornetwork.utils;

import android.content.Context;
import android.net.Uri;

import androidx.annotation.NonNull;

import java.io.IOException;
import java.io.InputStream;

import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

public class SupabaseHelper {
    public static void uploadImage(Context context, Uri imageUri, UploadCallback uploadcallback) {
        try {

            InputStream inputStream = context.getContentResolver().openInputStream(imageUri);

            byte[] bytes = new byte[inputStream.available()];

            inputStream.read(bytes);
            inputStream.close();
            String fileName = "profile_" + System.currentTimeMillis() + ".jpg";

            RequestBody fileBody = RequestBody.create(bytes, MediaType.parse("image/jpeg"));

            MultipartBody requestBody=new MultipartBody.Builder().setType(MultipartBody.FORM)
                    .addFormDataPart("file",fileName,fileBody).build();

            OkHttpClient client=new OkHttpClient();
            Request request = new Request.Builder().url(Constants.SUPABASE_URL
                    + "/storage/v1/object/" + Constants.BUCKET_NAME
                    + "/" + fileName)
                    .addHeader("apikey", Constants.API_KEY)
                    .addHeader("Authorization", "Bearer " + Constants.API_KEY)
                    .post(requestBody)
                    .build();
            client.newCall(request).enqueue(new Callback() {
                @Override
                public void onFailure(@NonNull Call call, @NonNull IOException e) {
                    uploadcallback.onFaliure(e.getMessage());
                }

                @Override
                public void onResponse(@NonNull Call call, @NonNull Response response) throws IOException {
                    if(response.isSuccessful())
                    {
                        String imageUrl = Constants.SUPABASE_URL
                                + "/storage/v1/object/public/"
                                + Constants.BUCKET_NAME
                                + "/"
                                + fileName;
                        uploadcallback.onSuccess(imageUrl);
                    }
                    else {
                        uploadcallback.onFaliure("Upload Failed"+response.code()+""+response.message());
                    }
                    response.close();
                }
            });
        }
        catch (Exception e) {
           uploadcallback.onFaliure(e.getMessage());

        }
    }
}
