package com.example.courier;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.cardview.widget.CardView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

public class BookingFragment extends Fragment {

    private CardView cardOverland, cardEconomy, cardOvernight;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View rootView = inflater.inflate(R.layout.fragment_booking, container, false);

        // Initialize the CardViews
        cardOverland = rootView.findViewById(R.id.card_overland);
        cardEconomy = rootView.findViewById(R.id.card_economy);
        cardOvernight = rootView.findViewById(R.id.card_overnight);

        // Set click listeners for each card
        cardOverland.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openBookingForm("Overland");
            }
        });

        cardEconomy.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openBookingForm("Economy");
            }
        });

        cardOvernight.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openBookingForm("Overnight");
            }
        });

        return rootView;
    }

    // Open Booking Form with the selected service type
    private void openBookingForm(String serviceType) {
        Intent intent = new Intent(getActivity(), BookingFormActivity.class);
        intent.putExtra("SERVICE_TYPE", serviceType);
        startActivity(intent);
    }
}
