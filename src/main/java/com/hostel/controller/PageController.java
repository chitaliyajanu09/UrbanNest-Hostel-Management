package com.hostel.controller;

import com.hostel.model.HostelUser;
import com.hostel.repository.HostelUserRepository;
import com.hostel.service.RegistrationService;
import jakarta.validation.Valid;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
public class PageController {
 private final HostelUserRepository users; private final RegistrationService registration;
 public PageController(HostelUserRepository users, RegistrationService registration){this.users=users;this.registration=registration;}

 @GetMapping("/") public String home(){return "index";}
 @GetMapping("/login") public String login(){return "login";}
 @GetMapping("/register") public String register(Model model){model.addAttribute("user",new HostelUser());return "register";}

 @PostMapping("/register") public String create(@Valid @ModelAttribute("user") HostelUser user,
   BindingResult result, @RequestParam String confirmPassword, Model model) {
  if(result.hasErrors()){model.addAttribute("error","Please check the entered details.");return "register";}
  try { registration.register(user,confirmPassword); return "redirect:/login?registered"; }
  catch(IllegalArgumentException ex){model.addAttribute("error",ex.getMessage());return "register";}
 }

 @GetMapping("/dashboard") public String dashboard(Authentication auth, Model model) {
  var user=users.findByEmail(auth.getName()).orElseThrow();
  model.addAttribute("user",user);
  model.addAttribute("studentCount",users.countByRole("STUDENT"));
  model.addAttribute("admin", "ADMIN".equals(user.getRole()));
  return "dashboard";
 }
 @GetMapping("/module/{name}") public String module(@PathVariable String name, Model model) {
  String title = switch(name.toLowerCase()) {
   case "rooms" -> "Room Management"; case "fees" -> "Fee Management";
   case "mess" -> "Mess Management"; case "library" -> "Library & Study Area";
   case "complaints" -> "Complaint Management"; case "students" -> "Student Management";
   default -> "Hostel Services";
  };
  model.addAttribute("title",title);
  model.addAttribute("description","This section is ready for the next development phase. Admin and student workflows can be added here.");
  return "module";
 }
}
