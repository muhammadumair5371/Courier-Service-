package com.example.courier;
public class OrdersItem {
    private String orderId;
    private String pickupAddress;
    private String pickupCity;
    private String targetCity;
    private String status;  // Added status field

    public OrdersItem(String orderId, String pickupAddress, String pickupCity, String targetCity, String status) {
        this.orderId = orderId;
        this.pickupAddress = pickupAddress;
        this.pickupCity = pickupCity;
        this.targetCity = targetCity;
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

    public String getTargetCity() {
        return targetCity;
    }

    public String getStatus() {
        return status;
    }
}
