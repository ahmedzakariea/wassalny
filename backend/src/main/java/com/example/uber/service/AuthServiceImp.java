
package com.example.uber.service;

import com.example.uber.dto.AuthResponse;
import com.example.uber.dto.LoginRequest;
import com.example.uber.dto.RegisterRequest;
import com.example.uber.entity.User;
import com.example.uber.entity.Driver;
import com.example.uber.enums.Role;
import com.example.uber.repository.UserRepository;
import com.example.uber.repository.DriverRepository;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthServiceImp implements AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final DriverRepository driverRepository;

    public AuthServiceImp(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder,
            DriverRepository driverRepository
    ) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.driverRepository = driverRepository;
    }

    @Override
    public AuthResponse register(RegisterRequest registerRequest) {

        if (registerRequest.getRole() == null ||
                registerRequest.getRole() == Role.ADMIN) {
            throw new RuntimeException("Invalid Role");
        }

        if (userRepository.existsByEmail(registerRequest.getEmail())) {
            throw new RuntimeException("email already exists");
        }

        if (userRepository.existsByPhoneNumber(registerRequest.getPhoneNumber())) {
            throw new RuntimeException("phone already exists");
        }

        User user = new User();

        user.setFullName(registerRequest.getFullName());
        user.setEmail(registerRequest.getEmail());
        user.setPassword(
                passwordEncoder.encode(registerRequest.getPassword())
        );
        user.setPhoneNumber(registerRequest.getPhoneNumber());
        user.setRole(registerRequest.getRole());

        User savedUser = userRepository.save(user);

        if (savedUser.getRole() == Role.DRIVER) {
            Driver driver = new Driver();
            driver.setUserId(savedUser.getId());
            driver.setAvailable(false);
            driverRepository.save(driver);
        }

        return new AuthResponse(
                savedUser.getId(),
                savedUser.getFullName(),
                savedUser.getEmail(),
                savedUser.getRole().name(),
                null
        );
    }

    @Override
    public AuthResponse login(LoginRequest loginRequest) {

        User user = userRepository.findByEmail(loginRequest.getEmail())
                .orElseThrow(() ->
                        new RuntimeException("invalid email or password")
                );

        if (!passwordEncoder.matches(
                loginRequest.getPassword(),
                user.getPassword()
        )) {
            throw new RuntimeException("invalid email or password");
        }

        return new AuthResponse(
                user.getId(),
                user.getFullName(),
                user.getEmail(),
                user.getRole().name(),
                null
        );
    }
}
