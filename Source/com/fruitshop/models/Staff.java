package com.fruitshop.models;

import java.sql.Timestamp;

/**
 * Lớp đại diện cho Nhân viên
 * Tác giả: Nguyễn Thị Luật - 2212412
 */
public class Staff {
    private Integer id;
    private String fullName;
    private String phone;
    private String email;
    private String position;
    private double salary;
    private String hireDate;
    private Timestamp createdAt;

    // Constructor mặc định
    public Staff() {
        this.createdAt = new Timestamp(System.currentTimeMillis());
    }

    // Constructor đầy đủ
    public Staff(Integer id, String fullName, String phone, String email,
                 String position, double salary, String hireDate) {
        this.id = id;
        this.fullName = fullName;
        this.phone = phone;
        this.email = email;
        this.position = position;
        this.salary = salary;
        this.hireDate = hireDate;
        this.createdAt = new Timestamp(System.currentTimeMillis());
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

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public String getHireDate() {
        return hireDate;
    }

    public void setHireDate(String hireDate) {
        this.hireDate = hireDate;
    }

    public Timestamp getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Timestamp createdAt) {
        this.createdAt = createdAt;
    }

    @Override
    public String toString() {
        return String.format("%s - %s", fullName, position);
    }
}
