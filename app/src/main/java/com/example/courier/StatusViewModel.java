package com.example.courier;

import androidx.lifecycle.ViewModel;

import java.util.ArrayList;
import java.util.List;

public class StatusViewModel extends ViewModel {
    public int currentStep = 0;  // Track the current step of progress
    public List<String> completedStatuses = new ArrayList<>();  // Completed statuses list
    public String currentStatus = "";  // Store the latest status
}
