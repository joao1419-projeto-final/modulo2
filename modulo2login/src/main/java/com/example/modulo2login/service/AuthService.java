package com.example.modulo2login.service;

import com.example.modulo2login.model.LoginRequest;
import com.example.modulo2login.model.LoginResponse;
import com.example.modulo2login.model.Usuario; // Usa Usuario
import com.example.modulo2login.repository.UsuarioRepository; // Repositório se chama UsuarioRepository (o nome correto da interface)
import com.example.modulo2login.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    // Dependências injetadas (final para funcionar com @RequiredArgsConstructor)
    private final UsuarioRepository userRepository; // Mantém o nome da variável userRepository
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    /**
     * Tenta autenticar o usuário e, se bem-sucedido, gera um token JWT.
     * @param request Dados de login.
     * @return LoginResponse contendo o token ou uma mensagem de erro.
     * @throws RuntimeException se a autenticação falhar.
     */
    public LoginResponse login(LoginRequest request) {
        
        // 1. Busca o usuário pelo nome de usuário
        Usuario usuario = userRepository.findByUsername(request.getUsername())
            .orElseThrow(() -> new RuntimeException("Usuário não encontrado."));
        
        // 2. Compara a senha (texto puro) com o hash (do banco de dados)
        boolean isPasswordMatch = passwordEncoder.matches(
            request.getPassword(), 
            usuario.getPassword() 
        );

        if (!isPasswordMatch) {
            throw new RuntimeException("Usuário ou senha inválidos");
        }

        // 3. Verifica se o usuário está ativo
        if (!usuario.isAtivo()) { 
            throw new RuntimeException("Conta de usuário inativa.");
        }

        // 4. Gera o token e retorna o sucesso
        String token = jwtUtil.generateToken(usuario.getUsername()); 
        // CORRIGIDO: Usa o novo construtor LoginResponse(token, message)
        return new LoginResponse(token, "Login bem-sucedido."); 
    }
}