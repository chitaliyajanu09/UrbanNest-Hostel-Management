package com.hostel.repository;

import com.hostel.entity.ParentAccount;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ParentAccountRepository extends JpaRepository<ParentAccount, Long> {

    // Email se parent account find karne ke liye
    Optional<ParentAccount> findByEmail(String email);

    // Student ID se linked parent account find karne ke liye
    Optional<ParentAccount> findByStudentId(Long studentId);

    // Saare parent accounts latest ID ke order mein lane ke liye
    List<ParentAccount> findAllByOrderByIdDesc();

}