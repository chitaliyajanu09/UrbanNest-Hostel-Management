package com.hostel.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "laundry_orders")
public class LaundryOrder {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    private int shirtQty;
    private int pantQty;
    private int tshirtQty;
    private int towelQty;
    private int bedsheetQty;

    private double totalAmount;

    private String orderStatus = "Received";

    private String paymentStatus = "Pending";

    private LocalDateTime createdAt = LocalDateTime.now();

    public LaundryOrder() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public int getShirtQty() {
        return shirtQty;
    }

    public void setShirtQty(int shirtQty) {
        this.shirtQty = shirtQty;
    }

    public int getPantQty() {
        return pantQty;
    }

    public void setPantQty(int pantQty) {
        this.pantQty = pantQty;
    }

    public int getTshirtQty() {
        return tshirtQty;
    }

    public void setTshirtQty(int tshirtQty) {
        this.tshirtQty = tshirtQty;
    }

    public int getTowelQty() {
        return towelQty;
    }

    public void setTowelQty(int towelQty) {
        this.towelQty = towelQty;
    }

    public int getBedsheetQty() {
        return bedsheetQty;
    }

    public void setBedsheetQty(int bedsheetQty) {
        this.bedsheetQty = bedsheetQty;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public String getOrderStatus() {
        return orderStatus;
    }

    public void setOrderStatus(String orderStatus) {
        this.orderStatus = orderStatus;
    }

    public String getPaymentStatus() {
        return paymentStatus;
    }

    public void setPaymentStatus(String paymentStatus) {
        this.paymentStatus = paymentStatus;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}