package com.example.blooddonornetwork;

import android.os.Bundle;
import android.view.MenuItem;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class LanguageActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private Toolbar toolbar;
    private LanguageAdapter adapter;
    private List<Language> languageList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_language);

        toolbar = findViewById(R.id.toolbarLanguage);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle(R.string.language);
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }
        recyclerView = findViewById(R.id.recyclerViewLanguages);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.addItemDecoration(
                new DividerItemDecoration(this,
                        DividerItemDecoration.VERTICAL));
        languageList = new ArrayList<>();
        languageList.add(new Language(LocaleManager.ENGLISH, "English", "English"));
        languageList.add(new Language(
                LocaleManager.HINDI,
                "Hindi",
                "हिन्दी"));
        languageList.add(new Language(
                LocaleManager.MARATHI,
                "Marathi",
                "मराठी"));
        languageList.add(new Language(
                LocaleManager.TAMIL,
                "Tamil",
                "தமிழ்"));
        languageList.add(new Language(
                LocaleManager.TELUGU,
                "Telugu",
                "తెలుగు"));

        languageList.add(new Language(
                LocaleManager.URDU,
                "Urdu", "اردو"));


        adapter = new LanguageAdapter(languageList, LocaleManager.getCurrentLanguage(), new LanguageAdapter.OnLanguageClickListener() {
            @Override
            public void onLanguageClick(com.example.blooddonornetwork.Language language) {
                LocaleManager.setLanguage(
                        language.getLanguageCode());
                finish();
            }
        });
        recyclerView.setAdapter(adapter);
    }
    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}