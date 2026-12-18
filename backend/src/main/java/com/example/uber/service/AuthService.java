package com.example.uber.service;

import com.example.uber.dto.AuthResponse;
import com.example.uber.dto.LoginRequest;
import com.example.uber.dto.RegisterRequest;

import java.lang.reflect.Member;

public interface AuthService {

    AuthResponse register(RegisterRequest registerRequest);

    AuthResponse login(LoginRequest loginRequest);












}
