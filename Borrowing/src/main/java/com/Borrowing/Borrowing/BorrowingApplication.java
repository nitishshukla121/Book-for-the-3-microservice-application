package com.Borrowing.Borrowing;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@EnableFeignClients(basePackages = "com.Borrowing.Client")  
@ComponentScan(basePackages = {"com.Borrowing"})
public class BorrowingApplication {
	public static void main(String[] args) {
		SpringApplication.run(BorrowingApplication.class, args);
	}
}
