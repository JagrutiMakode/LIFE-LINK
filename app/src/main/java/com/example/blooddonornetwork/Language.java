package com.example.blooddonornetwork;

public class Language {
    private String languageCode;
    private String englishName;
    private String nativeName;
    public Language(String languageCode, String englishName, String nativeName) {
        this.languageCode = languageCode;
        this.englishName = englishName;
        this.nativeName = nativeName;
    }
    public String getLanguageCode() {
        return languageCode;
    }
    public String getEnglishName() {
        return englishName;
    }
    public String getNativeName() {
        return nativeName;
    }
}

