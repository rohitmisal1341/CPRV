package com.example.cprv.service;

import com.example.cprv.dto.LoginRequest;
import com.example.cprv.dto.LoginResponse;
import com.example.cprv.entity.User;
import com.example.cprv.enums.UserStatus;
import com.example.cprv.repository.UserRepository;
import com.example.cprv.security.JwtUtil;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthenticationService {
    
    private final UserRepository userRepository;
    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;
    private final PasswordEncoder passwordEncoder;
    
    public AuthenticationService(UserRepository userRepository, AuthenticationManager authenticationManager,
                                   JwtUtil jwtUtil, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.authenticationManager = authenticationManager;
        this.jwtUtil = jwtUtil;
        this.passwordEncoder = passwordEncoder;
    }
    
    public LoginResponse login(LoginRequest request) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
        );
        
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        String token = jwtUtil.generateToken(user.getEmail(), user.getRole().name());
        
        return new LoginResponse(token, user.getUserId(), user.getName(), user.getEmail(), user.getRole());
    }
    
    public User register(User user) {
        if (userRepository.existsByEmail(user.getEmail())) {
            throw new RuntimeException("Email already exists");
        }
        if (userRepository.existsByUserId(user.getUserId())) {
            throw new RuntimeException("User ID already exists");
        }
        
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        if (user.getStatus() == null) {
            user.setStatus(UserStatus.ACTIVE);
        }
        user.setCreatedAt(java.time.LocalDateTime.now().toString());
        user.setUpdatedAt(java.time.LocalDateTime.now().toString());
        
        return userRepository.save(user);
    }
}
