package com.studyhub.backend.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    private static final Logger logger = LoggerFactory.getLogger(EmailService.class);

    private final JavaMailSender mailSender;

    @Value("${spring.mail.username}")
    private String fromEmail;

    public EmailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    @Async
    public void sendTaskCompletedEmail(String toEmail, String username, String taskTitle, String subjectName) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setFrom(fromEmail);
            message.setTo(toEmail);
            message.setSubject("Task completed: " + taskTitle);
            message.setText(
                    "Hi " + username + ",\n\n" +
                            "You have completed the task \"" + taskTitle + "\" " +
                            "for the subject \"" + subjectName + "\".\n\n" +
                            "Keep up the good work!\n\n" +
                            "-- StudyHub"
            );
            mailSender.send(message);
            logger.info("Task completion email sent to {}", toEmail);
        } catch (Exception e) {
            logger.error("Failed to send email to {}: {}", toEmail, e.getMessage());
        }
    }

    @Async
    public void sendFeedbackReceivedEmail(String toEmail, String username) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setFrom(fromEmail);
            message.setTo(toEmail);
            message.setSubject("Thank you for your feedback!");
            message.setText(
                    "Hi " + username + ",\n\n" +
                            "We have received your feedback. Thank you for helping us improve StudyHub!\n\n" +
                            "-- StudyHub Team"
            );
            mailSender.send(message);
            logger.info("Feedback confirmation email sent to {}", toEmail);
        } catch (Exception e) {
            logger.error("Failed to send email to {}: {}", toEmail, e.getMessage());
        }
    }
}
