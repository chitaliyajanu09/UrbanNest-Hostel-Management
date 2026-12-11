package com.hostel.service;

import com.hostel.entity.ParentAccount;
import com.hostel.entity.User;
import com.hostel.repository.ParentAccountRepository;
import com.hostel.repository.UserRepository;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class ParentService {

    private final ParentAccountRepository parentAccountRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public ParentService(
            ParentAccountRepository parentAccountRepository,
            UserRepository userRepository,
            PasswordEncoder passwordEncoder) {

        this.parentAccountRepository = parentAccountRepository;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // PARENT LOGIN
    public Optional<ParentAccount> login(String email, String password) {

        if (email == null || email.isBlank()
                || password == null || password.isBlank()) {
            return Optional.empty();
        }

        return parentAccountRepository
                .findByEmail(email.trim().toLowerCase())
                .filter(parent ->
                        passwordEncoder.matches(
                                password,
                                parent.getPassword()
                        )
                );
    }

    // FIND PARENT BY STUDENT ID
    public Optional<ParentAccount> findByStudentId(Long studentId) {

        if (studentId == null) {
            return Optional.empty();
        }

        return parentAccountRepository.findByStudentId(studentId);
    }

    // GET ALL PARENT ACCOUNTS
    public List<ParentAccount> getAllParentAccounts() {

        return parentAccountRepository.findAllByOrderByIdDesc();
    }

    // CREATE PARENT ACCOUNT
    @Transactional
    public ParentAccount createParentAccount(
            String parentName,
            String email,
            String password,
            String mobile,
            Long studentId) {

        if (parentName == null || parentName.isBlank()) {
            throw new IllegalArgumentException(
                    "Parent name is required."
            );
        }

        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException(
                    "Parent email is required."
            );
        }

        if (mobile == null || !mobile.trim().matches("[+]?[0-9]{10,13}")) {
            throw new IllegalArgumentException("Enter a valid parent mobile number.");
        }

        if (password == null || !password.matches("^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[^A-Za-z0-9]).{8,}$")) {
            throw new IllegalArgumentException("Password must be 8+ characters with uppercase, lowercase, number and special character.");
        }

        if (studentId == null) {
            throw new IllegalArgumentException(
                    "Please select a student."
            );
        }

        String cleanEmail = email.trim().toLowerCase();

        // CHECK DUPLICATE PARENT EMAIL
        if (parentAccountRepository.findByEmail(cleanEmail).isPresent()) {
            throw new IllegalArgumentException(
                    "This parent email is already registered."
            );
        }

        // FIND STUDENT
        User student = userRepository.findById(studentId)
                .orElseThrow(() ->
                        new IllegalArgumentException("Student not found.")
                );

        // VERIFY STUDENT ROLE
        if (student.getRole() == null
                || !"USER".equalsIgnoreCase(student.getRole())) {

            throw new IllegalArgumentException(
                    "Selected account is not a student."
            );
        }

        // CHECK EXISTING PARENT ACCOUNT
        if (parentAccountRepository.findByStudentId(studentId).isPresent()) {
            throw new IllegalArgumentException(
                    "This student already has a parent account."
            );
        }

        // CREATE PARENT ACCOUNT
        ParentAccount parent = new ParentAccount();

        parent.setParentName(parentName.trim());

        // DATABASE full_name COLUMN
        parent.setFullName(parentName.trim());

        parent.setEmail(cleanEmail);

        parent.setPassword(passwordEncoder.encode(password));
        parent.setMobile(mobile.trim());

        parent.setStudent(student);

        return parentAccountRepository.save(parent);
    }

    // DELETE PARENT ACCOUNT
    @Transactional
    public void deleteParentAccount(Long parentId) {

        if (parentId == null) {
            throw new IllegalArgumentException(
                    "Parent ID is required."
            );
        }

        ParentAccount parent = parentAccountRepository.findById(parentId)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Parent account not found."
                        )
                );

        parentAccountRepository.delete(parent);
    }
}