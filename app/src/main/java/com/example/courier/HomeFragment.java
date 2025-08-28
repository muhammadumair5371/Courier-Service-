package com.example.courier;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.cardview.widget.CardView;

public class HomeFragment extends Fragment {

    private Button btnShipNow;
    private CardView cardBookShipment, cardTrackShipment, cardMyShipments;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View rootView = inflater.inflate(R.layout.fragment_home, container, false);

        // Button aur CardView ko initialize karna
        btnShipNow = rootView.findViewById(R.id.btn_ship_now);
        cardBookShipment = rootView.findViewById(R.id.card_book_shipment);
        cardTrackShipment = rootView.findViewById(R.id.card_track_shipment);
        cardMyShipments = rootView.findViewById(R.id.card_my_shipments);

        // Ship Now button click listener
        btnShipNow.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                loadBookingFragment();
            }
        });

        // "Book a Shipment" card click listener
        cardBookShipment.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                loadBookingFragment();
            }
        });

        // "Track your package" card click listener
        cardTrackShipment.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                loadTrackingFragment();
            }
        });

        // "My Shipments" card click listener
        cardMyShipments.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                loadOrdersFragment();
            }
        });

        return rootView;
    }

    // BookingFragment ko load karna aur HomeFragment ko close karna
    private void loadBookingFragment() {
        FragmentTransaction transaction = getFragmentManager().beginTransaction();
        transaction.replace(R.id.container, new BookingFragment());
        transaction.addToBackStack(null);
        transaction.commit();
    }

    // TrackingFragment ko load karna
    private void loadTrackingFragment() {
        FragmentTransaction transaction = getFragmentManager().beginTransaction();
        transaction.replace(R.id.container, new TrackingFragment());
        transaction.addToBackStack(null);
        transaction.commit();
    }

    // OrdersFragment ko load karna
    private void loadOrdersFragment() {
        FragmentTransaction transaction = getFragmentManager().beginTransaction();
        transaction.replace(R.id.container, new OrdersFragment());
        transaction.addToBackStack(null);
        transaction.commit();
    }
}
