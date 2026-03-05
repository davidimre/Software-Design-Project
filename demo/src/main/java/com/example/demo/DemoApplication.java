package com.example.demo;

import com.example.demo.service.impl.EmailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DemoApplication implements CommandLineRunner {

	@Autowired
	private EmailService emailService;

	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
	}


	@Override
	public void run(String... args) throws Exception {

		String toEmail = "imredavidandrei@gmail.com";
		String subject = "Ba mail from Spring Boot";
		String body = "This is a test email sent from a Spring Boot application.";


		emailService.sendSimpleEmail(toEmail, subject, body);


		String toEmail1 = "imredavidandrei2@gmail.com";
		String subject1 = "Tennis tournament";
		String body1 = "You have been accepted to the Tennis Tournament.See you there! ";

		emailService.sendSimpleEmail(toEmail1, subject1, body1);

	}
}

