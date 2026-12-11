package com.hostel.repository;

import com.hostel.entity.IssuedBook;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface IssuedBookRepository
        extends JpaRepository<IssuedBook, Long> {

    List<IssuedBook> findByStudentEmailAndStatus(
            String studentEmail,
            String status
    );
}