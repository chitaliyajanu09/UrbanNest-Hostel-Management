package com.hostel.repository;

import com.hostel.entity.Complaint;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ComplaintRepository extends JpaRepository<Complaint, Long> {

    // Student ki complaints
    List<Complaint> findByStudentIdOrderByCreatedAtDesc(Long studentId);

    // Admin ke liye saari complaints
    List<Complaint> findAllByOrderByCreatedAtDesc();
}