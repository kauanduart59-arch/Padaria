package com.padaria.kauan.controller;

import com.padaria.kauan.dto.RegisterDTO;
import com.padaria.kauan.infrastructure.entitys.User;
import com.padaria.kauan.repository.UserRepository;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthentificationController {

    private final UserRepository repository;

    public AuthentificationController(UserRepository repository) {
        this.repository = repository;
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody @Valid RegisterDTO data) {
        // Verifica se o usuário já existe
        if (repository.findByUsername(data.login()) != null) {
            return ResponseEntity.badRequest().body("Usuário já existe");
        }

        // Criptografa a senha
        String encryptedPassword = new BCryptPasswordEncoder().encode(data.password());

        // Cria e salva novo usuário
        User newUser = new User(data.login(), encryptedPassword, data.role());
        repository.save(newUser);

        return ResponseEntity.ok("Usuário registrado com sucesso");
    }
}

