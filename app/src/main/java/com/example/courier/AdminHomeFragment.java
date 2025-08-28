package com.example.courier;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class AdminHomeFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_adminhome, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Find the card view for New Booked
        View cardNewBooked = view.findViewById(R.id.cardNewBooked);
        cardNewBooked.setOnClickListener(v -> {
            Intent intent = new Intent(getActivity(), AdminNewBooked.class);
            startActivity(intent);
        });

        // Find the card view for Delivered
        View cardDelivered = view.findViewById(R.id.cardDelivered);
        cardDelivered.setOnClickListener(v -> {
            Intent intent = new Intent(getActivity(), AdminDelivered.class);
            startActivity(intent);
        });

        // Find the card view for In Progress
        View cardProgress = view.findViewById(R.id.cardProgress);
        cardProgress.setOnClickListener(v -> {
            Intent intent = new Intent(getActivity(), AdminInProgress.class);
            startActivity(intent);
        });

        // Find the card view for Return
        View cardReturn = view.findViewById(R.id.cardReturn);
        cardReturn.setOnClickListener(v -> {
            Intent intent = new Intent(getActivity(), AdminReturn.class);
            startActivity(intent);
        });
    }
}
