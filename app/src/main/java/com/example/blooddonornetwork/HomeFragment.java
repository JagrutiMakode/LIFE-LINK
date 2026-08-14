package com.example.blooddonornetwork;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.denzcoskun.imageslider.ImageSlider;
import com.denzcoskun.imageslider.constants.AnimationTypes;
import com.denzcoskun.imageslider.constants.ScaleTypes;
import com.denzcoskun.imageslider.models.SlideModel;

import com.google.firebase.ai.type.GenerateContentResponse;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.FutureCallback;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.MoreExecutors;

import java.util.ArrayList;

public class HomeFragment extends Fragment {

    ImageSlider imageSlider;
    ArrayList<SlideModel> imageList;

    RecyclerView rvDonors;
    ArrayList<DonorModel> donorList;
    DonorAdapter donorAdapter;
    DatabaseReference donorRef;

    CardView cardAwareness;

    @Override
    public View onCreateView(
            LayoutInflater inflater,
            ViewGroup container,
            Bundle savedInstanceState) {

        View view = inflater.inflate(
                R.layout.fragment_home,
                container,
                false
        );

        imageSlider = view.findViewById(R.id.image_slider);
        rvDonors = view.findViewById(R.id.rvDonors);
        cardAwareness = view.findViewById(R.id.cardAwareness);

        View fabAI = view.findViewById(R.id.fabAI);

        fabAI.setOnClickListener(v -> showAIQuestionDialog());

        cardAwareness.setOnClickListener(v -> {

            Intent intent = new Intent(
                    getActivity(),
                    AwarenessActivity.class
            );

            startActivity(intent);
        });

        donorList = new ArrayList<>();

        donorAdapter = new DonorAdapter(donorList);

        rvDonors.setLayoutManager(
                new LinearLayoutManager(getContext())
        );

        rvDonors.setAdapter(donorAdapter);

        donorRef = FirebaseDatabase
                .getInstance()
                .getReference("Donors");

        donorRef.addValueEventListener(
                new ValueEventListener() {

                    @Override
                    public void onDataChange(
                            @NonNull DataSnapshot snapshot) {

                        donorList.clear();

                        for (DataSnapshot dataSnapshot :
                                snapshot.getChildren()) {

                            DonorModel donor =
                                    dataSnapshot.getValue(
                                            DonorModel.class
                                    );

                            if (donor != null) {
                                donorList.add(donor);
                            }
                        }

                        donorAdapter.updateList(donorList);

                        if (getContext() != null) {
                            Toast.makeText(
                                    getContext(),
                                    "Donors: " + donorList.size(),
                                    Toast.LENGTH_SHORT
                            ).show();
                        }
                    }

                    @Override
                    public void onCancelled(
                            @NonNull DatabaseError error) {

                        if (getContext() != null) {
                            Toast.makeText(
                                    getContext(),
                                    error.getMessage(),
                                    Toast.LENGTH_SHORT
                            ).show();
                        }
                    }
                }
        );

        imageList = new ArrayList<>();

        imageList.add(
                new SlideModel(
                        R.drawable.simg1,
                        ScaleTypes.CENTER_CROP
                )
        );

        imageList.add(
                new SlideModel(
                        R.drawable.simg2,
                        ScaleTypes.CENTER_CROP
                )
        );

        imageList.add(
                new SlideModel(
                        R.drawable.simg3,
                        ScaleTypes.CENTER_CROP
                )
        );

        imageSlider.setImageList(
                imageList,
                ScaleTypes.CENTER_CROP
        );

        imageSlider.setSlideAnimation(
                AnimationTypes.CUBE_OUT
        );

        return view;
    }

    private void showAIQuestionDialog() {

        EditText input = new EditText(requireContext());

        input.setHint("Ask about blood donation...");
        input.setSingleLine(false);
        input.setPadding(30, 20, 30, 20);

        AlertDialog dialog = new AlertDialog.Builder(requireContext())
                .setTitle("🤖 LIFE-LINK AI")
                .setMessage("Ask your blood donation question")
                .setView(input)
                .setNegativeButton("Cancel", null)
                .setPositiveButton("Ask", null)
                .create();

        dialog.setOnShowListener(d -> {

            dialog.getButton(
                    AlertDialog.BUTTON_POSITIVE
            ).setOnClickListener(v -> {

                String question =
                        input.getText()
                                .toString()
                                .trim();

                if (question.isEmpty()) {

                    input.setError(
                            "Please enter a question"
                    );

                    return;
                }

                askAI(question, dialog);
            });
        });

        dialog.show();
    }

    private void askAI(
            String question,
            AlertDialog questionDialog) {

        Toast.makeText(
                requireContext(),
                "AI is thinking...",
                Toast.LENGTH_SHORT
        ).show();

        ListenableFuture<GenerateContentResponse> future =
                AIHelper.askAI(question);

        Futures.addCallback(
                future,
                new FutureCallback<GenerateContentResponse>() {

                    @Override
                    public void onSuccess(
                            GenerateContentResponse response) {

                        if (!isAdded()) {
                            return;
                        }

                        String answer = response.getText();

                        if (answer == null || answer.isEmpty()) {
                            answer = "Sorry, I could not generate an answer.";
                        }

                        questionDialog.dismiss();

                        showAIAnswer(answer);
                    }

                    @Override
                    public void onFailure(
                            Throwable t) {

                        if (!isAdded()) {
                            return;
                        }

                        Toast.makeText(
                                requireContext(),
                                "AI Error: " + t.getMessage(),
                                Toast.LENGTH_LONG
                        ).show();
                    }
                },
                MoreExecutors.directExecutor()
        );
    }

    private void showAIAnswer(String answer) {

        if (!isAdded()) {
            return;
        }

        new AlertDialog.Builder(requireContext())
                .setTitle("🤖 LIFE-LINK AI")
                .setMessage(answer)
                .setPositiveButton("OK", null)
                .show();
    }
}
