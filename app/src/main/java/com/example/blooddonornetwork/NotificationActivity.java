package com.example.blooddonornetwork;

import android.Manifest;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.firebase.messaging.FirebaseMessaging;

public class NotificationActivity extends AppCompatActivity {

    TextView tvToken;
    Button btnSendNotification, btngetToken, btnCopyToken;
    String token="";
    String CHANNEL_ID="blood_channel";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_notification);

        tvToken=findViewById(R.id.txtToken);
        btnSendNotification=findViewById(R.id.btnNotification);
        btnCopyToken=findViewById(R.id.btnCopyToken);
        btngetToken=findViewById(R.id.btnGetToken);

        btnSendNotification.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                btnSendNotification();
            }
        });
        btngetToken.setOnClickListener(v -> {

            FirebaseMessaging.getInstance().getToken()
                    .addOnCompleteListener(task -> {

                        if(task.isSuccessful()){

                            token = task.getResult();
                            tvToken.setText(token);

                        }else{
                            Toast.makeText(this,"Unable to get token",
                                    Toast.LENGTH_SHORT).show();
                        }
                    });
        });
        btnCopyToken.setOnClickListener(v -> {

            ClipboardManager clipboard =
                    (ClipboardManager)getSystemService(CLIPBOARD_SERVICE);
            ClipData clip = ClipData.newPlainText("FCM Token", token);
            clipboard.setPrimaryClip(clip);

            Toast.makeText(this,"Token Copied",Toast.LENGTH_SHORT).show();
        });

        createNotificationChannel();
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {

            if (ActivityCompat.checkSelfPermission(this,
                    Manifest.permission.POST_NOTIFICATIONS)
                    != PackageManager.PERMISSION_GRANTED) {

                ActivityCompat.requestPermissions(this,
                        new String[]{Manifest.permission.POST_NOTIFICATIONS},
                        101);
            }
        }


    }

    private void createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {

            NotificationChannel channel =
                    new NotificationChannel(
                            CHANNEL_ID,
                            "Music Notification",
                            NotificationManager.IMPORTANCE_HIGH);

            channel.setDescription("Notification Channel");
            NotificationManager manager = getSystemService(NotificationManager.class);
            manager.createNotificationChannel(channel);
        }

    }

    private void btnSendNotification() {
        Intent i=new Intent(this, HomeActivity.class);
        PendingIntent pendingIntent=PendingIntent.getActivity(this,0,i,PendingIntent.FLAG_UPDATE_CURRENT |PendingIntent.FLAG_IMMUTABLE);
        NotificationCompat.Builder builder=new NotificationCompat.Builder(this,CHANNEL_ID)
                .setSmallIcon(R.drawable.bloodlogo)
                .setContentTitle("Welcome To Link_Life")
                .setContentText("HAVE A GOOD DAY")
                .setPriority(NotificationCompat.PRIORITY_HIGH)
                .setAutoCancel(true)
                .setContentIntent(pendingIntent);

        NotificationManagerCompat manager=NotificationManagerCompat.from(this);
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS)!= PackageManager.PERMISSION_GRANTED)
        {
            return;
        }
        manager.notify(101,builder.build());
    }
}