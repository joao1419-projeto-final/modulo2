package com.example.modulo2login.service;

import com.example.modulo2login.model.LoginRequest;
import com.example.modulo2login.model.LoginResponse;
import com.example.modulo2login.model.Usuario;
import com.example.modulo2login.repository.UsuarioRepository;
import com.example.modulo2login.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public LoginResponse login(LoginRequest request) {
        Usuario user = usuarioRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new RuntimeException("Usuário ou senha inválidos"));

        if (!user.isAtivo()) {
            throw new RuntimeException("Usuário inativo");
        }

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Usuário ou senha inválidos");
        }

        String token = jwtUtil.generateToken(user.getUsername());
        return new LoginResponse("Bearer " + token);
    }
}
