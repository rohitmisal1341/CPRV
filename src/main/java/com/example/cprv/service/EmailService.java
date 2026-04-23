package com.example.cprv.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.JavaMailSenderImpl;
import org.springframework.stereotype.Service;

import java.util.Properties;

@Service
public class EmailService {
    
    @Value("${spring.mail.host:smtp.gmail.com}")
    private String mailHost;
    
    @Value("${spring.mail.port:587}")
    private int mailPort;
    
    @Value("${spring.mail.username:}")
    private String mailUsername;
    
    @Value("${spring.mail.password:}")
    private String mailPassword;
    
    @Value("${spring.mail.properties.mail.smtp.auth:true}")
    private String mailAuth;
    
    @Value("${spring.mail.properties.mail.smtp.starttls.enable:true}")
    private String mailStarttls;
    
    public JavaMailSender getJavaMailSender() {
        JavaMailSenderImpl mailSender = new JavaMailSenderImpl();
        mailSender.setHost(mailHost);
        mailSender.setPort(mailPort);
        mailSender.setUsername(mailUsername);
        mailSender.setPassword(mailPassword);
        
        Properties props = mailSender.getJavaMailProperties();
        props.put("mail.smtp.auth", mailAuth);
        props.put("mail.smtp.starttls.enable", mailStarttls);
        props.put("mail.smtp.ssl.trust", mailHost);
        
        return mailSender;
    }
    
    public void sendEmail(String to, String subject, String text) {
        try {
            JavaMailSender mailSender = getJavaMailSender();
            SimpleMailMessage message = new SimpleMailMessage();
            message.setFrom(mailUsername);
            message.setTo(to);
            message.setSubject(subject);
            message.setText(text);
            
            mailSender.send(message);
        } catch (Exception e) {
            System.out.println("Failed to send email: " + e.getMessage());
        }
    }
    
    public void sendPasswordResetEmail(String to, String resetToken) {
        String subject = "Password Reset Request";
        String text = "You have requested a password reset. Your reset token is: " + resetToken + 
                      "\n\nThis token will expire in 30 minutes.\n\nIf you did not request this, please ignore this email.";
        sendEmail(to, subject, text);
    }
    
    public void sendWelcomeEmail(String to, String name) {
        String subject = "Welcome to CPRV System";
        String text = "Dear " + name + ",\n\nWelcome to the Client Project Resource Management System. " +
                      "Your account has been successfully created.\n\n" +
                      "Please log in to start managing your projects, tasks, and resources.\n\n" +
                      "Best regards,\nCPRV Team";
        sendEmail(to, subject, text);
    }
}
