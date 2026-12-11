package com.hostel.repository;

import com.hostel.entity.Fee;
import com.hostel.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FeeRepository extends JpaRepository<Fee, Long> {

    List<Fee> findByUser(User user);

}