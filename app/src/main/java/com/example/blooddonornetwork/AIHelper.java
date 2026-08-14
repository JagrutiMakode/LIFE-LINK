package com.example.blooddonornetwork;

import com.google.common.util.concurrent.ListenableFuture;
import com.google.firebase.ai.FirebaseAI;
import com.google.firebase.ai.GenerativeModel;
import com.google.firebase.ai.java.GenerativeModelFutures;
import com.google.firebase.ai.type.Content;
import com.google.firebase.ai.type.GenerateContentResponse;

public class AIHelper {

    private static final String MODEL_NAME = "gemini-3.6-flash";

    public static GenerativeModel getModel() {

        return FirebaseAI.getInstance()
                .generativeModel(MODEL_NAME);
    }

    public static ListenableFuture<GenerateContentResponse> askAI(
            String question) {

        Content content = new Content.Builder()
                .addText(question)
                .build();

        GenerativeModelFutures model =
                GenerativeModelFutures.from(getModel());

        return model.generateContent(content);
    }
}