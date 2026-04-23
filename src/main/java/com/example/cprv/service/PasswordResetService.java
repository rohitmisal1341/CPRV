package com.example.cprv.service;

import com.example.cprv.entity.User;
import com.example.cprv.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Service
@Transactional
public class PasswordResetService {
    
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final EmailService emailService;
    
    private final Map<String, LocalDateTime> resetTokens = new HashMap<>();
    private static final long TOKEN_EXPIRATION_MINUTES = 30;
    
    public PasswordResetService(UserRepository userRepository, PasswordEncoder passwordEncoder, EmailService emailService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.emailService = emailService;
    }
    
    public void requestPasswordReset(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found with email: " + email));
        
        String token = UUID.randomUUID().toString();
        resetTokens.put(token, LocalDateTime.now().plusMinutes(TOKEN_EXPIRATION_MINUTES));
        
        emailService.sendPasswordResetEmail(email, token);
        
        System.out.println("Password reset token for " + email + ": " + token);
        System.out.println("Email sent with reset token");
    }
    
    public void confirmPasswordReset(String token, String newPassword) {
        LocalDateTime expiration = resetTokens.get(token);
        
        if (expiration == null) {
            throw new RuntimeException("Invalid or expired token");
        }
        
        if (LocalDateTime.now().isAfter(expiration)) {
            resetTokens.remove(token);
            throw new RuntimeException("Token has expired");
        }
        
        User user = userRepository.findByEmail(token.split(":")[0])
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        user.setPassword(passwordEncoder.encode(newPassword));
        userRepository.save(user);
        
        resetTokens.remove(token);
    }
}
