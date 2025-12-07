package com.example.modulo2login.controller;

import com.example.modulo2login.model.LoginRequest; 
import com.example.modulo2login.model.LoginResponse;
import com.example.modulo2login.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@Valid @RequestBody LoginRequest request) {
        try {
            // Tenta realizar o login. O AuthService.login() deve lançar uma exceção se falhar.
            LoginResponse resp = authService.login(request);
            
            // Se o login for bem-sucedido, retorna 200 OK com o Token JWT.
            return ResponseEntity.ok(resp);

        } catch (RuntimeException e) {
            // Captura RuntimeExceptions (lançadas pelo AuthService para falhas de Auth)
            // Retorna 401 UNAUTHORIZED
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(
                // Agora o construtor aceita dois argumentos: (token=null, message)
                new LoginResponse(null, e.getMessage()) 
            );
        } catch (Exception e) {
            // Captura qualquer outra exceção inesperada e retorna 500
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(
                // Agora o construtor aceita dois argumentos: (token=null, message)
                new LoginResponse(null, "Erro interno no servidor de autenticação.")
            );
        }
    }
}