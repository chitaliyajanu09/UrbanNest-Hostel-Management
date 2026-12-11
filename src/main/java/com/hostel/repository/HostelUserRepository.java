package com.hostel.repository;
import com.hostel.model.HostelUser;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
public interface HostelUserRepository extends JpaRepository<HostelUser,Long> {
 Optional<HostelUser> findByEmail(String email);
 boolean existsByEmail(String email);
 long countByRole(String role);
}
