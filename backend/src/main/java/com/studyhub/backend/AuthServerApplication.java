package com.studyhub.backend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class AuthServerApplication {
	// The main class that starts the Spring Boot application
	public static void main(String[] args) {
		// Starts the server on port 8090
		SpringApplication.run(AuthServerApplication.class, args);
	}
}
