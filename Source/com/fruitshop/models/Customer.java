package com.fruitshop.models;

import java.sql.Timestamp;

/**
 * Lớp đại diện cho Khách hàng
 * Tác giả: Nguyễn Thị Luật - 2212412
 */
public class Customer {
    private Integer id;
    private String fullName;
    private String phone;
    private String email;
    private String address;
    private int loyaltyPoints;
    private Timestamp createdAt;

    // Constructor mặc định
    public Customer() {
        this.loyaltyPoints = 0;
        this.createdAt = new Timestamp(System.currentTimeMillis());
    }

    // Constructor đầy đủ
    public Customer(Integer id, String fullName, String phone, 
                    String email, String address, int loyaltyPoints) {
        this.id = id;
        this.fullName = fullName;
        this.phone = phone;
        this.email = email;
        this.address = address;
        this.loyaltyPoints = loyaltyPoints;
        this.createdAt = new Timestamp(System.currentTimeMillis());
    }

    // Thêm điểm tích lũy
    public void addPoints(int points) {
        this.loyaltyPoints += points;
    }

    // Getters và Setters
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public int getLoyaltyPoints() {
        return loyaltyPoints;
    }

    public void setLoyaltyPoints(int loyaltyPoints) {
        this.loyaltyPoints = loyaltyPoints;
    }

    public Timestamp getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Timestamp createdAt) {
        this.createdAt = createdAt;
    }

    @Override
    public String toString() {
        return String.format("%s - %s", fullName, phone);
    }
}
