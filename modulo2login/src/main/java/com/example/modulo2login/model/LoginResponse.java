package com.example.modulo2login.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor; // Adiciona construtor sem argumentos para flexibilidade

@Data
@AllArgsConstructor // Construtor com todos os argumentos: (token, message)
@NoArgsConstructor // Construtor sem argumentos (para JSON/Jackson)
public class LoginResponse {
    private String token;
    private String message; // Adicionado para incluir mensagens de erro ou sucesso
}