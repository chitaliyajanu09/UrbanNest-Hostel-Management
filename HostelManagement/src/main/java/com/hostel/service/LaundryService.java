package com.hostel.service;

import com.hostel.entity.LaundryOrder;
import com.hostel.entity.User;
import com.hostel.repository.LaundryOrderRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class LaundryService {

    private final LaundryOrderRepository laundryOrderRepository;

    public LaundryService(
            LaundryOrderRepository laundryOrderRepository) {
        this.laundryOrderRepository = laundryOrderRepository;
    }

    // Laundry item prices
    public double calculateBill(
            int shirtQty,
            int pantQty,
            int tshirtQty,
            int towelQty,
            int bedsheetQty) {

        return (shirtQty * 20.0)
                + (pantQty * 30.0)
                + (tshirtQty * 15.0)
                + (towelQty * 20.0)
                + (bedsheetQty * 40.0);
    }

    // Create new laundry order
    @Transactional
    public LaundryOrder createOrder(
            User user,
            int shirtQty,
            int pantQty,
            int tshirtQty,
            int towelQty,
            int bedsheetQty) {

        if (user == null) {
            throw new IllegalArgumentException("Student not found.");
        }

        if (shirtQty < 0 || pantQty < 0
                || tshirtQty < 0 || towelQty < 0
                || bedsheetQty < 0) {

            throw new IllegalArgumentException(
                    "Quantity cannot be negative.");
        }

        if (shirtQty > 100 || pantQty > 100
                || tshirtQty > 100 || towelQty > 100
                || bedsheetQty > 100) {

            throw new IllegalArgumentException(
                    "Maximum quantity allowed is 100 per item.");
        }

        int totalQuantity = shirtQty
                + pantQty
                + tshirtQty
                + towelQty
                + bedsheetQty;

        if (totalQuantity == 0) {
            throw new IllegalArgumentException(
                    "Please select at least one item.");
        }

        LaundryOrder order = new LaundryOrder();

        order.setUser(user);

        order.setShirtQty(shirtQty);
        order.setPantQty(pantQty);
        order.setTshirtQty(tshirtQty);
        order.setTowelQty(towelQty);
        order.setBedsheetQty(bedsheetQty);

        double total = calculateBill(
                shirtQty,
                pantQty,
                tshirtQty,
                towelQty,
                bedsheetQty
        );

        order.setTotalAmount(total);
        order.setOrderStatus("Received");
        order.setPaymentStatus("Pending");

        return laundryOrderRepository.save(order);
    }

    // Fetch orders belonging to a particular student
    public List<LaundryOrder> getStudentOrders(Long userId) {

        return laundryOrderRepository
                .findByUserIdOrderByCreatedAtDesc(userId);
    }

    // Fetch all orders for Admin
    public List<LaundryOrder> getAllOrders() {

        return laundryOrderRepository
                .findAllByOrderByCreatedAtDesc();
    }

    // Update laundry order status
    @Transactional
    public void updateOrderStatus(Long id, String status) {

        if (status == null
                || !List.of(
                        "Received",
                        "In Progress",
                        "Completed"
                ).contains(status)) {

            throw new IllegalArgumentException(
                    "Invalid order status.");
        }

        LaundryOrder order = laundryOrderRepository
                .findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Laundry order not found."));

        order.setOrderStatus(status);

        laundryOrderRepository.save(order);
    }

    // Update payment status
    @Transactional
    public void updatePaymentStatus(Long id, String status) {

        if (status == null
                || !List.of("Pending", "Paid").contains(status)) {

            throw new IllegalArgumentException(
                    "Invalid payment status.");
        }

        LaundryOrder order = laundryOrderRepository
                .findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Laundry order not found."));

        order.setPaymentStatus(status);

        laundryOrderRepository.save(order);
    }
}