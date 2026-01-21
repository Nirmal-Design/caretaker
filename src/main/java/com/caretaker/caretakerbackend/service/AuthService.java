package com.caretaker.caretakerbackend.service;

import com.caretaker.caretakerbackend.dto.RegisterRequest;
import com.caretaker.caretakerbackend.entity.User;
import com.caretaker.caretakerbackend.repository.UserRepository;
import com.caretaker.caretakerbackend.util.PasswordUtil;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserRepository userRepository;

    public AuthService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public String register(RegisterRequest request) {

        User user = new User();
        user.setFullName(request.getFullName());
        user.setEmail(request.getEmail());
        user.setPassword(PasswordUtil.hash(request.getPassword()));

        userRepository.save(user);

        return "User registered successfully";
    }
}
