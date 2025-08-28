package com.example.courier;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class PickupAdapter extends RecyclerView.Adapter<PickupAdapter.PickupViewHolder> {

    private List<PickupItem> pickupList;

    public PickupAdapter(List<PickupItem> pickupList) {
        this.pickupList = pickupList;
    }

    @NonNull
    @Override
    public PickupViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_pickup, parent, false);
        return new PickupViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull PickupViewHolder holder, int position) {
        PickupItem currentItem = pickupList.get(position);
        holder.tvOrderId.setText(currentItem.getOrderId());
        holder.tvPickupAddress.setText(currentItem.getPickupAddress());
        holder.tvPickupCity.setText(currentItem.getPickupCity());
        holder.tvDeliveryAddress.setText(currentItem.getDeliveryAddress());
        holder.tvStatus.setText("Status: " + currentItem.getStatus());
    }

    @Override
    public int getItemCount() {
        return pickupList.size();
    }

    public static class PickupViewHolder extends RecyclerView.ViewHolder {
        TextView tvOrderId, tvPickupAddress, tvPickupCity, tvDeliveryAddress, tvStatus;

        public PickupViewHolder(@NonNull View itemView) {
            super(itemView);
            tvOrderId = itemView.findViewById(R.id.tvOrderId);
            tvPickupAddress = itemView.findViewById(R.id.tvPickupAddress);
            tvPickupCity = itemView.findViewById(R.id.tvPickupCity);
            tvDeliveryAddress = itemView.findViewById(R.id.tvDeliveryAddress); // New TextView
            tvStatus = itemView.findViewById(R.id.tvStatus);                  // New TextView
        }
    }
}
