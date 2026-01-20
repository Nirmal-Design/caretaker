package com.caretaker.caretakerbackend.service;

import com.caretaker.caretakerbackend.dto.RegisterRequest;
import com.caretaker.caretakerbackend.entity.User;
import com.caretaker.caretakerbackend.repository.UserRepository;
import com.caretaker.caretakerbackend.security.JwtUtil;
import com.caretaker.caretakerbackend.util.PasswordUtil;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final JwtUtil jwtUtil;

    public AuthService(UserRepository userRepository, JwtUtil jwtUtil) {
        this.userRepository = userRepository;
        this.jwtUtil = jwtUtil;
    }

    public String register(RegisterRequest request) {

        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(PasswordUtil.hash(request.getPassword()));

        userRepository.save(user);
        return "User registered successfully";
    }

    public String login(String email, String password) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!PasswordUtil.match(password, user.getPassword())) {
            throw new RuntimeException("Invalid credentials");
        }

        return jwtUtil.generateToken(email);
    }
}
