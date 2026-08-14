package com.example.blooddonornetwork.Admin;


import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.blooddonornetwork.R;

import java.util.ArrayList;


public class BloodRequestAdapter extends RecyclerView.Adapter<BloodRequestAdapter.ViewHolder> {


    Context context;
    ArrayList<BloodRequestModel> requestList;

    public BloodRequestAdapter(Context context, ArrayList<BloodRequestModel> requestList) {

        this.context = context;
        this.requestList = requestList;

    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {


        View view = LayoutInflater.from(context)
                .inflate(R.layout.item_blood_request, parent, false);


        return new ViewHolder(view);

    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {


        BloodRequestModel model = requestList.get(position);



        holder.tvBloodGroup.setText(model.getBloodGroup());

        holder.tvPatientName.setText(model.getPatientName());

        holder.tvHospital.setText(
                "Hospital : " + model.getHospital()
        );

        holder.tvCity.setText(
                "Location : " + model.getCity()
        );

        holder.tvUnits.setText(
                "Required Units : " + model.getUnits()
        );

        holder.tvStatus.setText(
                model.getStatus()
        );

        holder.tvRequestDate.setText(
                model.getRequestDate()
        );

        if(model.getStatus().equalsIgnoreCase("Approved")){


            holder.tvStatus.setTextColor(
                    Color.parseColor("#00897B")
            );


        }
        else if(model.getStatus().equalsIgnoreCase("Rejected")){


            holder.tvStatus.setTextColor(
                    Color.parseColor("#C62828")
            );


        }
        else{


            holder.tvStatus.setTextColor(
                    Color.parseColor("#F57C00")
            );

        }
        holder.btnViewRequest.setOnClickListener(v -> {

        });

    }
    @Override
    public int getItemCount() {

        return requestList.size();

    }
    public static class ViewHolder extends RecyclerView.ViewHolder {


        TextView tvBloodGroup;
        TextView tvPatientName;
        TextView tvHospital;
        TextView tvCity;
        TextView tvUnits;
        TextView tvStatus;
        TextView tvRequestDate;

        Button btnViewRequest;

        public ViewHolder(@NonNull View itemView) {

            super(itemView);


            tvBloodGroup =
                    itemView.findViewById(R.id.tvBloodGroup);


            tvPatientName =
                    itemView.findViewById(R.id.tvPatientName);


            tvHospital =
                    itemView.findViewById(R.id.tvHospital);


            tvCity =
                    itemView.findViewById(R.id.tvCity);


            tvUnits =
                    itemView.findViewById(R.id.tvUnits);


            tvStatus =
                    itemView.findViewById(R.id.tvStatus);


            tvRequestDate =
                    itemView.findViewById(R.id.tvRequestDate);


            btnViewRequest =
                    itemView.findViewById(R.id.btnViewRequest);


        }

    }

}