package com.todolist.todo_api.service;

import com.todolist.todo_api.dto.AuthResponse;
import com.todolist.todo_api.dto.LoginRequest;
import com.todolist.todo_api.dto.RegisterRequest;
import com.todolist.todo_api.model.User;
import com.todolist.todo_api.repository.UserRepository;
import com.todolist.todo_api.security.JwtUtils;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtils jwtUtils;
    private final AuthenticationManager authenticationManager;

    // Inyección de dependencias por constructor
    public AuthService(UserRepository userRepository,
                       PasswordEncoder passwordEncoder,
                       JwtUtils jwtUtils,
                       AuthenticationManager authenticationManager) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtils = jwtUtils;
        this.authenticationManager = authenticationManager;
    }

    // 1. Registro de usuario (/register)
    public AuthResponse register(RegisterRequest request) {
        // Validar si el email ya existe en la base de datos
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new IllegalArgumentException("El email ya está registrado");
        }

        // Crear y guardar el usuario con la contraseña HASHEADA
        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));

        userRepository.save(user);

        // Generar y devolver el Token JWT
        String token = jwtUtils.generateToken(user.getEmail());
        return new AuthResponse(token);
    }

    // 2. Inicio de sesión (/login)
    public AuthResponse login(LoginRequest request) {
        // Delegar la autenticación al AuthenticationManager que analizamos antes
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(),
                        request.getPassword()
                )
        );

        // Si la línea anterior no lanzó excepción, las credenciales son válidas
        String token = jwtUtils.generateToken(request.getEmail());
        return new AuthResponse(token);
    }
}