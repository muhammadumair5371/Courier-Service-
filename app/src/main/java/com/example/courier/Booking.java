package com.example.courier;

public class Booking {
    public String orderId, pickupCity, deliveryCity, status;

    public Booking() {
        // Firebase ke liye ek empty constructor zaruri hota hai
    }

    public Booking(String orderId, String pickupCity, String deliveryCity, String status) {
        this.orderId = orderId;
        this.pickupCity = pickupCity;
        this.deliveryCity = deliveryCity;
        this.status = status;
    }
}

