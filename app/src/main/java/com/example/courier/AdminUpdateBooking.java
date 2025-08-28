package com.example.courier;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;

import java.io.Serializable;
import java.util.Map;

public class AdminUpdateBooking extends AppCompatActivity {

    private ImageView ivProductImage;
    private EditText orderIdInput;
    private Button updateButton;
    private FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.admin_update_booking);

        ivProductImage = findViewById(R.id.iv_product_image);
        orderIdInput = findViewById(R.id.orderidInput);
        updateButton = findViewById(R.id.updateeButton);

        db = FirebaseFirestore.getInstance();

        updateButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String orderId = orderIdInput.getText().toString();
                if (orderId.isEmpty()) {
                    orderIdInput.setError("Please enter order ID");
                } else {
                    fetchBookingById(orderId);
                }
            }
        });
    }

    private void fetchBookingById(String orderId) {
        db.collection("bookings")
                .whereEqualTo("orderId", orderId)
                .get()
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        boolean found = false;
                        for (QueryDocumentSnapshot document : task.getResult()) {
                            found = true;
                            Toast.makeText(this, "ID matched!", Toast.LENGTH_SHORT).show();
                            openBookingFormActivity(document);
                        }
                        if (!found) {
                            Toast.makeText(this, "This ID does not exist.", Toast.LENGTH_SHORT).show();
                        }
                    } else {
                        Toast.makeText(this, "Error getting documents: " + task.getException(), Toast.LENGTH_SHORT).show();
                    }
                });
    }

    private void openBookingFormActivity(QueryDocumentSnapshot document) {
        Intent intent = new Intent(this, BookingFormActivity.class);
        Bundle bundle = new Bundle();

        // Pass the document data to the form
        if (document.getData() != null) {
            for (Map.Entry<String, Object> entry : document.getData().entrySet()) {
                if (entry.getValue() instanceof Serializable) {
                    bundle.putSerializable(entry.getKey(), (Serializable) entry.getValue());
                } else {
                    Log.w("AdminUpdateBooking", "Value for key " + entry.getKey() + " is not serializable.");
                }
            }
            // Add status as "pending" if it's a new or updated booking
            bundle.putString("status", "pending");
        }

        intent.putExtras(bundle);
        startActivity(intent);
    }
}