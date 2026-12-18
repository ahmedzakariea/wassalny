package com.example.uber.controller;


import com.example.uber.dto.AuthResponse;
import com.example.uber.dto.LoginRequest;
import com.example.uber.dto.RegisterRequest;
import com.example.uber.service.AuthService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.CrossOrigin;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:4200")
public class AuthController {

    private final AuthService authService;
    public AuthController(AuthService authService){
        this.authService=authService;
    }

    @PostMapping("/register")
    public ResponseEntity<AuthResponse> registerRequest(
            @RequestBody RegisterRequest registerRequest){
        AuthResponse response=authService.register(registerRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);

    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(
            @RequestBody LoginRequest loginRequest){
        AuthResponse response =authService.login(loginRequest);
        return ResponseEntity.ok(response);
    }

}
