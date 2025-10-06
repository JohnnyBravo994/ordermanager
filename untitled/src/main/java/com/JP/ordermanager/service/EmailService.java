package com.JP.ordermanager.service;

import javax.enterprise.context.ApplicationScoped;
import java.util.logging.Logger;

@ApplicationScoped
public class EmailService {
    private static final Logger logger = Logger.getLogger(EmailService.class.getName());

    public void sendEmail(String toEmail, String subject, String message) {
        logger.info("📧 EMAIL SENT:\n" +
                "To: " + toEmail + "\n" +
                "Subject: " + subject + "\n" +
                "Message: " + message + "\n");

        System.out.println("=== EMAIL NOTIFICATION ===");
        System.out.println("To: " + toEmail);
        System.out.println("Subject: " + subject);
        System.out.println("Message: " + message);
        System.out.println("==========================");
    }
}