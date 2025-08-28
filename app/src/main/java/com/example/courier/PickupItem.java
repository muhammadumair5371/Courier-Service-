package com.example.courier;

public class PickupItem {
    private String orderId;
    private String pickupAddress;
    private String pickupCity;
    private String deliveryAddress; // New field
    private String status;          // New field

    public PickupItem(String orderId, String pickupAddress, String pickupCity, String deliveryAddress, String status) {
        this.orderId = orderId;
        this.pickupAddress = pickupAddress;
        this.pickupCity = pickupCity;
        this.deliveryAddress = deliveryAddress;
        this.status = status;
    }

    public String getOrderId() {
        return orderId;
    }

    public String getPickupAddress() {
        return pickupAddress;
    }

    public String getPickupCity() {
        return pickupCity;
    }

    public String getDeliveryAddress() {
        return deliveryAddress;
    }

    public String getStatus() {
        return status;
    }
}
