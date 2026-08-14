package com.example.blooddonornetwork.Admin;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.blooddonornetwork.R;

import java.util.ArrayList;

public class ReportAdapter extends RecyclerView.Adapter<ReportAdapter.ViewHolder> {

    ArrayList<ReportModel> reportList;

    public ReportAdapter(ArrayList<ReportModel> reportList) {
        this.reportList = reportList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_report, parent, false);

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {

        ReportModel model = reportList.get(position);

        holder.tvBloodGroup.setText(model.getBloodGroup());
        holder.tvPatientName.setText(model.getPatientName());
        holder.tvReportType.setText(model.getReportType());
        holder.tvHospital.setText("Hospital : " + model.getHospital());
        holder.tvStatus.setText("Status : " + model.getStatus());

        holder.btnViewReport.setOnClickListener(v -> {

            Intent intent = new Intent(
                    holder.itemView.getContext(),
                    PatientReportActivity.class
            );

            intent.putExtra("patientName", model.getPatientName());
            intent.putExtra("bloodGroup", model.getBloodGroup());
            intent.putExtra("hospital", model.getHospital());
            intent.putExtra("city", model.getCity());
            intent.putExtra("mobile", model.getMobile());
            intent.putExtra("status", model.getStatus());
            intent.putExtra("requestDate", model.getRequestDate());

            holder.itemView.getContext().startActivity(intent);

        });

    }

    @Override
    public int getItemCount() {
        return reportList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        TextView tvBloodGroup;
        TextView tvPatientName;
        TextView tvReportType;
        TextView tvHospital;
        TextView tvStatus;

        Button btnViewReport;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            tvBloodGroup = itemView.findViewById(R.id.tvBloodGroup);
            tvPatientName = itemView.findViewById(R.id.tvPatientName);
            tvReportType = itemView.findViewById(R.id.tvReportType);
            tvHospital = itemView.findViewById(R.id.tvHospital);
            tvStatus = itemView.findViewById(R.id.tvStatus);

            btnViewReport = itemView.findViewById(R.id.btnViewReport);
        }
    }
}