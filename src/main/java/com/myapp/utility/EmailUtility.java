package com.myapp.utility;

import com.myapp.exception.EmailException;
import jakarta.mail.MessagingException;
import jakarta.mail.SendFailedException;
import jakarta.mail.internet.MimeMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.MailAuthenticationException;
import org.springframework.mail.MailSendException;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Component;


@Component
public class EmailUtility {
    @Autowired
    private JavaMailSender javaMailSender;

    public void send(String to, String subject, String message) throws EmailException {
        MimeMessage mimeMessage = this.javaMailSender.createMimeMessage();

        try {
            MimeMessageHelper helper = new MimeMessageHelper(mimeMessage);
            helper.setTo(to);
            helper.setSubject(subject);
            helper.setText(message);

            this.javaMailSender.send(mimeMessage);
        }
        catch (MailAuthenticationException | MailSendException | MessagingException  exception) {
            System.out.println("Inside Catch..");
            throw new EmailException(exception.getMessage());
        }

        System.out.println("Account confirmation email has been sent to {}");
    }
}
