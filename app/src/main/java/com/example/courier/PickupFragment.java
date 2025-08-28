package com.example.courier;

import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.Query;

import java.util.ArrayList;
import java.util.List;

public class PickupFragment extends Fragment {

    private RecyclerView recyclerView;
    private PickupAdapter pickupAdapter;
    private List<PickupItem> pickupList;
    private FirebaseFirestore db;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_pickup, container, false);

        recyclerView = view.findViewById(R.id.recyclerViewPickup);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        // Initialize Firebase Firestore
        db = FirebaseFirestore.getInstance();
        pickupList = new ArrayList<>();
        pickupAdapter = new PickupAdapter(pickupList);
        recyclerView.setAdapter(pickupAdapter);

        fetchPickupData();

        return view;
    }

    private void fetchPickupData() {
        // Query to get only documents with specific statuses
        db.collection("bookings")
                .whereIn("status", List.of("pending", "Dispatched", "Received at Warehouse", "Targeted Warehouse", "Out for Delivery"))
                .get()
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful() && task.getResult() != null) {
                        pickupList.clear(); // Clear the list before adding new data
                        for (DocumentSnapshot document : task.getResult()) {
                            // Extract fields from Firestore document
                            String orderId = document.getString("orderId");
                            String pickupAddress = document.getString("pickupAddress");
                            String pickupCity = document.getString("pickupCity");
                            String deliveryAddress = document.getString("deliveryAddress");
                            String status = document.getString("status");

                            // Create PickupItem object and add it to the list
                            PickupItem item = new PickupItem(orderId, pickupAddress, pickupCity, deliveryAddress, status);
                            pickupList.add(item);
                        }
                        pickupAdapter.notifyDataSetChanged(); // Refresh RecyclerView
                    } else {
                        Log.e("PickupFragment", "Error fetching data", task.getException());
                    }
                });
    }
}
