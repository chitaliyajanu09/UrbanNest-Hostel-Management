package com.hostel.config;

import com.hostel.entity.User;
import com.hostel.repository.UserRepository;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class AdminDataInitializer {

    @Bean
    CommandLineRunner createAdmin(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder) {

        return args -> {

            String adminEmail = "admin@urbannest.com";

            // Check karo admin already exist karta hai ya nahi
            if (!userRepository.existsByEmail(adminEmail)) {

                User admin = new User();

                admin.setFullName("UrbanNest Admin");
                admin.setEmail(adminEmail);
                admin.setMobile("9999999999");

                // Password BCrypt se encrypt hoga
                admin.setPassword(
                    passwordEncoder.encode("admin123")
                );

                // Admin role
                admin.setRole("ADMIN");

                userRepository.save(admin);

                System.out.println(
                    "===================================="
                );

                System.out.println(
                    "UrbanNest Admin Created Successfully"
                );

                System.out.println(
                    "Email    : admin@urbannest.com"
                );

                System.out.println(
                    "Password : admin123"
                );

                System.out.println(
                    "Role     : ADMIN"
                );

                System.out.println(
                    "===================================="
                );
            }
        };
    }
}