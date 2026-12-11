package com.hostel.service;
import com.hostel.repository.HostelUserRepository;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;
@Service
public class CustomUserDetailsService implements UserDetailsService {
 private final HostelUserRepository users;
 public CustomUserDetailsService(HostelUserRepository users){this.users=users;}
 @Override public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
  var u=users.findByEmail(email).orElseThrow(()->new UsernameNotFoundException("Account not found"));
  return User.withUsername(u.getEmail()).password(u.getPassword()).roles(u.getRole()).build();
 }
}
