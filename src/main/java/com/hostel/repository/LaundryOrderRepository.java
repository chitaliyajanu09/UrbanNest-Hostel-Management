package com.hostel.repository;

import com.hostel.entity.LaundryOrder;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LaundryOrderRepository
        extends JpaRepository<LaundryOrder, Long> {

    // Student ke apne laundry orders
    List<LaundryOrder> findByUserIdOrderByCreatedAtDesc(Long userId);

    // Admin ke liye sabhi laundry orders
    List<LaundryOrder> findAllByOrderByCreatedAtDesc();
}