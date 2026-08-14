package com.example.blooddonornetwork;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.speech.RecognizerIntent;
import android.speech.tts.TextToSpeech;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import java.util.ArrayList;
import java.util.Locale;

public class AIAssistantActivity extends AppCompatActivity {

    private static final int REQUEST_AUDIO = 101;
    private static final int REQUEST_VOICE = 102;

    private TextView btnMic;
    private TextView txtListening;
    private LinearLayout chatContainer;

    private TextToSpeech textToSpeech;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_aiassistant);

        btnMic = findViewById(R.id.btnMic);
        txtListening = findViewById(R.id.txtListening);
        chatContainer = findViewById(R.id.chatContainer);


        textToSpeech = new TextToSpeech(this, status -> {

            if (status == TextToSpeech.SUCCESS) {

                int result =
                        textToSpeech.setLanguage(Locale.ENGLISH);

                if (result == TextToSpeech.LANG_MISSING_DATA ||
                        result == TextToSpeech.LANG_NOT_SUPPORTED) {

                    Toast.makeText(
                            this,
                            "English voice is not available",
                            Toast.LENGTH_SHORT
                    ).show();
                }
            }
        });

        // Microphone button
        btnMic.setOnClickListener(v -> startVoiceRecognition());
    }

    // ----------------------------------------------------
    // START VOICE RECOGNITION
    // ----------------------------------------------------

    private void startVoiceRecognition() {

        if (ContextCompat.checkSelfPermission(
                this,
                Manifest.permission.RECORD_AUDIO
        ) != PackageManager.PERMISSION_GRANTED) {

            ActivityCompat.requestPermissions(
                    this,
                    new String[]{Manifest.permission.RECORD_AUDIO},
                    REQUEST_AUDIO
            );

            return;
        }

        openVoiceInput();
    }

    // ----------------------------------------------------
    // OPEN VOICE INPUT
    // ----------------------------------------------------

    private void openVoiceInput() {

        Intent intent =
                new Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH);

        intent.putExtra(
                RecognizerIntent.EXTRA_LANGUAGE_MODEL,
                RecognizerIntent.LANGUAGE_MODEL_FREE_FORM
        );

        intent.putExtra(
                RecognizerIntent.EXTRA_LANGUAGE,
                Locale.getDefault()
        );

        intent.putExtra(
                RecognizerIntent.EXTRA_PROMPT,
                "Speak to LIFE-LINK AI"
        );

        txtListening.setText("Listening...");

        try {

            startActivityForResult(
                    intent,
                    REQUEST_VOICE
            );

        } catch (Exception e) {

            Toast.makeText(
                    this,
                    "Voice recognition is not available",
                    Toast.LENGTH_SHORT
            ).show();

            txtListening.setText(
                    "Tap the microphone to speak"
            );
        }
    }

    // ----------------------------------------------------
    // VOICE RESULT
    // ----------------------------------------------------

    @Override
    protected void onActivityResult(
            int requestCode,
            int resultCode,
            Intent data
    ) {

        super.onActivityResult(
                requestCode,
                resultCode,
                data
        );

        if (requestCode == REQUEST_VOICE &&
                resultCode == RESULT_OK &&
                data != null) {

            ArrayList<String> results =
                    data.getStringArrayListExtra(
                            RecognizerIntent.EXTRA_RESULTS
                    );

            if (results != null &&
                    !results.isEmpty()) {

                String question =
                        results.get(0);

                // Add user message
                addUserMessage(question);

                txtListening.setText(
                        "Processing..."
                );

                // Generate response
                generateSimpleResponse(question);
            }
        }
    }

    // ----------------------------------------------------
    // SIMPLE LIFE-LINK AI RESPONSE
    // ----------------------------------------------------

    private void generateSimpleResponse(
            String question
    ) {

        String q =
                question.toLowerCase(Locale.ROOT);

        String response;

        if (q.contains("hello") ||
                q.contains("hi") ||
                q.contains("hey")) {

            response =
                    "Hello! How can I help you with LIFE-LINK?";

        } else if (q.contains("donor") ||
                q.contains("find blood")) {

            response =
                    "Sure. I can help you find a blood donor.";

        } else if (q.contains("request") ||
                q.contains("need blood")) {

            response =
                    "You can create a blood request from the Request Blood section.";

        } else if (q.contains("emergency")) {

            response =
                    "For an emergency, please open the Emergency section in LIFE-LINK.";

        } else if (q.contains("profile")) {

            response =
                    "You can manage your personal information from the Profile section.";

        } else if (q.contains("blood group") ||
                q.contains("blood type")) {

            response =
                    "LIFE-LINK can help you find donors based on blood group.";

        } else if (q.contains("thank")) {

            response =
                    "You're welcome! I'm always here to help.";

        } else {

            response =
                    "I can help you with donors, blood requests, profiles and emergency features.";
        }

        // Add AI message
        addAIMessage(response);

        txtListening.setText(
                "Tap the microphone to speak"
        );

        // Speak response
        speakResponse(response);
    }

    // ----------------------------------------------------
    // USER CHAT BUBBLE
    // ----------------------------------------------------

    private void addUserMessage(
            String message
    ) {

        TextView textView =
                new TextView(this);

        textView.setText(message);
        textView.setTextColor(Color.WHITE);
        textView.setTextSize(15);
        textView.setPadding(
                16,
                12,
                16,
                12
        );

        GradientDrawable background =
                new GradientDrawable();

        background.setColor(
                Color.rgb(217, 30, 54)
        );

        background.setCornerRadius(30);

        textView.setBackground(background);

        LinearLayout.LayoutParams params =
                new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.WRAP_CONTENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT
                );

        params.gravity = Gravity.END;

        params.setMargins(
                40,
                6,
                0,
                6
        );

        chatContainer.addView(
                textView,
                params
        );
    }

    // ----------------------------------------------------
    // AI CHAT BUBBLE
    // ----------------------------------------------------

    private void addAIMessage(
            String message
    ) {

        TextView textView =
                new TextView(this);

        textView.setText(
                "LIFE-LINK AI\n\n" + message
        );

        textView.setTextColor(Color.WHITE);
        textView.setTextSize(15);

        textView.setPadding(
                16,
                14,
                16,
                14
        );

        GradientDrawable background =
                new GradientDrawable();

        background.setColor(
                Color.rgb(21, 27, 39)
        );

        background.setCornerRadius(24);

        textView.setBackground(background);

        LinearLayout.LayoutParams params =
                new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.WRAP_CONTENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT
                );

        params.gravity = Gravity.START;

        params.setMargins(
                0,
                6,
                40,
                6
        );

        chatContainer.addView(
                textView,
                params
        );
    }

    // ----------------------------------------------------
    // TEXT TO SPEECH
    // ----------------------------------------------------

    private void speakResponse(
            String response
    ) {

        if (textToSpeech != null) {

            textToSpeech.speak(
                    response,
                    TextToSpeech.QUEUE_FLUSH,
                    null,
                    "LIFE_LINK_AI"
            );
        }
    }

    // ----------------------------------------------------
    // CLEANUP
    // ----------------------------------------------------

    @Override
    protected void onDestroy() {

        if (textToSpeech != null) {

            textToSpeech.stop();
            textToSpeech.shutdown();
        }

        super.onDestroy();
    }
}