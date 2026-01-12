package com.jdbc.model;

import java.sql.Timestamp;

public class OrderModel {

    private int orderId;
    private int userId;
    private int restId;
    private Timestamp orderDate;
    private double totalAmount;        // ✔ must be double
    private String status;
    private String paymentMode;
    private String city;

    // Default constructor
    public OrderModel() {
    }

    // Full constructor
    public OrderModel(int orderId, int userId, int restId,
                      Timestamp orderDate, double totalAmount,
                      String status, String paymentMode, String city) {

        this.orderId = orderId;
        this.userId = userId;
        this.restId = restId;
        this.orderDate = orderDate;
        this.totalAmount = totalAmount;
        this.status = status;
        this.paymentMode = paymentMode;
        this.city = city;
    }

    // ---------- Getters & Setters ----------

    public int getOrderId() {
        return orderId;
    }

    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public int getRestId() {
        return restId;
    }

    public void setRestId(int restId) {
        this.restId = restId;
    }

    public Timestamp getOrderDate() {
        return orderDate;
    }

    public void setOrderDate(Timestamp orderDate) {
        this.orderDate = orderDate;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getPaymentMode() {
        return paymentMode;
    }

    public void setPaymentMode(String paymentMode) {
        this.paymentMode = paymentMode;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    // ---------- toString ----------

    @Override
    public String toString() {
        return "OrderModel [orderId=" + orderId +
                ", userId=" + userId +
                ", restId=" + restId +
                ", orderDate=" + orderDate +
                ", totalAmount=" + totalAmount +
                ", status=" + status +
                ", paymentMode=" + paymentMode +
                ", city=" + city + "]";
    }
}
