package com.example.courier;

import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;

public class AdminTrackingFragment extends Fragment {

    private EditText etTrackingCode;
    private Button btnTrackPackage;
    private CardView cardTrackingHistory;
    private TextView tvTrackingStatus, tvTrackingDetail;

    private FirebaseFirestore db;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_admintracking, container, false);

        // Initialize views
        etTrackingCode = view.findViewById(R.id.et_tracking_code);
        btnTrackPackage = view.findViewById(R.id.btn_track_package);
        cardTrackingHistory = view.findViewById(R.id.card_tracking_history);
        tvTrackingStatus = view.findViewById(R.id.tv_tracking_status);
        tvTrackingDetail = view.findViewById(R.id.tv_tracking_detail);

        // Hide Tracking History card initially
        cardTrackingHistory.setVisibility(View.GONE);

        // Initialize Firestore
        db = FirebaseFirestore.getInstance();

        // Button click listener
        btnTrackPackage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String orderId = etTrackingCode.getText().toString().trim();
                if (orderId.isEmpty()) {
                    etTrackingCode.setError("OrderId is required");
                    return;
                }

                fetchTrackingStatus(orderId);
            }
        });

        return view;
    }

    private void fetchTrackingStatus(String orderId) {
        // Firestore query to fetch the document
        db.collection("bookings")
                .document(orderId)
                .get()
                .addOnCompleteListener(new OnCompleteListener<DocumentSnapshot>() {
                    @Override
                    public void onComplete(@NonNull Task<DocumentSnapshot> task) {
                        if (task.isSuccessful()) {
                            DocumentSnapshot document = task.getResult();
                            if (document != null && document.exists()) {
                                // Extract status
                                String status = document.getString("status");
                                if (status != null) {
                                    tvTrackingStatus.setText("Order Status: " + status);
                                    tvTrackingDetail.setText("Full Details: " + document.getData().toString());
                                } else {
                                    tvTrackingStatus.setText("Status field is missing in the document.");
                                }
                                cardTrackingHistory.setVisibility(View.VISIBLE);
                            } else {
                                Toast.makeText(getContext(), "No record found for OrderId: " + orderId, Toast.LENGTH_SHORT).show();
                                cardTrackingHistory.setVisibility(View.GONE);
                            }
                        } else {
                            Log.e("FirestoreError", "Error fetching document", task.getException());
                            Toast.makeText(getContext(), "Error fetching data. Check your connection.", Toast.LENGTH_SHORT).show();
                            cardTrackingHistory.setVisibility(View.GONE);
                        }
                    }
                });
    }
}
