package com.todolist.todo_api.controller;

import com.todolist.todo_api.dto.AuthResponse;
import com.todolist.todo_api.dto.LoginRequest;
import com.todolist.todo_api.dto.RegisterRequest;
import com.todolist.todo_api.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

    private final AuthService authService;

    // Inyección de dependencias del servicio de autenticación
    public UserController(AuthService authService) {
        this.authService = authService;
    }

    // Endpoint 1: Registro de usuario (POST /register)
    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@Valid @RequestBody RegisterRequest request) {
        AuthResponse response = authService.register(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED); // Retorna HTTP 201 Created
    }

    // Endpoint 2: Inicio de sesión (POST /login)
    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest request) {
        AuthResponse response = authService.login(request);
        return ResponseEntity.ok(response); // Retorna HTTP 200 OK
    }
}