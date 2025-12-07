package com.example.modulo2login.repository;

import com.example.modulo2login.model.Usuario; // Entidade CORRETA
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

// CRÍTICO: O nome da interface deve ser consistente com a entidade e o nome do arquivo.
// A interface deve usar Usuario como tipo genérico.
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    
    // O método deve retornar Optional<Usuario>
    Optional<Usuario> findByUsername(String username);
}