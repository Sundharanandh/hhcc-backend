package com.cg.genai.hhccapplication.util;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Component;
@Component
public class MailService {
	 @Autowired
	    private JavaMailSender mailSender;

	    public void sendEmail(String to, String subject, String text) {
	    	System.out.println("Sending email to: " + to);
	    	System.out.println("Subject: " + subject);
	    	System.out.println("Text: " + text);
	        SimpleMailMessage message = new SimpleMailMessage();
	        message.setTo(to);
	        message.setSubject(subject);
	        message.setText(text);
	        mailSender.send(message);
	    }

}
