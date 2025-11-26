package com.example.modulo2login.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity                
@Data                  
@Table(name = "usuarios")
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String username;

    @Column(nullable = false) // senha já criptografada
    private String password;

    @Column(nullable = false)
    private String role = "ROLE_USER";

    @Column(nullable = false)
    private boolean ativo = true;

}
