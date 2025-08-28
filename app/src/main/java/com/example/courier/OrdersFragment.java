package com.example.courier;

import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;

import java.util.ArrayList;
import java.util.List;

public class OrdersFragment extends Fragment {

    private RecyclerView recyclerView;
    private OrdersAdapter ordersAdapter;
    private List<OrdersItem> ordersList;
    private FirebaseFirestore db;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_orders, container, false);

        recyclerView = view.findViewById(R.id.recyclerViewOrders);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        // Initialize Firestore and orders list
        db = FirebaseFirestore.getInstance();
        ordersList = new ArrayList<>();

        // Fetch orders from Firestore
        fetchOrdersFromFirestore();

        // Set up RecyclerView
        ordersAdapter = new OrdersAdapter(ordersList);
        recyclerView.setAdapter(ordersAdapter);

        return view;
    }
    private void fetchOrdersFromFirestore() {
        db.collection("bookings")
                .get()
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        ordersList.clear(); // Clear old data
                        for (QueryDocumentSnapshot document : task.getResult()) {
                            String orderId = document.getString("orderId");
                            String pickupCity = document.getString("pickupCity");
                            String deliveryCity = document.getString("deliveryCity");
                            String deliveryAddress = document.getString("deliveryAddress"); // Changed to deliveryAddress
                            String status = document.getString("status"); // Fetch status

                            ordersList.add(new OrdersItem(orderId, deliveryAddress, pickupCity, deliveryCity, status)); // Pass status
                        }
                        ordersAdapter.notifyDataSetChanged(); // Notify adapter about data change
                    } else {
                        Toast.makeText(getContext(), "Failed to fetch data: " + task.getException(), Toast.LENGTH_SHORT).show();
                        Log.e("FirestoreError", "Error fetching data", task.getException());
                    }
                });
    }

}

