package com.hostel.service;

import com.hostel.dto.LoginRequest;
import com.hostel.dto.RegisterRequest;
import com.hostel.entity.User;
import com.hostel.repository.UserRepository;

import jakarta.servlet.http.HttpSession;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthService(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder) {

        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }


    // ==============================
    // REGISTER
    // ==============================

    public String register(RegisterRequest request) {

        if (request.getPassword() == null || !request.getPassword().matches("^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[^A-Za-z0-9]).{8,}$")) {
            return "Password must be 8+ characters and include uppercase, lowercase, number and special character";
        }

        if (userRepository.existsByEmail(request.getEmail())) {
            return "Email already registered";
        }

        if (!request.getPassword()
                .equals(request.getConfirmPassword())) {

            return "Password and Confirm Password do not match";
        }

        User user = new User();

        user.setFullName(request.getFullName());
        user.setEmail(request.getEmail());
        user.setMobile(request.getMobile());

        user.setPassword(
                passwordEncoder.encode(request.getPassword())
        );

        // Normal registration = USER
        user.setRole("USER");

        userRepository.save(user);

        return "Registration successful";
    }


    // ==============================
    // LOGIN
    // ==============================

    public String login(
            LoginRequest request,
            HttpSession session) {

        User user = userRepository
                .findByEmail(request.getEmail())
                .orElse(null);

        // User not found
        if (user == null) {
            return "Invalid email or password";
        }

        // Password check
        if (!passwordEncoder.matches(
                request.getPassword(),
                user.getPassword())) {

            return "Invalid email or password";
        }


        // ==============================
        // SAVE USER IN SESSION
        // ==============================

        session.setAttribute(
                "userId",
                user.getId()
        );

        session.setAttribute(
                "userName",
                user.getFullName()
        );

        session.setAttribute(
                "userEmail",
                user.getEmail()
        );

        session.setAttribute(
                "userMobile",
                user.getMobile()
        );

        session.setAttribute(
                "userRole",
                user.getRole()
        );


        // ==============================
        // ROLE BASED RESPONSE
        // ==============================

        if ("ADMIN".equalsIgnoreCase(user.getRole())) {

            return "ADMIN_LOGIN_SUCCESS";

        } else {

            return "USER_LOGIN_SUCCESS";
        }
    }
}