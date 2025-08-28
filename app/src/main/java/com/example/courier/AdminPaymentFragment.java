package com.example.courier;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.google.firebase.firestore.CollectionReference;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.Query;
import com.google.firebase.firestore.QuerySnapshot;
import com.google.firebase.firestore.DocumentSnapshot;

public class AdminPaymentFragment extends Fragment {

    private FirebaseFirestore db;
    private TextView tvTotalPayment;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        // Inflate the layout
        View rootView = inflater.inflate(R.layout.fragment_adminpayment, container, false);

        // Initialize Firebase Firestore
        db = FirebaseFirestore.getInstance();

        // Initialize TextView for total payment
        tvTotalPayment = rootView.findViewById(R.id.tv_total_payment);

        // Fetch total payment
        getTotalPayment();

        return rootView;
    }

    private void getTotalPayment() {
        // Reference to 'bookings' collection
        CollectionReference bookingsRef = db.collection("bookings");

        // Query to select 'Delivered' orders
        Query query = bookingsRef.whereEqualTo("status", "Delivered");

        // Execute query
        query.get().addOnCompleteListener(task -> {
            if (task.isSuccessful()) {
                double totalPayment = 0;
                QuerySnapshot querySnapshot = task.getResult();
                if (querySnapshot != null && !querySnapshot.isEmpty()) {
                    for (DocumentSnapshot document : querySnapshot) {
                        try {
                            // Fetch 'codAmount' from document
                            Double codAmount = document.getDouble("codAmount");
                            if (codAmount != null) {
                                // Subtract 150 from the codAmount and add to total payment
                                totalPayment += (codAmount - 150);
                            } else {
                                // Log missing or null 'codAmount'
                                System.err.println("codAmount missing for document ID: " + document.getId());
                            }
                        } catch (Exception e) {
                            // Log document processing errors
                            System.err.println("Error processing document: " + document.getId() + " - " + e.getMessage());
                        }
                    }
                    // Update the UI with total payment
                    tvTotalPayment.setText("Total Payment: Rs. " + String.format("%.2f", totalPayment));
                } else {
                    // No delivered orders found
                    tvTotalPayment.setText("No delivered orders found");
                }
            } else {
                // Log query failure
                System.err.println("Query failed: " + task.getException().getMessage());
                tvTotalPayment.setText("Error fetching data");
            }
        }).addOnFailureListener(e -> {
            // Log overall task failure
            System.err.println("Task failed: " + e.getMessage());
            tvTotalPayment.setText("Error connecting to database");
        });
    }
}
