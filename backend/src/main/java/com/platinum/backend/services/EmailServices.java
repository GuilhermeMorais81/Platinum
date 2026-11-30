package com.platinum.backend.services;

import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

@Service 
@RequiredArgsConstructor 
public class EmailServices {
    private final JavaMailSender mailSender;
    private static final String SENDER = "esfigie76@gmail.com";

    public void send(String to, String subject, String body) {
        var message = new SimpleMailMessage();
        message.setTo(to);
        message.setSubject(subject);
        message.setText(body);
        message.setFrom(SENDER);
        mailSender.send(message);
    }
}
