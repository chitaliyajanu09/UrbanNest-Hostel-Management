package com.hostel.service;

import com.hostel.entity.LeaveRequest;
import com.hostel.entity.ParentAccount;
import com.hostel.entity.User;
import com.hostel.repository.LeaveRequestRepository;
import com.hostel.repository.ParentAccountRepository;
import com.hostel.repository.UserRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
public class LeaveService {

    private final LeaveRequestRepository leaveRequestRepository;
    private final ParentAccountRepository parentAccountRepository;
    private final UserRepository userRepository;
    private final SmsNotificationService smsNotificationService;

    public LeaveService(
            LeaveRequestRepository leaveRequestRepository,
            ParentAccountRepository parentAccountRepository,
            UserRepository userRepository,
            SmsNotificationService smsNotificationService) {

        this.leaveRequestRepository = leaveRequestRepository;
        this.parentAccountRepository = parentAccountRepository;
        this.userRepository = userRepository;
        this.smsNotificationService = smsNotificationService;
    }

    // Student ki leave request create karna
    @Transactional
    public LeaveRequest applyLeave(
            Long studentId,
            LocalDate startDate,
            LocalDate returnDate,
            String reason,
            String destination,
            String emergencyContact) {

        User student = userRepository.findById(studentId)
                .orElseThrow(() ->
                        new IllegalArgumentException("Student not found."));

        if (startDate == null || returnDate == null) {
            throw new IllegalArgumentException("Leave dates are required.");
        }

        if (startDate.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException(
                    "Leave start date cannot be in the past.");
        }

        if (returnDate.isBefore(startDate)) {
            throw new IllegalArgumentException(
                    "Return date cannot be before the leave start date.");
        }

        if (reason == null || reason.isBlank()
                || destination == null || destination.isBlank()
                || emergencyContact == null || emergencyContact.isBlank()) {
            throw new IllegalArgumentException(
                    "Please fill in all required fields.");
        }

        LeaveRequest request = new LeaveRequest();
        request.setStudent(student);
        request.setStartDate(startDate);
        request.setReturnDate(returnDate);
        request.setReason(reason.trim());
        request.setDestination(destination.trim());
        request.setEmergencyContact(emergencyContact.trim());

        request.setParentStatus("PENDING");
        request.setAdminStatus("WAITING");

        LeaveRequest saved = leaveRequestRepository.save(request);
        smsNotificationService.notifyParent(student, "UrbanNest: A new leave request from " + student.getFullName() + " is waiting for your approval.");
        return saved;
    }

    // Student ki apni leave requests
    public List<LeaveRequest> getStudentLeaves(Long studentId) {
        return leaveRequestRepository
                .findByStudentIdOrderByCreatedAtDesc(studentId);
    }

    // Parent ke linked student ki pending requests
    public List<LeaveRequest> getParentPendingLeaves(Long parentId) {

        ParentAccount parent = parentAccountRepository.findById(parentId)
                .orElseThrow(() ->
                        new IllegalArgumentException("Parent not found."));

        return leaveRequestRepository
                .findByStudentIdAndParentStatusOrderByCreatedAtDesc(
                        parent.getStudent().getId(),
                        "PENDING");
    }

    // Parent ka decision
    @Transactional
    public void parentDecision(
            Long parentId,
            Long leaveId,
            String decision) {

        ParentAccount parent = parentAccountRepository.findById(parentId)
                .orElseThrow(() ->
                        new IllegalArgumentException("Parent not found."));

        LeaveRequest request = leaveRequestRepository.findById(leaveId)
                .orElseThrow(() ->
                        new IllegalArgumentException("Leave request not found."));

        // Parent sirf apne linked student ki request decide kar sakta hai.
        if (!request.getStudent().getId()
                .equals(parent.getStudent().getId())) {
            throw new IllegalArgumentException(
                    "You cannot access this student's leave request.");
        }

        if (!"PENDING".equals(request.getParentStatus())) {
            throw new IllegalArgumentException(
                    "This leave request has already been reviewed.");
        }

        if ("APPROVED".equals(decision)) {
            request.setParentStatus("APPROVED");
            request.setAdminStatus("PENDING");
        } else if ("REJECTED".equals(decision)) {
            request.setParentStatus("REJECTED");
            request.setAdminStatus("WAITING");
        } else {
            throw new IllegalArgumentException("Invalid parent decision.");
        }

        leaveRequestRepository.save(request);
        smsNotificationService.notifyStudentAndParent(request.getStudent(), "UrbanNest: Parent " + decision.toLowerCase() + " the leave request. Check your dashboard for details.");
    }

    // Admin ke liye parent-approved requests
    public List<LeaveRequest> getAdminPendingLeaves() {
        return leaveRequestRepository
                .findByParentStatusAndAdminStatusOrderByCreatedAtDesc(
                        "APPROVED", "PENDING");
    }

    // Admin ka final decision
    @Transactional
    public void adminDecision(Long leaveId, String decision) {

        LeaveRequest request = leaveRequestRepository.findById(leaveId)
                .orElseThrow(() ->
                        new IllegalArgumentException("Leave request not found."));

        if (!"APPROVED".equals(request.getParentStatus())
                || !"PENDING".equals(request.getAdminStatus())) {
            throw new IllegalArgumentException(
                    "This request is not awaiting admin approval.");
        }

        if ("APPROVED".equals(decision)) {
            request.setAdminStatus("APPROVED");
        } else if ("REJECTED".equals(decision)) {
            request.setAdminStatus("REJECTED");
        } else {
            throw new IllegalArgumentException("Invalid admin decision.");
        }

        leaveRequestRepository.save(request);
        smsNotificationService.notifyStudentAndParent(request.getStudent(), "UrbanNest: Admin " + decision.toLowerCase() + " your leave request. Check your dashboard for details.");
    }

    // Admin ko saari requests dikhana
    public List<LeaveRequest> getAllLeaves() {
        return leaveRequestRepository
                .findAllByOrderByCreatedAtDesc();
    }
}
