package com.example.modulo2login.config;

import com.example.modulo2login.model.Usuario;
import com.example.modulo2login.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataLoader implements CommandLineRunner {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        // Só cria se ainda não existir
        if (usuarioRepository.findByUsername("admin").isEmpty()) {

            Usuario admin = new Usuario();
            admin.setUsername("admin");
            admin.setPassword(passwordEncoder.encode("123456")); // ← senha que você tá usando no curl
            admin.setAtivo(true);
            // Se você tem o campo role na entidade, descomente a linha abaixo:
            // admin.setRole("ROLE_ADMIN");

            usuarioRepository.save(admin);
            System.out.println("Usuario 'admin' criado com sucesso! Senha: 123456");
        }
    }
}