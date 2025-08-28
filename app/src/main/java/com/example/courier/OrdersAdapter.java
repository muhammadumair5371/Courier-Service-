package com.example.courier;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class OrdersAdapter extends RecyclerView.Adapter<OrdersAdapter.OrdersViewHolder> {

    private List<OrdersItem> ordersList;

    // Constructor to initialize the orders list
    public OrdersAdapter(List<OrdersItem> ordersList) {
        this.ordersList = ordersList;
    }

    @NonNull
    @Override
    public OrdersViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Inflate the layout for each item in the RecyclerView
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_order, parent, false);
        return new OrdersViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull OrdersViewHolder holder, int position) {
        // Get the current order item
        OrdersItem currentItem = ordersList.get(position);

        // Set the values to respective TextViews
        holder.tvOrderId.setText(currentItem.getOrderId());
        holder.tvPickupAddress.setText(currentItem.getPickupAddress());
        holder.tvPickupCity.setText(currentItem.getPickupCity());
        holder.tvTargetCity.setText(currentItem.getTargetCity());
        holder.tvStatus.setText("Status: " + currentItem.getStatus()); // Display the status

        // Dynamically change the color of the status text based on the value
        if ("pending".equalsIgnoreCase(currentItem.getStatus())) {
            holder.tvStatus.setTextColor(holder.itemView.getContext().getResources().getColor(android.R.color.darker_gray)); // Gray for pending
        } else if ("pickup".equalsIgnoreCase(currentItem.getStatus())) {
            holder.tvStatus.setTextColor(holder.itemView.getContext().getResources().getColor(android.R.color.holo_blue_light)); // Blue for pickup
        } else if ("dispatch".equalsIgnoreCase(currentItem.getStatus())) {
            holder.tvStatus.setTextColor(holder.itemView.getContext().getResources().getColor(android.R.color.holo_green_light)); // Green for dispatch
        } else if ("delivered".equalsIgnoreCase(currentItem.getStatus())) {
            holder.tvStatus.setTextColor(holder.itemView.getContext().getResources().getColor(android.R.color.holo_red_light)); // Red for delivered
        }
    }

    @Override
    public int getItemCount() {
        // Return the total number of items in the list
        return ordersList.size();
    }

    // ViewHolder class to hold and manage views for each item
    public static class OrdersViewHolder extends RecyclerView.ViewHolder {
        TextView tvOrderId, tvPickupAddress, tvPickupCity, tvTargetCity, tvStatus;

        public OrdersViewHolder(@NonNull View itemView) {
            super(itemView);

            // Initialize the TextViews for the order information
            tvOrderId = itemView.findViewById(R.id.tvOrderId);
            tvPickupAddress = itemView.findViewById(R.id.tvPickupAddress);
            tvPickupCity = itemView.findViewById(R.id.tvPickupCity);
            tvTargetCity = itemView.findViewById(R.id.tvTargetCity);
            tvStatus = itemView.findViewById(R.id.tvStatus); // Initialize the status TextView
        }
    }
}
