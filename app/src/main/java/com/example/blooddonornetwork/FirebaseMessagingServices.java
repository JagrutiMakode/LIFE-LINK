package com.example.blooddonornetwork;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.os.Build;

import androidx.annotation.NonNull;
import androidx.core.app.NotificationCompat;

import com.google.firebase.messaging.FirebaseMessagingService;
import com.google.firebase.messaging.RemoteMessage;

public class FirebaseMessagingServices extends FirebaseMessagingService {
    @Override
    public void onMessageReceived(@NonNull RemoteMessage message) {
        super.onMessageReceived(message);

        String title="";
        String body="";
        if (message.getNotification()!=null){
            title=message.getNotification().getTitle();
            body=message.getNotification().getBody();

        }
        NotificationManager manager=(NotificationManager)getSystemService(NOTIFICATION_SERVICE);
        String CHANNEL_ID="blood_channel";

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O)
        {
            NotificationChannel channel =
                    new NotificationChannel(
                            CHANNEL_ID,
                            "Music Notification",
                            NotificationManager.IMPORTANCE_HIGH);
            manager.createNotificationChannel(channel);

        }
        NotificationCompat.Builder builder=new NotificationCompat.Builder(this,CHANNEL_ID)
        .setPriority(NotificationCompat.PRIORITY_HIGH)
                .setSmallIcon(R.drawable.bloodlogo)
                .setContentTitle(title)
                .setContentText(body)
                .setAutoCancel(true);
        manager.notify(100,builder.build());

    }
}
