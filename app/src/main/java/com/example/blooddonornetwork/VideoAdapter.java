package com.example.blooddonornetwork;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class VideoAdapter extends RecyclerView.Adapter<VideoAdapter.VideoViewHolder> {

    private Context context;
    private ArrayList<VideoModel> videoList;

    public VideoAdapter(Context context, ArrayList<VideoModel> videoList) {
        this.context = context;
        this.videoList = videoList;
    }

    @NonNull
    @Override
    public VideoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_video, parent, false);
        return new VideoViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull VideoViewHolder holder, int position) {

        VideoModel video = videoList.get(position);

        holder.imgThumbnail.setImageResource(video.getThumbnail());
        holder.imgThumbnail.setColorFilter(
                context.getResources().getColor(android.R.color.holo_red_dark)
        );
        holder.txtTitle.setText(video.getTitle());
        holder.txtDuration.setText(video.getDuration());

        holder.cardVideo.setOnClickListener(v -> {

            Intent intent = new Intent(context, VideoPlayerActivity.class);
            intent.putExtra("video", video.getVideo());
            intent.putExtra("title", video.getTitle());
            context.startActivity(intent);

        });
    }

    @Override
    public int getItemCount() {
        return videoList.size();
    }

    public static class VideoViewHolder extends RecyclerView.ViewHolder {

        ImageView imgThumbnail;
        TextView txtTitle, txtDuration;
        CardView cardVideo;

        public VideoViewHolder(@NonNull View itemView) {
            super(itemView);

            imgThumbnail = itemView.findViewById(R.id.imgThumbnail);
            txtTitle = itemView.findViewById(R.id.txtTitle);
            txtDuration = itemView.findViewById(R.id.txtDuration);
            cardVideo = (CardView) itemView;
        }
    }
}