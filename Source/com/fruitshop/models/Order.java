package com.fruitshop.models;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

/**
 * Lớp đại diện cho Đơn hàng
 * Tác giả: Nguyễn Thị Luật - 2212412
 */
public class Order {
    private Integer id;
    private Integer customerId;
    private Integer staffId;
    private double totalAmount;
    private double discount;
    private double finalAmount;
    private String status;
    private String paymentMethod;
    private String notes;
    private Timestamp createdAt;
    private List<OrderDetail> details;

    // Constructor mặc định
    public Order() {
        this.status = "Hoàn thành";
        this.paymentMethod = "Tiền mặt";
        this.discount = 0;
        this.totalAmount = 0;
        this.finalAmount = 0;
        this.createdAt = new Timestamp(System.currentTimeMillis());
        this.details = new ArrayList<>();
    }

    // Constructor đầy đủ
    public Order(Integer id, Integer customerId, Integer staffId,
                 double totalAmount, double discount, double finalAmount,
                 String status, String paymentMethod, String notes) {
        this.id = id;
        this.customerId = customerId;
        this.staffId = staffId;
        this.totalAmount = totalAmount;
        this.discount = discount;
        this.finalAmount = finalAmount;
        this.status = status;
        this.paymentMethod = paymentMethod;
        this.notes = notes;
        this.createdAt = new Timestamp(System.currentTimeMillis());
        this.details = new ArrayList<>();
    }

    // Thêm chi tiết đơn hàng
    public void addDetail(OrderDetail detail) {
        this.details.add(detail);
        calculateTotal();
    }

    // Tính tổng tiền đơn hàng
    public double calculateTotal() {
        this.totalAmount = 0;
        for (OrderDetail detail : details) {
            this.totalAmount += detail.getSubtotal();
        }
        this.finalAmount = this.totalAmount - this.discount;
        return this.finalAmount;
    }

    // Getters và Setters
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Integer customerId) {
        this.customerId = customerId;
    }

    public Integer getStaffId() {
        return staffId;
    }

    public void setStaffId(Integer staffId) {
        this.staffId = staffId;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
        calculateTotal();
    }

    public double getFinalAmount() {
        return finalAmount;
    }

    public void setFinalAmount(double finalAmount) {
        this.finalAmount = finalAmount;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public Timestamp getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Timestamp createdAt) {
        this.createdAt = createdAt;
    }

    public List<OrderDetail> getDetails() {
        return details;
    }

    public void setDetails(List<OrderDetail> details) {
        this.details = details;
    }

    @Override
    public String toString() {
        return String.format("Đơn hàng #%d - %,.0f₫ - %s", id, finalAmount, status);
    }
}
