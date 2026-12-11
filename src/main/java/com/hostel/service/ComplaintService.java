package com.hostel.service;

import com.hostel.entity.Complaint;
import com.hostel.entity.User;
import com.hostel.repository.ComplaintRepository;
import com.hostel.repository.UserRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Set;

@Service
public class ComplaintService {

    private final ComplaintRepository complaintRepository;
    private final UserRepository userRepository;
    private final SmsNotificationService smsNotificationService;

    private static final Set<String> CATEGORIES = Set.of(
            "ROOM",
            "MESS",
            "CLEANING",
            "LAUNDRY",
            "MAINTENANCE",
            "OTHER"
    );

    private static final Set<String> STATUSES = Set.of(
            "PENDING",
            "IN_PROGRESS",
            "RESOLVED",
            "REJECTED"
    );

    public ComplaintService(
            ComplaintRepository complaintRepository,
            UserRepository userRepository,
            SmsNotificationService smsNotificationService) {

        this.complaintRepository = complaintRepository;
        this.userRepository = userRepository;
        this.smsNotificationService = smsNotificationService;
    }

    // Create complaint
    public Complaint createComplaint(
            Long studentId,
            String category,
            String subject,
            String description) {

        User student = userRepository.findById(studentId)
                .orElseThrow(() ->
                        new IllegalArgumentException("Student not found"));

        if (category == null ||
                !CATEGORIES.contains(category.trim().toUpperCase())) {
            throw new IllegalArgumentException("Invalid category");
        }

        if (subject == null || subject.trim().isEmpty()
                || subject.trim().length() > 150) {
            throw new IllegalArgumentException("Invalid subject");
        }

        if (description == null || description.trim().isEmpty()
                || description.trim().length() > 5000) {
            throw new IllegalArgumentException("Invalid description");
        }

        Complaint complaint = new Complaint();

        complaint.setStudent(student);
        complaint.setCategory(category.trim().toUpperCase());
        complaint.setSubject(subject.trim());
        complaint.setDescription(description.trim());
        complaint.setStatus("PENDING");

        return complaintRepository.save(complaint);
    }

    // Get student complaints
    public List<Complaint> getStudentComplaints(Long studentId) {
        return complaintRepository
                .findByStudentIdOrderByCreatedAtDesc(studentId);
    }

    // Get all complaints for admin
    public List<Complaint> getAllComplaints() {
        return complaintRepository.findAllByOrderByCreatedAtDesc();
    }

    // Update complaint by admin
    @Transactional
    public void updateComplaint(
            Long complaintId,
            String status,
            String adminResponse) {

        Complaint complaint = complaintRepository.findById(complaintId)
                .orElseThrow(() ->
                        new IllegalArgumentException("Complaint not found"));

        String normalizedStatus =
                status == null ? "" : status.trim().toUpperCase();

        if (!STATUSES.contains(normalizedStatus)) {
            throw new IllegalArgumentException("Invalid status");
        }

        if (adminResponse != null && adminResponse.length() > 5000) {
            throw new IllegalArgumentException("Response is too long");
        }

        complaint.setStatus(normalizedStatus);

        complaint.setAdminResponse(
                adminResponse == null || adminResponse.trim().isEmpty()
                        ? null : adminResponse.trim()
        );

        complaintRepository.save(complaint);
        smsNotificationService.notifyStudentAndParent(complaint.getStudent(), "UrbanNest: Your complaint status is now " + normalizedStatus + ". Check your dashboard for details.");
    }
}