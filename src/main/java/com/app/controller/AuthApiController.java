package com.app.controller;

import com.app.dto.AuthRequest;
import com.app.dto.AuthResponse;
import com.app.repository.WorkerRepository;
import com.app.security.JwtUtil;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@Tag(name = "Авторизация API", description = "Вход для получения JWT токена")
public class AuthApiController {

    private final WorkerRepository workerRepository;
    private final JwtUtil jwtUtil;
    private final PasswordEncoder passwordEncoder;

    public AuthApiController(WorkerRepository w, JwtUtil j, PasswordEncoder p) {
        this.workerRepository = w;
        this.jwtUtil = j;
        this.passwordEncoder = p;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody AuthRequest request) {
        var worker = workerRepository.findByLoginWorker(request.getLogin()).orElse(null);
        if (worker == null || !passwordEncoder.matches(request.getPassword(), worker.getPasswordWorker())) {
            return ResponseEntity.status(401).body("Неверный логин или пароль");
        }
        return ResponseEntity.ok(new AuthResponse(jwtUtil.generateToken(request.getLogin())));
    }
}
