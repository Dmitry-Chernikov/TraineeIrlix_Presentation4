package com.irlix.presentation4.PayClient;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;


@Configuration
@ComponentScan(basePackages = "com.irlix.presentation4.PayClient")
@SpringBootApplication
public class PayClientApplication {

	public static void main(String[] args) {
		SpringApplication.run(PayClientApplication.class, args);
	}

}
