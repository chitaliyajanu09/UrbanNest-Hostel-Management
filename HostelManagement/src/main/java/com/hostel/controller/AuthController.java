package com.hostel.controller;

import com.hostel.dto.LoginRequest;
import com.hostel.dto.RegisterRequest;
import com.hostel.entity.Book;
import com.hostel.entity.Complaint;
import com.hostel.entity.LeaveRequest;
import com.hostel.entity.MessMenu;
import com.hostel.entity.ParentAccount;
import com.hostel.entity.User;
import com.hostel.repository.UserRepository;
import com.hostel.service.AuthService;
import com.hostel.service.BookService;
import com.hostel.service.ComplaintService;
import com.hostel.service.FeeService;
import com.hostel.service.IssuedBookService;
import com.hostel.service.LaundryService;
import com.hostel.service.LeaveService;
import com.hostel.service.MessService;
import com.hostel.service.ParentService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Controller
public class AuthController {

    private final AuthService authService;
    private final BookService bookService;
    private final IssuedBookService issuedBookService;
    private final UserRepository userRepository;
    private final FeeService feeService;
    private final MessService messService;
    private final LaundryService laundryService;
    private final ParentService parentService;
    private final LeaveService leaveService;
    private final ComplaintService complaintService;

    public AuthController(
            AuthService authService,
            BookService bookService,
            IssuedBookService issuedBookService,
            UserRepository userRepository,
            FeeService feeService,
            MessService messService,
            LaundryService laundryService,
            ParentService parentService,
            LeaveService leaveService,
            ComplaintService complaintService) {

        this.authService = authService;
        this.bookService = bookService;
        this.issuedBookService = issuedBookService;
        this.userRepository = userRepository;
        this.feeService = feeService;
        this.messService = messService;
        this.laundryService = laundryService;
        this.parentService = parentService;
        this.leaveService = leaveService;
        this.complaintService = complaintService;
    }

    // =====================================================
    // HOME PAGE
    // =====================================================

    @GetMapping("/")
    public String homePage() {
        return "index";
    }

    // =====================================================
    // REGISTER PAGE
    // =====================================================

    @GetMapping("/api/auth/register")
    public String registerPage() {
        return "register";
    }

    // =====================================================
    // LOGIN PAGE
    // =====================================================

    @GetMapping("/api/auth/login")
    public String loginPage() {
        return "login";
    }

    // =====================================================
    // REGISTER
    // =====================================================

    @PostMapping("/api/auth/register")
    @ResponseBody
    public String register(@RequestBody RegisterRequest request) {
        return authService.register(request);
    }

    // =====================================================
    // STUDENT / ADMIN LOGIN
    // =====================================================

    @PostMapping("/api/auth/login")
    @ResponseBody
    public String login(
            @RequestBody LoginRequest request,
            HttpSession session) {

        return authService.login(request, session);
    }

    // =====================================================
    // STUDENT / ADMIN LOGOUT
    // =====================================================

    @GetMapping("/api/auth/logout")
    public String logoutGet(HttpSession session) {
        session.invalidate();
        return "redirect:/api/auth/login?logout";
    }

    @PostMapping("/api/auth/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/api/auth/login?logout";
    }

    // =====================================================
    // STUDENT DASHBOARD
    // =====================================================

    @GetMapping("/api/auth/dashboard")
    public String dashboard(
            HttpSession session,
            Model model) {

        Long userId = (Long) session.getAttribute("userId");

        if (userId == null) {
            return "redirect:/api/auth/login";
        }

        User user = userRepository.findById(userId).orElse(null);

        if (user == null) {
            session.invalidate();
            return "redirect:/api/auth/login";
        }

        model.addAttribute("userName", user.getFullName());
        model.addAttribute("userEmail", user.getEmail());
        model.addAttribute("userMobile", user.getMobile());
        model.addAttribute("userRole", user.getRole());
        model.addAttribute("room", user.getRoom());

        return "dashboard";
    }

    // =====================================================
    // LIBRARY PAGE
    // =====================================================

    @GetMapping("/api/auth/library")
    public String library(
            HttpSession session,
            Model model) {

        String userName = (String) session.getAttribute("userName");
        String userEmail = (String) session.getAttribute("userEmail");

        if (userName == null) {
            return "redirect:/api/auth/login";
        }

        List<Book> books = bookService.getAllBooks();
        model.addAttribute("books", books);

        if (userEmail != null) {
            model.addAttribute(
                    "issuedBooks",
                    issuedBookService.getStudentIssuedBooks(userEmail)
            );
        }

        return "library";
    }

    // =====================================================
    // ISSUE BOOK
    // =====================================================

    @PostMapping("/api/auth/library/issue/{bookId}")
    public String issueBook(
            @PathVariable Long bookId,
            HttpSession session) {

        String userEmail = (String) session.getAttribute("userEmail");

        if (userEmail == null) {
            return "redirect:/api/auth/login";
        }

        issuedBookService.issueBook(bookId, userEmail);

        return "redirect:/api/auth/library";
    }

    // =====================================================
    // RETURN BOOK
    // =====================================================

    @PostMapping("/api/auth/library/return/{issuedBookId}")
    public String returnBook(
            @PathVariable Long issuedBookId,
            HttpSession session) {

        String userEmail = (String) session.getAttribute("userEmail");

        if (userEmail == null) {
            return "redirect:/api/auth/login";
        }

        issuedBookService.returnBook(issuedBookId, userEmail);

        return "redirect:/api/auth/library";
    }

    // =====================================================
    // STUDENT FEES
    // =====================================================

    @GetMapping("/api/auth/fees")
    public String fees(
            HttpSession session,
            Model model) {

        Long userId = (Long) session.getAttribute("userId");

        if (userId == null) {
            return "redirect:/api/auth/login";
        }

        User user = userRepository.findById(userId).orElse(null);

        if (user == null) {
            session.invalidate();
            return "redirect:/api/auth/login";
        }

        model.addAttribute("userName", user.getFullName());
        model.addAttribute("userEmail", user.getEmail());
        model.addAttribute("fees", feeService.getUserFees(user));

        return "fees";
    }

    // =====================================================
    // STUDENT MESS
    // =====================================================

    @GetMapping("/api/auth/mess")
    public String mess(
            HttpSession session,
            Model model) {

        Long userId = (Long) session.getAttribute("userId");

        if (userId == null) {
            return "redirect:/api/auth/login";
        }

        User user = userRepository.findById(userId).orElse(null);

        if (user == null) {
            session.invalidate();
            return "redirect:/api/auth/login";
        }

        model.addAttribute("userName", user.getFullName());

        List<MessMenu> menus = messService.getAllMenus();
        model.addAttribute("menus", menus);

        return "mess";
    }

    // =====================================================
    // STUDENT LAUNDRY PAGE
    // =====================================================

    @GetMapping("/api/auth/laundry")
    public String laundryPage(
            HttpSession session,
            Model model) {

        Long userId = (Long) session.getAttribute("userId");
        String role = (String) session.getAttribute("userRole");

        if (userId == null
                || role == null
                || !"USER".equalsIgnoreCase(role)) {

            return "redirect:/api/auth/login";
        }

        User user = userRepository.findById(userId).orElse(null);

        if (user == null) {
            session.invalidate();
            return "redirect:/api/auth/login";
        }

        model.addAttribute("userName", user.getFullName());
        model.addAttribute(
                "orders",
                laundryService.getStudentOrders(userId)
        );

        return "laundry";
    }

    // =====================================================
    // CREATE LAUNDRY ORDER
    // =====================================================

    @PostMapping("/api/auth/laundry/create")
    public String createLaundryOrder(
            @RequestParam(defaultValue = "0") int shirtQty,
            @RequestParam(defaultValue = "0") int pantQty,
            @RequestParam(defaultValue = "0") int tshirtQty,
            @RequestParam(defaultValue = "0") int towelQty,
            @RequestParam(defaultValue = "0") int bedsheetQty,
            HttpSession session) {

        Long userId = (Long) session.getAttribute("userId");
        String role = (String) session.getAttribute("userRole");

        if (userId == null
                || role == null
                || !"USER".equalsIgnoreCase(role)) {

            return "redirect:/api/auth/login";
        }

        User user = userRepository.findById(userId).orElse(null);

        if (user == null) {
            session.invalidate();
            return "redirect:/api/auth/login";
        }

        try {
            laundryService.createOrder(
                    user,
                    shirtQty,
                    pantQty,
                    tshirtQty,
                    towelQty,
                    bedsheetQty
            );

        } catch (IllegalArgumentException exception) {
            return "redirect:/api/auth/laundry?error";
        }

        return "redirect:/api/auth/laundry?success";
    }

    // =====================================================
    // STUDENT COMPLAINT PAGE
    // =====================================================

    @GetMapping("/api/auth/complaints")
    public String studentComplaints(
            HttpSession session,
            Model model) {

        Long userId = (Long) session.getAttribute("userId");
        String role = (String) session.getAttribute("userRole");

        if (userId == null
                || role == null
                || !"USER".equalsIgnoreCase(role)) {

            return "redirect:/api/auth/login";
        }

        User student = userRepository.findById(userId).orElse(null);

        if (student == null) {
            session.invalidate();
            return "redirect:/api/auth/login";
        }

        model.addAttribute("userName", student.getFullName());

        List<Complaint> complaints =
                complaintService.getStudentComplaints(userId);

        model.addAttribute("complaints", complaints);

        return "complaint";
    }

    // =====================================================
    // STUDENT SUBMIT COMPLAINT
    // =====================================================

    @PostMapping("/api/auth/complaints/submit")
    public String submitComplaint(
            @RequestParam String category,
            @RequestParam String subject,
            @RequestParam String description,
            HttpSession session) {

        Long userId = (Long) session.getAttribute("userId");
        String role = (String) session.getAttribute("userRole");

        if (userId == null
                || role == null
                || !"USER".equalsIgnoreCase(role)) {

            return "redirect:/api/auth/login";
        }

        try {
            complaintService.createComplaint(
                    userId,
                    category,
                    subject,
                    description
            );

        } catch (IllegalArgumentException e) {
            return "redirect:/api/auth/complaints?error";
        }

        return "redirect:/api/auth/complaints?success";
    }

    // =====================================================
    // PARENT LOGIN PAGE
    // =====================================================

    @GetMapping("/api/auth/parent/login")
    public String parentLoginPage() {
        return "parent-login";
    }

    // =====================================================
    // PARENT LOGIN
    // =====================================================

    @PostMapping("/api/auth/parent/login")
    @ResponseBody
    public String parentLogin(
            @RequestBody LoginRequest request,
            HttpServletRequest httpRequest) {

        Optional<ParentAccount> result =
                parentService.login(
                        request.getEmail(),
                        request.getPassword()
                );

        if (result.isEmpty()) {
            return "Invalid parent email or password";
        }

        ParentAccount parent = result.get();

        // Invalidate previous session, if available
        HttpSession oldSession = httpRequest.getSession(false);

        if (oldSession != null) {
            oldSession.invalidate();
        }

        // Create a fresh parent session
        HttpSession newSession = httpRequest.getSession(true);

        // Save parent information in session
        newSession.setAttribute("parentId", parent.getId());
        newSession.setAttribute("parentRole", "PARENT");
        newSession.setAttribute(
                "parentStudentId",
                parent.getStudent().getId()
        );

        return "PARENT_LOGIN_SUCCESS";
    }

    // =====================================================
    // PARENT DASHBOARD
    // =====================================================

    @GetMapping("/api/auth/parent/dashboard")
    public String parentDashboard(
            HttpSession session,
            Model model) {

        Long parentId = (Long) session.getAttribute("parentId");
        String parentRole = (String) session.getAttribute("parentRole");

        if (parentId == null
                || parentRole == null
                || !"PARENT".equalsIgnoreCase(parentRole)) {

            return "redirect:/api/auth/login";
        }

        Long parentStudentId =
                (Long) session.getAttribute("parentStudentId");

        if (parentStudentId == null) {
            session.invalidate();
            return "redirect:/api/auth/login";
        }

        Optional<ParentAccount> parentResult =
                parentService.findByStudentId(parentStudentId);

        if (parentResult.isEmpty()
                || !parentResult.get().getId().equals(parentId)) {

            session.invalidate();
            return "redirect:/api/auth/login?error";
        }

        ParentAccount parent = parentResult.get();

        model.addAttribute("parentName", parent.getParentName());
        model.addAttribute("parentEmail", parent.getEmail());
        model.addAttribute("student", parent.getStudent());

        model.addAttribute(
                "leaveRequests",
                leaveService.getParentPendingLeaves(parentId)
        );

        return "parent-dashboard";
    }

    // =====================================================
    // PARENT APPROVE OR REJECT LEAVE
    // =====================================================

    @PostMapping("/api/auth/parent/leave/{leaveId}/decision")
    public String parentLeaveDecision(
            @PathVariable Long leaveId,
            @RequestParam String decision,
            HttpSession session) {

        Long parentId = (Long) session.getAttribute("parentId");
        String parentRole = (String) session.getAttribute("parentRole");

        if (parentId == null
                || parentRole == null
                || !"PARENT".equalsIgnoreCase(parentRole)) {

            return "redirect:/api/auth/login";
        }

        try {
            leaveService.parentDecision(parentId, leaveId, decision);

        } catch (IllegalArgumentException e) {
            return "redirect:/api/auth/parent/dashboard?error";
        }

        return "redirect:/api/auth/parent/dashboard?success";
    }

    // =====================================================
    // PARENT LOGOUT
    // =====================================================

    @PostMapping("/api/auth/parent/logout")
    public String parentLogout(HttpSession session) {

        session.invalidate();

        return "redirect:/api/auth/login?logout";
    }

    // =====================================================
    // STUDENT LEAVE APPLICATION PAGE
    // =====================================================

    @GetMapping("/api/auth/leave")
    public String studentLeavePage(
            HttpSession session,
            Model model) {

        Long userId = (Long) session.getAttribute("userId");
        String role = (String) session.getAttribute("userRole");

        if (userId == null
                || role == null
                || !"USER".equalsIgnoreCase(role)) {

            return "redirect:/api/auth/login";
        }

        User student = userRepository.findById(userId).orElse(null);

        if (student == null) {
            session.invalidate();
            return "redirect:/api/auth/login";
        }

        model.addAttribute("userName", student.getFullName());

        model.addAttribute(
                "leaveRequests",
                leaveService.getStudentLeaves(userId)
        );

        model.addAttribute("today", LocalDate.now());

        return "leave";
    }

    // =====================================================
    // STUDENT APPLY FOR LEAVE
    // =====================================================

    @PostMapping("/api/auth/leave/apply")
    public String applyForLeave(
            @RequestParam LocalDate startDate,
            @RequestParam LocalDate returnDate,
            @RequestParam String reason,
            @RequestParam String destination,
            @RequestParam String emergencyContact,
            HttpSession session) {

        Long userId = (Long) session.getAttribute("userId");
        String role = (String) session.getAttribute("userRole");

        if (userId == null
                || role == null
                || !"USER".equalsIgnoreCase(role)) {

            return "redirect:/api/auth/login";
        }

        try {
            leaveService.applyLeave(
                    userId,
                    startDate,
                    returnDate,
                    reason,
                    destination,
                    emergencyContact
            );

        } catch (IllegalArgumentException e) {
            return "redirect:/api/auth/leave?error";
        }

        return "redirect:/api/auth/leave?success";
    }
}