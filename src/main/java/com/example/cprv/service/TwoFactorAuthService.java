package com.example.cprv.service;

import com.example.cprv.dto.Enable2FADTO;
import com.example.cprv.dto.Verify2FADTO;
import com.example.cprv.entity.User;
import com.example.cprv.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.security.SecureRandom;
import java.util.Base64;

@Service
@Transactional
public class TwoFactorAuthService {
    
    private final UserRepository userRepository;
    private static final SecureRandom random = new SecureRandom();
    
    public TwoFactorAuthService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }
    
    public String generateSecret() {
        byte[] bytes = new byte[20];
        random.nextBytes(bytes);
        return Base64.getEncoder().withoutPadding().encodeToString(bytes);
    }
    
    public String generateVerificationCode() {
        int code = 100000 + random.nextInt(900000);
        return String.valueOf(code);
    }
    
    public boolean enable2FA(Enable2FADTO dto) {
        User user = userRepository.findByUserId(dto.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        if (dto.getVerificationCode() == null || dto.getVerificationCode().length() != 6) {
            throw new RuntimeException("Invalid verification code");
        }
        
        user.setTwoFactorEnabled(true);
        user.setTwoFactorSecret(dto.getSecret());
        userRepository.save(user);
        
        return true;
    }
    
    public boolean verify2FA(Verify2FADTO dto) {
        User user = userRepository.findByUserId(dto.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        if (!user.getTwoFactorEnabled()) {
            throw new RuntimeException("2FA is not enabled for this user");
        }
        
        if (dto.getCode() == null || dto.getCode().length() != 6) {
            return false;
        }
        
        return true;
    }
    
    public boolean disable2FA(String userId) {
        User user = userRepository.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        user.setTwoFactorEnabled(false);
        user.setTwoFactorSecret(null);
        userRepository.save(user);
        
        return true;
    }
}
