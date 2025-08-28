package com.example.courier;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.google.firebase.firestore.FirebaseFirestore;

public class StatusUpdateFragment extends Fragment {

    private EditText orderIdInput;
    private Button goToButton;

    private FirebaseFirestore db; // Firestore instance

    public StatusUpdateFragment() {
        // Required empty public constructor
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        // Inflate the fragment layout
        View view = inflater.inflate(R.layout.fragment_status_update, container, false);

        // Initialize UI components
        orderIdInput = view.findViewById(R.id.order_id_input);
        goToButton = view.findViewById(R.id.go_to_button);

        // Initialize Firestore
        db = FirebaseFirestore.getInstance();

        // Set listener for 'GoTo' button
        goToButton.setOnClickListener(v -> {
            String orderId = orderIdInput.getText().toString().trim();
            if (orderId.isEmpty()) {
                Toast.makeText(getActivity(), "Please enter an Order ID", Toast.LENGTH_SHORT).show();
                return;
            }

            // Check if Order ID exists in Firestore
            db.collection("bookings")
                    .document(orderId)
                    .get()
                    .addOnSuccessListener(documentSnapshot -> {
                        if (documentSnapshot.exists()) {
                            Toast.makeText(getActivity(), "ID Matched!", Toast.LENGTH_SHORT).show();
                            Intent intent = new Intent(getActivity(), GoUpdate.class);
                            intent.putExtra("ORDER_ID", orderId);
                            startActivity(intent);
                        } else {
                            Toast.makeText(getActivity(), "ID does not match!", Toast.LENGTH_SHORT).show();
                        }
                    })
                    .addOnFailureListener(e -> {
                        Toast.makeText(getActivity(), "Error checking ID: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                    });
        });

        return view;
    }
}
