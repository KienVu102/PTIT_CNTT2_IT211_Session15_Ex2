package com.example.session15_ex2;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class AuthController {

    @PostMapping("/auth/register")
    public String register() {
        return "Register success";
    }

    @PostMapping("/auth/login")
    public String login() {
        return "Login success";
    }

    @GetMapping("/customers")
    public String getCustomers() {
        return "Customer list data";
    }
}