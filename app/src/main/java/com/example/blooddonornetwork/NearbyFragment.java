package com.example.blooddonornetwork;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;

import androidx.appcompat.widget.SearchView;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.provider.MediaStore;
import android.speech.RecognizerIntent;
import android.speech.tts.TextToSpeech;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.annotation.Nullable;

import java.util.ArrayList;
import java.util.Locale;


public class NearbyFragment extends Fragment {

    RecyclerView recyclerDonor;
    ArrayList<DonorModel> donorList;
    DonorAdapter donorAdapter;
    CardView cardMap;
    SearchView searchView;
    ImageView ivMic;
    TextToSpeech textToSpeech;
    private ImageView ivCamera;
    private static final int REQUEST_IMAGE_CAPTURE = 101;

    private static final int REQUEST_CODE_SPEECH_INPUT = 1;


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {


        View view = inflater.inflate(R.layout.fragment_nearby, container, false);
        searchView = view.findViewById(R.id.searchView);
        ivMic = view.findViewById(R.id.ivMic);

        ivCamera = view.findViewById(R.id.ivCamera);

        ivCamera.setOnClickListener(v -> {

            Intent takePictureIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);

            if (takePictureIntent.resolveActivity(requireActivity().getPackageManager()) != null) {
                startActivityForResult(takePictureIntent, REQUEST_IMAGE_CAPTURE);
            }

        });

        CardView cardMapPreview = view.findViewById(R.id.cardMap);

        cardMapPreview.setOnClickListener(v -> {

            Uri uri = Uri.parse("geo:0,0?q=Blood Donor Near Me");

            Intent intent = new Intent(Intent.ACTION_VIEW, uri);
            intent.setPackage("com.google.android.apps.maps");

            if(intent.resolveActivity(requireActivity().getPackageManager()) != null){
                startActivity(intent);
            }

        });
        recyclerDonor = view.findViewById(R.id.rvNearbyDonors);


        recyclerDonor.setLayoutManager(
                new LinearLayoutManager(getActivity())
        );


        donorList = new ArrayList<>();


        donorList.add(new DonorModel(
                "Rahul Sharma",
                "O+ Blood Group",
                "Nagpur",
                "Available"
        ));


        donorList.add(new DonorModel(
                "Priya Patil",
                "A+ Blood Group",
                "Amravati",
                "Available"
        ));


        donorList.add(new DonorModel(
                "Amit Verma",
                "B+ Blood Group",
                "Pune",
                "Available"
        ));


        donorList.add(new DonorModel(
                "Sneha Joshi",
                "AB+ Blood Group",
                "Mumbai",
                "Available"
        ));


        donorList.add(new DonorModel(
                "Rohan Deshmukh",
                "O- Blood Group",
                "Akola",
                "Available"
        ));


        donorList.add(new DonorModel(
                "Neha Kulkarni",
                "A- Blood Group",
                "Wardha",
                "Available"
        ));


        donorAdapter = new DonorAdapter(donorList);
        searchView.setIconifiedByDefault(false);
        searchView.clearFocus();

        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {

            @Override
            public boolean onQueryTextSubmit(String query) {

                donorAdapter.getFilter().filter(query);
                return true;

            }


            @Override
            public boolean onQueryTextChange(String newText) {

                donorAdapter.getFilter().filter(newText);
                return true;

            }

        });

        recyclerDonor.setAdapter(donorAdapter);
        textToSpeech = new TextToSpeech(getActivity(), status -> {

            if (status == TextToSpeech.SUCCESS) {

                textToSpeech.setLanguage(Locale.ENGLISH);
                textToSpeech.setSpeechRate(1.0f);
                textToSpeech.setPitch(1.0f);

            }

        });
        ivMic.setOnClickListener(v -> {

            Intent intent = new Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH);

            intent.putExtra(
                    RecognizerIntent.EXTRA_LANGUAGE_MODEL,
                    RecognizerIntent.LANGUAGE_MODEL_FREE_FORM);

            intent.putExtra(
                    RecognizerIntent.EXTRA_LANGUAGE,
                    Locale.getDefault());

            intent.putExtra(
                    RecognizerIntent.EXTRA_PROMPT,
                    "Speak Donor Name or Blood Group");

            try {

                startActivityForResult(intent, REQUEST_CODE_SPEECH_INPUT);

            } catch (Exception e) {

                Toast.makeText(getActivity(),
                        e.getMessage(),
                        Toast.LENGTH_SHORT).show();

            }

        });

        return view;
    }
    @Override
    public void onActivityResult(int requestCode,
                                 int resultCode,
                                 @Nullable Intent data) {

        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == REQUEST_CODE_SPEECH_INPUT
                && resultCode == Activity.RESULT_OK
                && data != null) {

            ArrayList<String> result =
                    data.getStringArrayListExtra(
                            RecognizerIntent.EXTRA_RESULTS);

            if (result != null && !result.isEmpty()) {

                String spokenText = result.get(0);

                searchView.setQuery(spokenText, false);

                donorAdapter.getFilter().filter(spokenText);

                textToSpeech.speak(
                        spokenText,
                        TextToSpeech.QUEUE_FLUSH,
                        null,
                        "VOICE_SEARCH");

            }
        }
    }
    @Override
    public void onDestroy() {

        if (textToSpeech != null) {

            textToSpeech.stop();
            textToSpeech.shutdown();

        }

        super.onDestroy();
    }
}