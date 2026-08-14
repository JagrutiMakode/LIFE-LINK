package com.example.blooddonornetwork;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;
public class LanguageAdapter  extends RecyclerView.Adapter<LanguageAdapter.ViewHolder>
{
    private List<Language> languageList;
    private String selectedLanguage;
    private OnLanguageClickListener listener;
    public interface OnLanguageClickListener {
        void onLanguageClick(Language language);
    }
    public LanguageAdapter(List<Language> languageList, String selectedLanguage, OnLanguageClickListener listener) {

        this.languageList = languageList;
        this.selectedLanguage = selectedLanguage;
        this.listener = listener;
    }
    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_langauge, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Language language = languageList.get(position);

        holder.tvNativeName.setText(language.getNativeName());
        holder.tvEnglishName.setText(language.getEnglishName());
        holder.radioButton.setChecked(
                language.getLanguageCode().equals(selectedLanguage)
        );

        holder.itemView.setOnClickListener(v -> {
            selectedLanguage = language.getLanguageCode();
            notifyDataSetChanged();
            if (listener != null) {
                listener.onLanguageClick(language);
            }
        });
    }

    @Override
    public int getItemCount() {
        return languageList.size();
    }
    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvNativeName, tvEnglishName;
        RadioButton radioButton;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvNativeName = itemView.findViewById(R.id.tvNativeName);
            tvEnglishName = itemView.findViewById(R.id.tvEnglishName);
            radioButton = itemView.findViewById(R.id.radioButton);
        }
    }
}
