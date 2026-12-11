package com.hostel.service;

import com.hostel.entity.MessMenu;
import com.hostel.repository.MessMenuRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MessService {

    private final MessMenuRepository messMenuRepository;

    public MessService(MessMenuRepository messMenuRepository) {
        this.messMenuRepository = messMenuRepository;
    }

    // ==========================
    // GET ALL MENU
    // ==========================

    public List<MessMenu> getAllMenus() {
        return messMenuRepository.findAllByOrderByIdAsc();
    }


    // ==========================
    // ADD MENU
    // ==========================

    public MessMenu addMenu(MessMenu menu) {
        return messMenuRepository.save(menu);
    }


    // ==========================
    // UPDATE MENU
    // ==========================

    public MessMenu updateMenu(MessMenu menu) {
        return messMenuRepository.save(menu);
    }


    // ==========================
    // DELETE MENU
    // ==========================

    public void deleteMenu(Long id) {
        messMenuRepository.deleteById(id);
    }


    // ==========================
    // GET MENU BY ID
    // ==========================

    public MessMenu getMenuById(Long id) {
        return messMenuRepository
                .findById(id)
                .orElse(null);
    }
}