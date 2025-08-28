package com.example.courier;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

public class StatusHistoryFragment extends Fragment {

    private ProgressBar progressBar;
    private LinearLayout statusHistoryList;
    private StatusViewModel statusViewModel;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_status_history, container, false);

        // Initialize Views
        progressBar = view.findViewById(R.id.progress_bar);
        statusHistoryList = view.findViewById(R.id.status_history_list);

        // Initialize ViewModel
        statusViewModel = new ViewModelProvider(requireActivity()).get(StatusViewModel.class);

        // Update the UI with current progress and statuses
        updateUI();

        return view;
    }

    private void updateUI() {
        // Set the progress bar value (based on the current step)
        int progressPercentage = (statusViewModel.currentStep * 20);
        progressBar.setProgress(progressPercentage);

        // Clear existing history list
        statusHistoryList.removeAllViews();

        // Display completed statuses from the ViewModel
        for (String status : statusViewModel.completedStatuses) {
            TextView statusView = new TextView(getContext());
            statusView.setText(status);
            statusView.setTextSize(16);
            statusView.setPadding(8, 8, 8, 8);
            statusHistoryList.addView(statusView);
        }

        // Optionally, show the latest status (the one that was just added)
        if (!statusViewModel.completedStatuses.isEmpty()) {
            TextView latestStatusView = new TextView(getContext());
            latestStatusView.setText("Latest Status: " + statusViewModel.completedStatuses.get(statusViewModel.completedStatuses.size() - 1));
            latestStatusView.setTextSize(18);
            latestStatusView.setPadding(8, 8, 8, 8);
            latestStatusView.setTextColor(getResources().getColor(android.R.color.holo_red_dark));
            statusHistoryList.addView(latestStatusView);
        }
    }
}
