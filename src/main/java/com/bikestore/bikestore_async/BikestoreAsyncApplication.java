package com.bikestore.bikestore_async;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com.bikestore.bikestore_async")
public class BikestoreAsyncApplication {
	public static void main(String[] args) {
		SpringApplication.run(BikestoreAsyncApplication.class, args);
	}
}