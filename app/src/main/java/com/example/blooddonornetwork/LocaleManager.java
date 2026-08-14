package com.example.blooddonornetwork;

import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.os.LocaleListCompat;

public class LocaleManager {

    public static final String ENGLISH = "en";
    public static final String HINDI = "hi";
    public static final String MARATHI = "mr";
    public static final String TAMIL = "ta";
    public static final String TELUGU = "te";
    public static final String URDU = "ur";

    public static void setLanguage(String languageCode) {
        AppCompatDelegate.setApplicationLocales(
                LocaleListCompat.forLanguageTags(languageCode)
        );
    }
    public static String getCurrentLanguage()
    {
        LocaleListCompat localeList = AppCompatDelegate.getApplicationLocales();
        if (localeList.isEmpty())
        {
            return ENGLISH;
        }
        return localeList.get(0).getLanguage();
    }
}
