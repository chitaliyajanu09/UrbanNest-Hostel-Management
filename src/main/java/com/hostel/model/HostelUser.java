package com.hostel.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDateTime;

@Entity
@Table(name="hostel_users")
public class HostelUser {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @NotBlank @Column(nullable=false) private String fullName;
 @Email @NotBlank @Column(nullable=false, unique=true) private String email;
 @NotBlank @Column(nullable=false) private String mobile;
 private String parentMobile;
 @NotBlank @Column(nullable=false) private String password;
 @Column(nullable=false) private String role = "STUDENT";
 private LocalDateTime createdAt = LocalDateTime.now();

 public Long getId(){return id;}
 public String getFullName(){return fullName;} public void setFullName(String v){fullName=v;}
 public String getEmail(){return email;} public void setEmail(String v){email=v;}
 public String getMobile(){return mobile;} public void setMobile(String v){mobile=v;}
 public String getParentMobile(){return parentMobile;} public void setParentMobile(String v){parentMobile=v;}
 public String getPassword(){return password;} public void setPassword(String v){password=v;}
 public String getRole(){return role;} public void setRole(String v){role=v;}
 public LocalDateTime getCreatedAt(){return createdAt;}
}
