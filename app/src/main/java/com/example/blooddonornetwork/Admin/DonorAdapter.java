package com.example.blooddonornetwork.Admin;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.blooddonornetwork.R;

import java.util.ArrayList;

public class DonorAdapter extends RecyclerView.Adapter<DonorAdapter.MyViewHolder> {

    Context context;
    ArrayList<DonorModel> list;


    public DonorAdapter(Context context, ArrayList<DonorModel> list) {
        this.context = context;
        this.list = list;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(context)
                .inflate(R.layout.item_donor, parent, false);

        return new MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {

        DonorModel model = list.get(position);

        holder.tvName.setText(model.getDonorName());
        holder.tvBloodGroup.setText(model.getBloodGroup());
        holder.tvCity.setText(model.getCity());
        holder.tvStatus.setText("Available");

        Glide.with(context)
                .load(model.getImageUrl())
                .placeholder(R.drawable.ic_profile)
                .into(holder.ivDonor);
        holder.btnCall.setOnClickListener(v -> {
            Toast.makeText(context,
                    "Call: " + model.getDonorName(),
                    Toast.LENGTH_SHORT).show();
        });

        holder.btnView.setOnClickListener(v -> {

            Intent intent = new Intent(context, EditDonorActivity.class);

            intent.putExtra("donorId", model.getDonorId());

            context.startActivity(intent);

        });
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public static class MyViewHolder extends RecyclerView.ViewHolder {

        ImageView ivDonor;
        TextView tvName, tvBloodGroup, tvCity, tvStatus;
        Button btnCall, btnView;

        public MyViewHolder(@NonNull View itemView) {
            super(itemView);

            ivDonor = itemView.findViewById(R.id.imgDonor);

            tvName = itemView.findViewById(R.id.txtName);
            tvBloodGroup = itemView.findViewById(R.id.txtBlood);
            tvCity = itemView.findViewById(R.id.txtCity);
            tvStatus = itemView.findViewById(R.id.txtStatus);
            btnCall = itemView.findViewById(R.id.btnCall);
            btnView = itemView.findViewById(R.id.btnView);
        }
    }
}
