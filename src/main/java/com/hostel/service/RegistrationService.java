package com.hostel.service;
import com.hostel.model.HostelUser;
import com.hostel.repository.HostelUserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.regex.Pattern;
@Service
public class RegistrationService {
 private final HostelUserRepository users; private final PasswordEncoder encoder;
 public RegistrationService(HostelUserRepository users, PasswordEncoder encoder){this.users=users;this.encoder=encoder;}
 public void register(HostelUser user, String confirmPassword) {
  if(users.existsByEmail(user.getEmail())) throw new IllegalArgumentException("This email is already registered.");
  if(!user.getPassword().equals(confirmPassword)) throw new IllegalArgumentException("Passwords do not match.");
  if(!Pattern.matches("^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[^A-Za-z0-9]).{8,}$",user.getPassword()))
   throw new IllegalArgumentException("Password must be 8+ characters with uppercase, lowercase, number and special character.");
  user.setPassword(encoder.encode(user.getPassword()));
  user.setRole("STUDENT");
  users.save(user);
 }
}
