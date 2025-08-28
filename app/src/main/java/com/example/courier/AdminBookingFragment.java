package com.example.courier;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class AdminBookingFragment extends Fragment {
    private View addButton;  // Reference to the "Add" button
    private View updateButton;  // Reference to the "Update" button
    private View deleteButton;  // Reference to the "Delete" button

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_adminbooking, container, false);

        // Initialize the "Add" button
        addButton = view.findViewById(R.id.card_add);
        // Initialize the "Update" button
        updateButton = view.findViewById(R.id.card_update);
        // Initialize the "Delete" button
        deleteButton = view.findViewById(R.id.card_delete);

        // Set click listener for the "Add" button
        addButton.setOnClickListener(v -> {
            // Open BookingFormActivity when the "Add" button is clicked
            Intent intent = new Intent(getActivity(), BookingFormActivity.class);
            startActivity(intent);
        });

        // Set click listener for the "Update" button
        updateButton.setOnClickListener(v -> {
            // Open AdminUpdateBooking activity when the "Update" button is clicked
            Intent intent = new Intent(getActivity(), AdminUpdateBooking.class);
            startActivity(intent);
        });

        // Set click listener for the "Delete" button
        deleteButton.setOnClickListener(v -> {
            // Open AdminDeleteBooking activity when the "Delete" button is clicked
            Intent intent = new Intent(getActivity(), AdminDeleteBooking.class);
            startActivity(intent);
        });

        return view;
    }
}
