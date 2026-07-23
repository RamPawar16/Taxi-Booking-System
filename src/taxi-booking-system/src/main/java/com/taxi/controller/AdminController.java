package com.taxi.controller;


import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.taxi.repository.RideRepository;
import com.taxi.repository.DriverRepository;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    RideRepository rideRepo;

    @Autowired
    DriverRepository driverRepo;

    // SHOW ADMIN LOGIN
    @GetMapping("/login")
    public String loginPage() {
        return "admin-login";
    }

    // HANDLE ADMIN LOGIN
    @PostMapping("/login")
    public String login(@RequestParam String username,
                        @RequestParam String password,
                        HttpSession session,
                        Model model) {

        if ("admin".equals(username) && "admin123".equals(password)) {
            session.setAttribute("admin", true);
            return "redirect:/admin/dashboard";
        }

        model.addAttribute("error", true);
        return "admin-login";
    }

    // ✅ ADMIN DASHBOARD (WITH DATA)
    @GetMapping("/dashboard")
    public String dashboard(HttpSession session, Model model) {

        // 🔐 block access without login
        if (session.getAttribute("admin") == null) {
            return "redirect:/admin/login";
        }

        // ✅ LOAD DATA FOR VIEW
        model.addAttribute("rides", rideRepo.findAll());
        model.addAttribute("drivers", driverRepo.findAll());

        return "admin-dashboard";
    }

    // LOGOUT
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/admin/login";
    }
}
