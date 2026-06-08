package com.srm.authapp.authentication.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {

    // Home / Signup landing page
    @GetMapping({"/", "/signup"})
    public String signup() {
        return "signup";
    }

    // Registration form
    @GetMapping("/register")
    public String register() {
        return "register";
    }

    // Login page (graphical password)
    @GetMapping("/login")
    public String login() {
        return "login";
    }

    // OTP verification
    @GetMapping("/otp")
    public String otp() {
        return "otp";
    }

    // User dashboard
    @GetMapping("/dashboard")
    public String dashboard() {
        return "dashboard";
    }

    // Forgot password / account unlock
    @GetMapping("/link")
    public String forgotPassword() {
        return "link";
    }
}
