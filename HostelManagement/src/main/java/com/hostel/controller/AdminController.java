package com.hostel.controller;

import com.hostel.entity.Book;
import com.hostel.entity.Fee;
import com.hostel.entity.MessMenu;
import com.hostel.entity.Room;
import com.hostel.entity.User;

import com.hostel.repository.UserRepository;

import com.hostel.service.BookService;
import com.hostel.service.FeeService;
import com.hostel.service.MessService;
import com.hostel.service.RoomService;
import com.hostel.service.LaundryService;
import com.hostel.service.LeaveService;
import com.hostel.service.ComplaintService;
import com.hostel.service.ParentService;

import jakarta.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/api/admin")
public class AdminController {

    private final BookService bookService;
    private final UserRepository userRepository;
    private final RoomService roomService;
    private final FeeService feeService;
    private final MessService messService;
    private final LaundryService laundryService;
    private final LeaveService leaveService;
    private final ComplaintService complaintService;
    private final ParentService parentService;

    // CONSTRUCTOR
    public AdminController(
            BookService bookService,
            UserRepository userRepository,
            RoomService roomService,
            FeeService feeService,
            MessService messService,
            LaundryService laundryService,
            LeaveService leaveService,
            ComplaintService complaintService,
            ParentService parentService) {

        this.bookService = bookService;
        this.userRepository = userRepository;
        this.roomService = roomService;
        this.feeService = feeService;
        this.messService = messService;
        this.laundryService = laundryService;
        this.leaveService = leaveService;
        this.complaintService = complaintService;
        this.parentService = parentService;
    }

    // =====================================================
    // ADMIN DASHBOARD
    // =====================================================

    @GetMapping("/dashboard")
    public String dashboard(HttpSession session, Model model) {

        if (!isAdmin(session)) {
            return "redirect:/api/auth/login";
        }

        List<User> allUsers = userRepository.findAll();

        long totalStudents = allUsers.stream()
                .filter(user -> user.getRole() != null
                        && "USER".equalsIgnoreCase(user.getRole()))
                .count();

        long totalRooms = roomService.getAllRooms().size();
        long totalBooks = bookService.getAllBooks().size();

        model.addAttribute("userName", session.getAttribute("userName"));
        model.addAttribute("totalStudents", totalStudents);
        model.addAttribute("totalRooms", totalRooms);
        model.addAttribute("totalBooks", totalBooks);

        return "admin-dashboard";
    }

    // =====================================================
    // STUDENTS
    // =====================================================

    @GetMapping("/students")
    public String students(HttpSession session, Model model) {

        if (!isAdmin(session)) {
            return "redirect:/api/auth/login";
        }

        List<User> students = userRepository.findAll().stream()
                .filter(user -> user.getRole() != null
                        && "USER".equalsIgnoreCase(user.getRole()))
                .toList();

        model.addAttribute("students", students);

        return "admin-students";
    }

    // DELETE STUDENT
    @PostMapping("/students/delete/{id}")
    public String deleteStudent(
            @PathVariable Long id,
            HttpSession session) {

        if (!isAdmin(session)) {
            return "redirect:/api/auth/login";
        }

        User user = userRepository.findById(id).orElse(null);

        if (user != null
                && user.getRole() != null
                && "USER".equalsIgnoreCase(user.getRole())) {

            Room room = user.getRoom();

            if (room != null) {
                if (room.getOccupiedBeds() > 0) {
                    room.setOccupiedBeds(room.getOccupiedBeds() - 1);
                }

                roomService.updateRoom(room);
            }

            userRepository.deleteById(id);
        }

        return "redirect:/api/admin/students";
    }

    // VIEW STUDENT
    @GetMapping("/students/view/{id}")
    public String viewStudent(
            @PathVariable Long id,
            HttpSession session,
            Model model) {

        if (!isAdmin(session)) {
            return "redirect:/api/auth/login";
        }

        User student = userRepository.findById(id).orElse(null);

        if (student == null
                || student.getRole() == null
                || !"USER".equalsIgnoreCase(student.getRole())) {

            return "redirect:/api/admin/students";
        }

        model.addAttribute("student", student);

        return "admin-student-view";
    }

    // ASSIGN ROOM PAGE
    @GetMapping("/students/assign-room/{id}")
    public String assignRoomPage(
            @PathVariable Long id,
            HttpSession session,
            Model model) {

        if (!isAdmin(session)) {
            return "redirect:/api/auth/login";
        }

        User student = userRepository.findById(id).orElse(null);

        if (student == null
                || student.getRole() == null
                || !"USER".equalsIgnoreCase(student.getRole())) {

            return "redirect:/api/admin/students";
        }

        model.addAttribute("student", student);
        model.addAttribute("rooms", roomService.getAllRooms());

        return "admin-assign-room";
    }

    // ASSIGN ROOM
    @PostMapping("/students/assign-room/{studentId}")
    public String assignRoom(
            @PathVariable Long studentId,
            @RequestParam Long roomId,
            HttpSession session) {

        if (!isAdmin(session)) {
            return "redirect:/api/auth/login";
        }

        User student = userRepository.findById(studentId).orElse(null);

        if (student == null
                || student.getRole() == null
                || !"USER".equalsIgnoreCase(student.getRole())) {

            return "redirect:/api/admin/students";
        }

        Room newRoom = roomService.getRoomById(roomId);

        if (newRoom == null) {
            return "redirect:/api/admin/students";
        }

        Room oldRoom = student.getRoom();

        if (oldRoom != null && oldRoom.getId().equals(newRoom.getId())) {
            return "redirect:/api/admin/students";
        }

        if (newRoom.getAvailableBeds() <= 0) {
            return "redirect:/api/admin/students/assign-room/"
                    + studentId + "?error=full";
        }

        if (oldRoom != null) {
            if (oldRoom.getOccupiedBeds() > 0) {
                oldRoom.setOccupiedBeds(oldRoom.getOccupiedBeds() - 1);
            }

            roomService.updateRoom(oldRoom);
        }

        newRoom.setOccupiedBeds(newRoom.getOccupiedBeds() + 1);
        roomService.updateRoom(newRoom);

        student.setRoom(newRoom);
        userRepository.save(student);

        return "redirect:/api/admin/students";
    }

    // =====================================================
    // LIBRARY
    // =====================================================

    @GetMapping("/library")
    public String library(HttpSession session, Model model) {

        if (!isAdmin(session)) {
            return "redirect:/api/auth/login";
        }

        model.addAttribute("books", bookService.getAllBooks());

        return "admin-library";
    }

    @GetMapping("/library/add")
    public String addBookPage(HttpSession session, Model model) {

        if (!isAdmin(session)) {
            return "redirect:/api/auth/login";
        }

        model.addAttribute("book", new Book());

        return "admin-add-book";
    }

    @PostMapping("/library/add")
    public String addBook(
            @ModelAttribute Book book,
            HttpSession session) {

        if (!isAdmin(session)) {
            return "redirect:/api/auth/login";
        }

        book.setAvailableCopies(book.getTotalCopies());
        bookService.addBook(book);

        return "redirect:/api/admin/library";
    }

    @GetMapping("/library/delete/{id}")
    public String deleteBook(
            @PathVariable Long id,
            HttpSession session) {

        if (!isAdmin(session)) {
            return "redirect:/api/auth/login";
        }

        try {
            bookService.deleteBook(id);
        } catch (Exception e) {
            System.out.println("Book delete error: " + e.getMessage());
        }

        return "redirect:/api/admin/library";
    }

    // =====================================================
    // ROOMS
    // =====================================================

    @GetMapping("/rooms")
    public String rooms(HttpSession session, Model model) {

        if (!isAdmin(session)) {
            return "redirect:/api/auth/login";
        }

        model.addAttribute("rooms", roomService.getAllRooms());

        return "admin-rooms";
    }

    @GetMapping("/rooms/add")
    public String addRoomPage(HttpSession session, Model model) {

        if (!isAdmin(session)) {
            return "redirect:/api/auth/login";
        }

        model.addAttribute("room", new Room());

        return "admin-add-room";
    }

    @PostMapping("/rooms/add")
    public String addRoom(
            @ModelAttribute Room room,
            HttpSession session) {

        if (!isAdmin(session)) {
            return "redirect:/api/auth/login";
        }

        roomService.addRoom(room);

        return "redirect:/api/admin/rooms";
    }

    @GetMapping("/rooms/edit/{id}")
    public String editRoomPage(
            @PathVariable Long id,
            HttpSession session,
            Model model) {

        if (!isAdmin(session)) {
            return "redirect:/api/auth/login";
        }

        Room room = roomService.getRoomById(id);

        if (room == null) {
            return "redirect:/api/admin/rooms";
        }

        model.addAttribute("room", room);

        return "admin-edit-room";
    }

    @PostMapping("/rooms/edit/{id}")
    public String updateRoom(
            @PathVariable Long id,
            @ModelAttribute Room room,
            HttpSession session) {

        if (!isAdmin(session)) {
            return "redirect:/api/auth/login";
        }

        Room existingRoom = roomService.getRoomById(id);

        if (existingRoom == null) {
            return "redirect:/api/admin/rooms";
        }

        existingRoom.setRoomNumber(room.getRoomNumber());
        existingRoom.setRoomType(room.getRoomType());
        existingRoom.setCapacity(room.getCapacity());
        existingRoom.setOccupiedBeds(room.getOccupiedBeds());

        roomService.updateRoom(existingRoom);

        return "redirect:/api/admin/rooms";
    }

    @GetMapping("/rooms/delete/{id}")
    public String deleteRoom(
            @PathVariable Long id,
            HttpSession session) {

        if (!isAdmin(session)) {
            return "redirect:/api/auth/login";
        }

        try {
            roomService.deleteRoom(id);
        } catch (Exception e) {
            System.out.println("Room delete error: " + e.getMessage());
        }

        return "redirect:/api/admin/rooms";
    }

    // =====================================================
    // MESS MANAGEMENT
    // =====================================================

    @GetMapping("/mess")
    public String mess(HttpSession session, Model model) {

        if (!isAdmin(session)) {
            return "redirect:/api/auth/login";
        }

        model.addAttribute("menus", messService.getAllMenus());

        return "admin-mess";
    }

    @GetMapping("/mess/add")
    public String addMessPage(HttpSession session, Model model) {

        if (!isAdmin(session)) {
            return "redirect:/api/auth/login";
        }

        model.addAttribute("menu", new MessMenu());

        return "admin-add-mess";
    }

    @PostMapping("/mess/add")
    public String addMess(
            @ModelAttribute MessMenu menu,
            HttpSession session) {

        if (!isAdmin(session)) {
            return "redirect:/api/auth/login";
        }

        messService.addMenu(menu);

        return "redirect:/api/admin/mess";
    }

    @GetMapping("/mess/edit/{id}")
    public String editMessPage(
            @PathVariable Long id,
            HttpSession session,
            Model model) {

        if (!isAdmin(session)) {
            return "redirect:/api/auth/login";
        }

        MessMenu menu = messService.getMenuById(id);

        if (menu == null) {
            return "redirect:/api/admin/mess";
        }

        model.addAttribute("menu", menu);

        return "admin-edit-mess";
    }

    @PostMapping("/mess/edit/{id}")
    public String updateMess(
            @PathVariable Long id,
            @ModelAttribute MessMenu menu,
            HttpSession session) {

        if (!isAdmin(session)) {
            return "redirect:/api/auth/login";
        }

        MessMenu existingMenu = messService.getMenuById(id);

        if (existingMenu == null) {
            return "redirect:/api/admin/mess";
        }

        existingMenu.setDay(menu.getDay());
        existingMenu.setBreakfast(menu.getBreakfast());
        existingMenu.setLunch(menu.getLunch());
        existingMenu.setDinner(menu.getDinner());

        messService.updateMenu(existingMenu);

        return "redirect:/api/admin/mess";
    }

    @GetMapping("/mess/delete/{id}")
    public String deleteMess(
            @PathVariable Long id,
            HttpSession session) {

        if (!isAdmin(session)) {
            return "redirect:/api/auth/login";
        }

        try {
            messService.deleteMenu(id);
        } catch (Exception e) {
            System.out.println("Mess delete error: " + e.getMessage());
        }

        return "redirect:/api/admin/mess";
    }

    // =====================================================
    // FEES
    // =====================================================

    @GetMapping("/fees")
    public String fees(HttpSession session, Model model) {

        if (!isAdmin(session)) {
            return "redirect:/api/auth/login";
        }

        model.addAttribute("fees", feeService.getAllFees());

        return "admin-fees";
    }

    @GetMapping("/fees/add")
    public String addFeePage(HttpSession session, Model model) {

        if (!isAdmin(session)) {
            return "redirect:/api/auth/login";
        }

        model.addAttribute("fee", new Fee());

        List<User> students = userRepository.findAll().stream()
                .filter(user -> user.getRole() != null
                        && "USER".equalsIgnoreCase(user.getRole()))
                .toList();

        model.addAttribute("students", students);

        return "admin-add-fee";
    }

    @PostMapping("/fees/add")
    public String addFee(
            @ModelAttribute Fee fee,
            @RequestParam Long userId,
            HttpSession session) {

        if (!isAdmin(session)) {
            return "redirect:/api/auth/login";
        }

        User user = userRepository.findById(userId).orElse(null);

        if (user == null
                || user.getRole() == null
                || !"USER".equalsIgnoreCase(user.getRole())) {

            return "redirect:/api/admin/fees";
        }

        fee.setUser(user);
        feeService.addFee(fee);

        return "redirect:/api/admin/fees";
    }

    @GetMapping("/fees/delete/{id}")
    public String deleteFee(
            @PathVariable Long id,
            HttpSession session) {

        if (!isAdmin(session)) {
            return "redirect:/api/auth/login";
        }

        try {
            feeService.deleteFee(id);
        } catch (Exception e) {
            System.out.println("Fee delete error: " + e.getMessage());
        }

        return "redirect:/api/admin/fees";
    }

    // =====================================================
    // COMPLAINT MANAGEMENT
    // =====================================================

    @GetMapping("/complaints")
    public String complaints(HttpSession session, Model model) {

        if (!isAdmin(session)) {
            return "redirect:/api/auth/login";
        }

        model.addAttribute("userName", session.getAttribute("userName"));
        model.addAttribute("complaints", complaintService.getAllComplaints());

        return "admin-complaints";
    }

    @PostMapping("/complaints/{id}/update")
    public String updateComplaint(
            @PathVariable Long id,
            @RequestParam String status,
            @RequestParam(required = false) String adminResponse,
            HttpSession session) {

        if (!isAdmin(session)) {
            return "redirect:/api/auth/login";
        }

        try {
            complaintService.updateComplaint(id, status, adminResponse);
            return "redirect:/api/admin/complaints?success";
        } catch (IllegalArgumentException e) {
            return "redirect:/api/admin/complaints?error";
        }
    }

    // =====================================================
    // LAUNDRY MANAGEMENT
    // =====================================================

    @GetMapping("/laundry")
    public String laundryManagement(HttpSession session, Model model) {

        if (!isAdmin(session)) {
            return "redirect:/api/auth/login";
        }

        model.addAttribute("userName", session.getAttribute("userName"));
        model.addAttribute("orders", laundryService.getAllOrders());

        return "admin-laundry";
    }

    @PostMapping("/laundry/{id}/status")
    public String updateLaundryStatus(
            @PathVariable Long id,
            @RequestParam String status,
            HttpSession session) {

        if (!isAdmin(session)) {
            return "redirect:/api/auth/login";
        }

        try {
            laundryService.updateOrderStatus(id, status);
        } catch (IllegalArgumentException e) {
            return "redirect:/api/admin/laundry?error";
        }

        return "redirect:/api/admin/laundry?updated";
    }

    @PostMapping("/laundry/{id}/payment")
    public String updateLaundryPayment(
            @PathVariable Long id,
            @RequestParam String paymentStatus,
            HttpSession session) {

        if (!isAdmin(session)) {
            return "redirect:/api/auth/login";
        }

        try {
            laundryService.updatePaymentStatus(id, paymentStatus);
        } catch (IllegalArgumentException e) {
            return "redirect:/api/admin/laundry?error";
        }

        return "redirect:/api/admin/laundry?updated";
    }

    // =====================================================
    // LEAVE APPROVAL
    // =====================================================

    @GetMapping("/leaves")
    public String adminLeaves(HttpSession session, Model model) {

        if (!isAdmin(session)) {
            return "redirect:/api/auth/login";
        }

        model.addAttribute("userName", session.getAttribute("userName"));
        model.addAttribute("leaveRequests", leaveService.getAdminPendingLeaves());

        return "admin-leaves";
    }

    @PostMapping("/leave/{leaveId}/decision")
    public String adminLeaveDecision(
            @PathVariable Long leaveId,
            @RequestParam String decision,
            HttpSession session) {

        if (!isAdmin(session)) {
            return "redirect:/api/auth/login";
        }

        try {
            leaveService.adminDecision(leaveId, decision);

            if ("APPROVED".equalsIgnoreCase(decision)) {
                return "redirect:/api/admin/leaves?success=Leave+approved+successfully";
            }

            if ("REJECTED".equalsIgnoreCase(decision)) {
                return "redirect:/api/admin/leaves?success=Leave+rejected+successfully";
            }

            return "redirect:/api/admin/leaves?error=Invalid+decision";

        } catch (IllegalArgumentException | IllegalStateException e) {
            return "redirect:/api/admin/leaves?error=Unable+to+update+leave";
        }
    }

    // =====================================================
    // PARENT ACCOUNT MANAGEMENT
    // =====================================================

    // SHOW PARENT ACCOUNTS
    @GetMapping("/parents")
    public String parentAccounts(HttpSession session, Model model) {

        if (!isAdmin(session)) {
            return "redirect:/api/auth/login";
        }

        List<User> students = userRepository.findAll().stream()
                .filter(user -> user.getRole() != null
                        && "USER".equalsIgnoreCase(user.getRole()))
                .toList();

        model.addAttribute("parents", parentService.getAllParentAccounts());
        model.addAttribute("students", students);

        return "admin-parents";
    }

    // CREATE PARENT ACCOUNT
    @PostMapping("/parents/add")
    public String addParentAccount(
            @RequestParam String parentName,
            @RequestParam String email,
            @RequestParam String password,
            @RequestParam String mobile,
            @RequestParam Long studentId,
            HttpSession session) {

        if (!isAdmin(session)) {
            return "redirect:/api/auth/login";
        }

        try {
            parentService.createParentAccount(
                    parentName,
                    email,
                    password,
                    mobile,
                    studentId
            );

            return "redirect:/api/admin/parents?success";

        } catch (IllegalArgumentException e) {
            return "redirect:/api/admin/parents?error";
        }
    }

    // DELETE PARENT ACCOUNT
    @PostMapping("/parents/delete/{id}")
    public String deleteParentAccount(
            @PathVariable Long id,
            HttpSession session) {

        if (!isAdmin(session)) {
            return "redirect:/api/auth/login";
        }

        try {
            parentService.deleteParentAccount(id);
            return "redirect:/api/admin/parents?deleted";

        } catch (IllegalArgumentException e) {
            return "redirect:/api/admin/parents?error";
        }
    }

    // =====================================================
    // ADMIN CHECK
    // =====================================================

    private boolean isAdmin(HttpSession session) {

        String userName = (String) session.getAttribute("userName");
        String userRole = (String) session.getAttribute("userRole");

        return userName != null
                && userRole != null
                && "ADMIN".equalsIgnoreCase(userRole);
    }
}