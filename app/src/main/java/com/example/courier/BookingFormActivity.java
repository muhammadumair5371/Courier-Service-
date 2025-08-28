package com.example.courier;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.firestore.FirebaseFirestore;

import java.util.HashMap;
import java.util.Map;

public class BookingFormActivity extends AppCompatActivity {

    private EditText etPickupCity, etPickupName, etPickupPhone, etPickupAddress;
    private EditText etDeliveryName, etDeliveryAddress, etDeliveryPhone, etDeliveryCity;
    private EditText etItemDetail, etWeight, etCodAmount, etOrderId;
    private Button btnSubmit;
    private FirebaseFirestore db;
    private Map<String, Object> bookingData;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_booking_form);

        // Initialize Firebase Firestore
        db = FirebaseFirestore.getInstance();
        bookingData = new HashMap<>();

        // Retrieve data from Intent
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            for (String key : extras.keySet()) {
                Object value = extras.get(key);
                bookingData.put(key, value);
            }
        }

        // Initialize form fields
        etPickupCity = findViewById(R.id.et_pickup_city);
        etPickupName = findViewById(R.id.et_pickup_name);
        etPickupPhone = findViewById(R.id.et_pickup_phone);
        etPickupAddress = findViewById(R.id.et_pickup_address);

        etDeliveryName = findViewById(R.id.et_delivery_name);
        etDeliveryAddress = findViewById(R.id.et_delivery_address);
        etDeliveryPhone = findViewById(R.id.et_delivery_phone);
        etDeliveryCity = findViewById(R.id.et_delivery_city);

        etItemDetail = findViewById(R.id.et_item_detail);
        etWeight = findViewById(R.id.et_weight);
        etCodAmount = findViewById(R.id.et_cod_amount);
        etOrderId = findViewById(R.id.et_order_id);

        btnSubmit = findViewById(R.id.btn_submit);

        // Populate form if data is available
        if (!bookingData.isEmpty()) {
            populateForm();
        }

        // Disable button initially
        btnSubmit.setEnabled(false);

        // Add TextWatcher for Order ID field
        etOrderId.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) { }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) { }

            @Override
            public void afterTextChanged(Editable s) {
                String orderId = s.toString().trim();
                if (!orderId.isEmpty()) {
                    checkOrderId(orderId);
                } else {
                    etOrderId.setError(null);
                    btnSubmit.setEnabled(false);
                }
            }
        });

        // Add TextWatcher for Pickup and Delivery phone number fields
        etPickupPhone.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) { }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) { }

            @Override
            public void afterTextChanged(Editable s) {
                String pickupPhone = s.toString().trim();
                if (pickupPhone.length() != 11) {
                    etPickupPhone.setError("Phone number must be 11 digits.");
                    btnSubmit.setEnabled(false);
                } else {
                    etPickupPhone.setError(null);
                    if (etDeliveryPhone.getText().toString().length() == 11) {
                        btnSubmit.setEnabled(true);
                    }
                }
            }
        });

        etDeliveryPhone.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) { }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) { }

            @Override
            public void afterTextChanged(Editable s) {
                String deliveryPhone = s.toString().trim();
                if (deliveryPhone.length() != 11) {
                    etDeliveryPhone.setError("Phone number must be 11 digits.");
                    btnSubmit.setEnabled(false);
                } else {
                    etDeliveryPhone.setError(null);
                    if (etPickupPhone.getText().toString().length() == 11) {
                        btnSubmit.setEnabled(true);
                    }
                }
            }
        });

        // Set button click listener
        btnSubmit.setOnClickListener(v -> {
            if (validateAddresses()) {
                submitForm();
            }
        });
    }

    private void populateForm() {
        // Populate fields from bookingData
        etPickupCity.setText((String) bookingData.get("pickupCity"));
        etPickupName.setText((String) bookingData.get("pickupName"));
        etPickupPhone.setText((String) bookingData.get("pickupPhone"));
        etPickupAddress.setText((String) bookingData.get("pickupAddress"));

        etDeliveryName.setText((String) bookingData.get("deliveryName"));
        etDeliveryAddress.setText((String) bookingData.get("deliveryAddress"));
        etDeliveryPhone.setText((String) bookingData.get("deliveryPhone"));
        etDeliveryCity.setText((String) bookingData.get("deliveryCity"));

        etItemDetail.setText((String) bookingData.get("itemDetail"));
        etWeight.setText((String) bookingData.get("weight"));

        // Handling the conversion of codAmount if it is a Double
        Object codAmountObj = bookingData.get("codAmount");
        if (codAmountObj instanceof Double) {
            etCodAmount.setText(String.valueOf(codAmountObj)); // Convert Double to String
        } else if (codAmountObj instanceof String) {
            etCodAmount.setText((String) codAmountObj); // Already a String, no need to convert
        }

        etOrderId.setText((String) bookingData.get("orderId"));
    }

    private void checkOrderId(String orderId) {
        db.collection("bookings")
                .document(orderId)
                .get()
                .addOnSuccessListener(documentSnapshot -> {
                    if (documentSnapshot.exists()) {
                        // Order ID exists
                        etOrderId.setError("Order ID already exists. Please use a different ID.");
                        btnSubmit.setEnabled(false);
                    } else {
                        // Order ID does not exist
                        etOrderId.setError(null);
                        btnSubmit.setEnabled(true);
                    }
                })
                .addOnFailureListener(e -> {
                    Toast.makeText(this, "Error checking Order ID: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                });
    }

    private boolean validateAddresses() {
        String pickupAddress = etPickupAddress.getText().toString().trim();
        String deliveryAddress = etDeliveryAddress.getText().toString().trim();

        if (pickupAddress.equals(deliveryAddress)) {
            // If pickup and delivery address are the same, show error and return false
            etDeliveryAddress.setError("Pickup and Delivery address cannot be the same.");
            return false;
        } else {
            etDeliveryAddress.setError(null); // Clear error if addresses are different
            return true;
        }
    }

    private void submitForm() {
        String pickupCity = etPickupCity.getText().toString();
        String pickupName = etPickupName.getText().toString();
        String pickupPhone = etPickupPhone.getText().toString();
        String pickupAddress = etPickupAddress.getText().toString();

        String deliveryName = etDeliveryName.getText().toString();
        String deliveryAddress = etDeliveryAddress.getText().toString();
        String deliveryPhone = etDeliveryPhone.getText().toString();
        String deliveryCity = etDeliveryCity.getText().toString();

        String itemDetail = etItemDetail.getText().toString();
        String weight = etWeight.getText().toString();
        String codAmountString = etCodAmount.getText().toString();
        String orderId = etOrderId.getText().toString();

        // Convert codAmount to Double
        double codAmount = Double.parseDouble(codAmountString);

        // Prepare booking data
        Map<String, Object> booking = new HashMap<>();
        booking.put("pickupCity", pickupCity);
        booking.put("pickupName", pickupName);
        booking.put("pickupPhone", pickupPhone);
        booking.put("pickupAddress", pickupAddress);

        booking.put("deliveryName", deliveryName);
        booking.put("deliveryAddress", deliveryAddress);
        booking.put("deliveryPhone", deliveryPhone);
        booking.put("deliveryCity", deliveryCity);

        booking.put("itemDetail", itemDetail);
        booking.put("weight", weight);
        booking.put("codAmount", codAmount);
        booking.put("orderId", orderId);

        booking.put("status", "pending");

        // Save to Firestore
        db.collection("bookings")
                .document(orderId)
                .set(booking)
                .addOnSuccessListener(aVoid -> {
                    Toast.makeText(this, "Booking added successfully!", Toast.LENGTH_SHORT).show();
                    clearForm(); // Clear form after successful submission
                })
                .addOnFailureListener(e -> {
                    Toast.makeText(this, "Error submitting form: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                });
    }

    private void clearForm() {
        etPickupCity.setText("");
        etPickupName.setText("");
        etPickupPhone.setText("");
        etPickupAddress.setText("");

        etDeliveryName.setText("");
        etDeliveryAddress.setText("");
        etDeliveryPhone.setText("");
        etDeliveryCity.setText("");

        etItemDetail.setText("");
        etWeight.setText("");
        etCodAmount.setText("");
        etOrderId.setText("");
    }
}
