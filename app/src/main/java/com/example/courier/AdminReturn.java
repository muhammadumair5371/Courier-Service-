package com.example.courier;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import com.google.firebase.firestore.QuerySnapshot;
import java.util.ArrayList;

public class AdminReturn extends AppCompatActivity {

    private RecyclerView recyclerViewOrders;
    private OrdersAdapter ordersAdapter;
    private ArrayList<OrdersItem> ordersList;
    private FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.admin_return);

        // Initialize Firestore instance
        db = FirebaseFirestore.getInstance();

        // Set up RecyclerView
        recyclerViewOrders = findViewById(R.id.recyclerVViewOrders);
        recyclerViewOrders.setLayoutManager(new LinearLayoutManager(this));

        // Initialize orders list and adapter
        ordersList = new ArrayList<>();
        ordersAdapter = new OrdersAdapter(ordersList);
        recyclerViewOrders.setAdapter(ordersAdapter);

        // Fetch orders from Firestore
        fetchOrdersFromFirestore();
    }

    private void fetchOrdersFromFirestore() {
        db.collection("bookings")  // Specify the Firestore collection name
                .whereEqualTo("status", "Return")  // Filter documents where status is "Return"
                .get()
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        ordersList.clear(); // Clear old data
                        for (QueryDocumentSnapshot document : task.getResult()) {
                            String orderId = document.getString("orderId");
                            String pickupCity = document.getString("pickupCity");
                            String deliveryCity = document.getString("deliveryCity");
                            String deliveryAddress = document.getString("deliveryAddress");
                            String status = document.getString("status");

                            // Add new orders to the list
                            ordersList.add(new OrdersItem(orderId, deliveryAddress, pickupCity, deliveryCity, status));
                        }
                        // Notify adapter about data change
                        ordersAdapter.notifyDataSetChanged();
                    } else {
                        Toast.makeText(AdminReturn.this, "Failed to fetch data: " + task.getException(), Toast.LENGTH_SHORT).show();
                        Log.e("FirestoreError", "Error fetching data", task.getException());
                    }
                });
    }
}
