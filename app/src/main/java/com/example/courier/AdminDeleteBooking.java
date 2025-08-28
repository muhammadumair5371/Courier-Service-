package com.example.courier;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import com.google.firebase.firestore.QuerySnapshot;

public class AdminDeleteBooking extends AppCompatActivity {

    // Declare UI elements
    private EditText ackInput;
    private Button deleteButton;
    private FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.admin_delete_booking); // Attach XML layout

        // Initialize Firestore
        db = FirebaseFirestore.getInstance();

        // Initialize UI elements
        ackInput = findViewById(R.id.ackInput);
        deleteButton = findViewById(R.id.deleteButton);

        // Set button click listener
        deleteButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Get entered ID
                String enteredId = ackInput.getText().toString().trim();

                if (enteredId.isEmpty()) {
                    // Show error message if ID is not entered
                    Toast.makeText(AdminDeleteBooking.this, "Please enter a valid ID", Toast.LENGTH_SHORT).show();
                } else {
                    // Code to check if booking ID exists and delete
                    deleteBooking(enteredId);
                }
            }
        });
    }

    // Method to delete booking
    private void deleteBooking(String bookingId) {
        // Check if the booking ID exists in Firestore
        db.collection("bookings")
                .whereEqualTo("orderId", bookingId)
                .get()
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        QuerySnapshot documents = task.getResult();
                        if (documents != null && !documents.isEmpty()) {
                            // If document is found, delete it
                            for (QueryDocumentSnapshot document : documents) {
                                // Delete the document
                                document.getReference().delete()
                                        .addOnSuccessListener(aVoid -> {
                                            Toast.makeText(AdminDeleteBooking.this, "Booking ID " + bookingId + " deleted successfully", Toast.LENGTH_SHORT).show();
                                        })
                                        .addOnFailureListener(e -> {
                                            Toast.makeText(AdminDeleteBooking.this, "Failed to delete booking: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                                        });
                            }
                        } else {
                            // If no document is found
                            Toast.makeText(AdminDeleteBooking.this, "No booking found with this ID", Toast.LENGTH_SHORT).show();
                        }
                    } else {
                        // If there was an error in fetching the document
                        Toast.makeText(AdminDeleteBooking.this, "Error fetching document: " + task.getException(), Toast.LENGTH_SHORT).show();
                    }
                });
    }
}
