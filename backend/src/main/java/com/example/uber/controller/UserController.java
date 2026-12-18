package com.example.uber.controller;


import com.example.uber.dto.UserResponse;
import com.example.uber.repository.UserRepository;
import com.example.uber.entity.User;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserRepository userRepository;

    public UserController(UserRepository userRepository){
        this.userRepository=userRepository;
    }
    @GetMapping("/{id}")
    public ResponseEntity<UserResponse>getUserById(
            @PathVariable Long id) {
        User user = userRepository.findById(id).orElseThrow(() -> new RuntimeException("user not found"));

        UserResponse response = new UserResponse(
                user.getId(),
                user.getFullName(),
                user.getEmail(),
                user.getPhoneNumber(),
                user.getRole().name()
        );
        return ResponseEntity.ok(response);
    }
}
