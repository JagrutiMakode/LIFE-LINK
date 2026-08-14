package com.example.blooddonornetwork.Admin;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.blooddonornetwork.LoginActivity;
import com.example.blooddonornetwork.R;
import android.content.Intent;
import com.google.firebase.auth.FirebaseAuth;

import java.util.ArrayList;

public class DashboardAdapter extends RecyclerView.Adapter<DashboardAdapter.ViewHolder> {

    Context context;
    ArrayList<DashboardModel> list;

    public DashboardAdapter(Context context, ArrayList<DashboardModel> list) {
        this.context = context;
        this.list = list;
    }
    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(context).inflate(R.layout.item_dashboard, parent, false);

        return new ViewHolder(view);
    }
    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {

        DashboardModel model = list.get(position);

        holder.ivIcon.setImageResource(model.getImage());
        holder.tvTitle.setText(model.getTitle());

        holder.itemView.setOnClickListener(v -> {

            switch (position) {

                case 0:
                    context.startActivity(new Intent(context, ManageDonorsActivity.class));
                    break;

                case 1:
                    context.startActivity(new Intent(context, BloodRequestsActivity.class));
                    break;

                case 2:
                    context.startActivity(new Intent(context, EmergencyRequestsActivity.class));
                    break;

                case 3:
                    context.startActivity(new Intent(context, AnalyticsActivity.class));
                    break;

                case 4:
                    context.startActivity(new Intent(context, ReportsActivity.class));
                    break;

                case 5:
                    FirebaseAuth.getInstance().signOut();
                    Intent intent = new Intent(context, LoginActivity.class);
                    intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                    context.startActivity(intent);
                    break;
            }
        });
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        ImageView ivIcon;
        TextView tvTitle;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            ivIcon = itemView.findViewById(R.id.ivIcon);
            tvTitle = itemView.findViewById(R.id.tvTitle);
        }
    }
}


