package com.isitphishi.phishing;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan("com.isitphishi")
public class PhishingApiApplication {

	public static void main(String[] args) {
		SpringApplication.run(PhishingApiApplication.class, args);
	}

}
