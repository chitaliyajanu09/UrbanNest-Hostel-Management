package com.hostel.repository;

import com.hostel.entity.MessMenu;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MessMenuRepository extends JpaRepository<MessMenu, Long> {

    List<MessMenu> findAllByOrderByIdAsc();
}