package com.hostel.repository;

import com.hostel.entity.LeaveRequest;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LeaveRequestRepository
        extends JpaRepository<LeaveRequest, Long> {

    List<LeaveRequest> findByStudentIdOrderByCreatedAtDesc(Long studentId);

    List<LeaveRequest> findAllByOrderByCreatedAtDesc();

    List<LeaveRequest> findByStudentIdAndParentStatusOrderByCreatedAtDesc(
            Long studentId, String parentStatus);

    List<LeaveRequest> findByParentStatusAndAdminStatusOrderByCreatedAtDesc(
            String parentStatus, String adminStatus);
}