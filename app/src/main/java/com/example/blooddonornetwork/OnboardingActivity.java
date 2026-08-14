package com.example.blooddonornetwork;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager2.widget.ViewPager2;

import java.util.ArrayList;
import java.util.List;

public class OnboardingActivity extends AppCompatActivity {

    private ViewPager2 viewPager;
    private TextView tvSkip;
    private TextView btnNext;

    private OnboardingAdapter adapter;
    private List<OnboardingItem> onboardingItems;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_onboarding);

        viewPager = findViewById(R.id.viewPager);
        tvSkip = findViewById(R.id.tvSkip);
        btnNext = findViewById(R.id.btnNext);

        onboardingItems = new ArrayList<>();

        onboardingItems.add(new OnboardingItem(
                R.drawable.onboarding_blood,
                "Donate Blood",
                "Your one donation can make a meaningful difference to someone in need."
        ));

        onboardingItems.add(new OnboardingItem(
                R.drawable.onboarding_donor,
                "Find Blood Donors",
                "Connect with available donors when blood is needed."
        ));

        onboardingItems.add(new OnboardingItem(
                R.drawable.onboarding_emergency,
                "Emergency Support",
                "Send emergency blood requests quickly and easily."
        ));

        adapter = new OnboardingAdapter(onboardingItems);
        viewPager.setAdapter(adapter);
        setupDots(onboardingItems.size());

        btnNext.setOnClickListener(v -> {

            int currentPosition = viewPager.getCurrentItem();

            if (currentPosition < onboardingItems.size() - 1) {

                viewPager.setCurrentItem(currentPosition + 1, true);

            } else {

                openLogin();
            }
        });

        tvSkip.setOnClickListener(v -> openLogin());

        viewPager.registerOnPageChangeCallback(
                new ViewPager2.OnPageChangeCallback() {

                    @Override
                    public void onPageSelected(int position) {
                        super.onPageSelected(position);

                        if (position == onboardingItems.size() - 1) {
                            btnNext.setText("Get Started");
                        } else {
                            btnNext.setText("Next  →");
                        }
                        android.widget.LinearLayout dotsLayout =
                                findViewById(R.id.dotsLayout);

                        for (int i = 0; i < dotsLayout.getChildCount(); i++) {

                            TextView dot =
                                    (TextView) dotsLayout.getChildAt(i);

                            dot.setTextColor(
                                    i == position ? 0xFFE50914 : 0xFF777777
                            );
                        }
                    }
                }
        );
    }

    private void openLogin() {

        getSharedPreferences("LIFE_LINK_PREFS", MODE_PRIVATE)
                .edit()
                .putBoolean("onboarding_completed", true)
                .apply();

        Intent intent = new Intent(
                OnboardingActivity.this,
                LoginActivity.class
        );

        startActivity(intent);
        finish();
    }
    private void setupDots(int count) {

        android.widget.LinearLayout dotsLayout =
                findViewById(R.id.dotsLayout);

        dotsLayout.removeAllViews();

        for (int i = 0; i < count; i++) {

            TextView dot = new TextView(this);

            dot.setText("●");
            dot.setTextSize(14);
            dot.setTextColor(
                    i == 0 ? 0xFFE50914 : 0xFF777777
            );

            dot.setPadding(5, 0, 5, 0);

            dotsLayout.addView(dot);
        }
    }
}