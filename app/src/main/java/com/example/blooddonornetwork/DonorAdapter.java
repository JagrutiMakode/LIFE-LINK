package com.example.blooddonornetwork;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class DonorAdapter extends RecyclerView.Adapter<DonorAdapter.ViewHolder>
        implements Filterable {

    private ArrayList<DonorModel> donorList;
    private ArrayList<DonorModel> donorListFull;

    public DonorAdapter(ArrayList<DonorModel> donorList) {
        this.donorList = donorList;
        this.donorListFull = new ArrayList<>(donorList);
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_donor, parent, false);

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {

        DonorModel donor = donorList.get(position);

        holder.txtName.setText(donor.getDonorName());
        holder.txtBlood.setText(donor.getBloodGroup());
        holder.txtCity.setText(donor.getCity());
        holder.txtStatus.setText(donor.getStatus());

        holder.btnCall.setOnClickListener(v ->
                Toast.makeText(v.getContext(),
                        "Calling " + donor.getDonorName(),
                        Toast.LENGTH_SHORT).show());

        holder.btnView.setOnClickListener(v ->
                Toast.makeText(v.getContext(),
                        donor.getDonorName(),
                        Toast.LENGTH_SHORT).show());
    }

    @Override
    public int getItemCount() {
        return donorList.size();
    }

    public void updateList(ArrayList<DonorModel> newList) {
        donorList.clear();
        donorList.addAll(newList);

        donorListFull.clear();
        donorListFull.addAll(newList);

        notifyDataSetChanged();
    }

    @Override
    public Filter getFilter() {
        return donorFilter;
    }

    private final Filter donorFilter = new Filter() {

        @Override
        protected FilterResults performFiltering(CharSequence constraint) {

            ArrayList<DonorModel> filteredList = new ArrayList<>();

            if (constraint == null || constraint.length() == 0) {

                filteredList.addAll(donorListFull);

            } else {

                String filterPattern = constraint.toString().toLowerCase().trim();

                for (DonorModel donor : donorListFull) {

                    if ((donor.getDonorName() != null &&
                            donor.getDonorName().toLowerCase().contains(filterPattern))
                            || (donor.getBloodGroup() != null &&
                            donor.getBloodGroup().toLowerCase().contains(filterPattern))
                            || (donor.getCity() != null &&
                            donor.getCity().toLowerCase().contains(filterPattern))) {

                        filteredList.add(donor);
                    }
                }
            }

            FilterResults results = new FilterResults();
            results.values = filteredList;
            return results;
        }

        @Override
        protected void publishResults(CharSequence constraint, FilterResults results) {

            donorList.clear();

            if (results.values != null) {
                donorList.addAll((ArrayList<DonorModel>) results.values);
            }

            notifyDataSetChanged();
        }
    };

    public class ViewHolder extends RecyclerView.ViewHolder {

        ImageView imgDonor;
        TextView txtName, txtBlood, txtCity, txtStatus;
        TextView btnCall, btnView;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            imgDonor = itemView.findViewById(R.id.imgDonor);
            txtName = itemView.findViewById(R.id.txtName);
            txtBlood = itemView.findViewById(R.id.txtBlood);
            txtCity = itemView.findViewById(R.id.txtCity);
            txtStatus = itemView.findViewById(R.id.txtStatus);

            btnCall = itemView.findViewById(R.id.btnCall);
            btnView = itemView.findViewById(R.id.btnView);
        }
    }
}