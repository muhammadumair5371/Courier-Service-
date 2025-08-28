package com.example.courier;

import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;

public class GoUpdate extends AppCompatActivity {

    private RadioGroup rgStatusOptions;
    private Button btnConfirmStatus;
    private FirebaseFirestore db;
    private String orderId;
    private String currentStatus = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.goupdate);

        // Initialize Firebase Firestore
        db = FirebaseFirestore.getInstance();

        // Get orderId from Intent
        orderId = getIntent().getStringExtra("ORDER_ID");

        // Initialize Views
        rgStatusOptions = findViewById(R.id.rg_status_options);
        btnConfirmStatus = findViewById(R.id.btn_confirm_status);

        // Load Existing Status
        loadExistingStatus();

        // Confirm Button Click Listener
        btnConfirmStatus.setOnClickListener(v -> {
            int selectedId = rgStatusOptions.getCheckedRadioButtonId();
            if (selectedId == -1) {
                Toast.makeText(this, "Please select a status!", Toast.LENGTH_SHORT).show();
                return;
            }

            RadioButton selectedRadioButton = findViewById(selectedId);
            String selectedStatus = selectedRadioButton.getText().toString();

            if (!isValidStatusTransition(currentStatus, selectedStatus)) {
                Toast.makeText(this, "Invalid status transition!", Toast.LENGTH_SHORT).show();
                return;
            }

            updateStatusInFirestore(selectedStatus);
        });
    }

    private void loadExistingStatus() {
        db.collection("bookings")
                .whereEqualTo("orderId", orderId)
                .get()
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful() && !task.getResult().isEmpty()) {
                        for (QueryDocumentSnapshot document : task.getResult()) {
                            currentStatus = document.getString("status");
                            setRadioButtonsState(currentStatus);
                        }
                    } else {
                        Toast.makeText(this, "Order ID not found!", Toast.LENGTH_SHORT).show();
                    }
                })
                .addOnFailureListener(e -> {
                    Toast.makeText(this, "Error fetching order: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                    Log.e("FirestoreQuery", "Error finding order", e);
                });
    }

    private void setRadioButtonsState(String status) {
        for (int i = 0; i < rgStatusOptions.getChildCount(); i++) {
            RadioButton button = (RadioButton) rgStatusOptions.getChildAt(i);

            if (status != null) {
                if (status.equals(button.getText().toString())) {
                    button.setChecked(true); // Current status pre-selected
                } else if (status.equals("pending") && button.getText().toString().equals("Dispatched")) {
                    button.setEnabled(true); // Pending se Dispatched hamesha enabled
                } else if (!isValidStatusTransition(status, button.getText().toString())) {
                    button.setEnabled(false); // Disable invalid transitions
                } else {
                    button.setEnabled(true); // Enable valid transitions
                }
            } else {
                button.setEnabled(true); // For first-time setup
            }
        }
    }

    private boolean isValidStatusTransition(String current, String selected) {
        if (current == null) return true; // First-time status update
        switch (current) {
            case "pending":
                return selected.equals("Dispatched"); // Pending se sirf Dispatched par ja sakta hai
            case "Dispatched":
                return selected.equals("Received at Warehouse") || selected.equals("Return");
            case "Received at Warehouse":
                return selected.equals("Targeted Warehouse") || selected.equals("Return");
            case "Targeted Warehouse":
                return selected.equals("Out for Delivery") || selected.equals("Return");
            case "Out for Delivery":
                return selected.equals("Delivered") || selected.equals("Return");
            case "Delivered":
                return selected.equals("Return");
            default:
                return false;
        }
    }

    private void updateStatusInFirestore(String status) {
        db.collection("bookings")
                .whereEqualTo("orderId", orderId)
                .get()
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful() && !task.getResult().isEmpty()) {
                        for (QueryDocumentSnapshot document : task.getResult()) {
                            DocumentReference docRef = document.getReference();
                            docRef.update("status", status)
                                    .addOnSuccessListener(aVoid -> {
                                        Toast.makeText(this, "Status updated successfully!", Toast.LENGTH_SHORT).show();
                                        currentStatus = status; // Update current status locally
                                        setRadioButtonsState(currentStatus); // Update UI based on new status
                                    })
                                    .addOnFailureListener(e -> {
                                        Toast.makeText(this, "Failed to update status: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                                        Log.e("FirestoreUpdate", "Error updating status", e);
                                    });
                        }
                    } else {
                        Toast.makeText(this, "Order ID not found!", Toast.LENGTH_SHORT).show();
                    }
                })
                .addOnFailureListener(e -> {
                    Toast.makeText(this, "Error fetching order: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                    Log.e("FirestoreQuery", "Error finding order", e);
                });
    }
}
