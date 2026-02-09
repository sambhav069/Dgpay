package com.example.notificatioon.service;

import lombok.RequiredArgsConstructor;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class NotificationService {

    private final JavaMailSender mailSender;

    public void sendNotification(String email,String orderId, String message) {

        SimpleMailMessage mail = new SimpleMailMessage();
        mail.setTo(email);
        mail.setSubject("Payment Notification");
        mail.setText(message + "\nOrder ID: " + orderId + "\nThank you for your purchase!");
        mail.setFrom("your_email@gmail.com");

        mailSender.send(mail);

        System.out.println("Mail sent to: " + email);

    }
}
