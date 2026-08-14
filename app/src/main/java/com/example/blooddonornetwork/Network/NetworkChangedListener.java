package com.example.blooddonornetwork.Network;

import android.app.AlertDialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import com.example.blooddonornetwork.R;

public class NetworkChangedListener extends BroadcastReceiver {

    @Override
    public void onReceive(Context context, Intent intent) {
        if (!NetworkDetails.isConnectedToInternet(context))
        {
            AlertDialog.Builder builder=new AlertDialog.Builder(context);

            View layout_dialog= LayoutInflater.from(context).inflate(R.layout.check_internet_connection_dialog,null);
            builder.setView(layout_dialog);
            Button btnRetry=layout_dialog.findViewById(R.id.btnRetry);

            AlertDialog alertDialog=builder.create();
            alertDialog.show();;
            alertDialog.setCanceledOnTouchOutside(false);

            btnRetry.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    alertDialog.dismiss();
                    onReceive(context, intent);
                }
            });
        }else {
           Toast.makeText(context,"Your Internet Is Connected",Toast.LENGTH_SHORT).show();
        }
    }
}
