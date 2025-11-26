package com.example.modulo2login.controller;

import com.example.modulo2login.model.LoginRequest;
import com.example.modulo2login.model.LoginResponse;
import com.example.modulo2login.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@Valid @RequestBody LoginRequest request) {
        var resp = authService.login(request);
        return ResponseEntity.ok(resp);
    }
}
