package com.portfolio.backend.utils;

import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Component;

@Component
public class EmailSender {

    private final JavaMailSender mailSender;

    public EmailSender(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    public void sendContactMail(String name, String email, String message) {
        SimpleMailMessage mail = new SimpleMailMessage();
        mail.setTo("your_email@gmail.com"); // 👈 Your email to receive the contact
        mail.setSubject("New Contact Message from Portfolio");
        mail.setText("From: " + name + " <" + email + ">\n\n" + message);

        mailSender.send(mail);
    }
}

