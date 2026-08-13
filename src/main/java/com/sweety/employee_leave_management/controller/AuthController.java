package com.sweety.employee_leave_management.controller;

import com.sweety.employee_leave_management.dto.AuthRequest;
import com.sweety.employee_leave_management.service.AuthService;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public Map<String, String> login(@RequestBody AuthRequest request) {

        String token = authService.login(request);

        return Map.of(
                "token", token
        );
    }
}