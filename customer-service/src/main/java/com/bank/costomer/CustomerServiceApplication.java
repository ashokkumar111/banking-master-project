package com.bank.costomer;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class CustomerServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(CustomerServiceApplication.class, args);
		System.out.println("Hello customer service....");

		/*
		  Previously:
		* CUSTOMER-SERVICE/LAPTOP-3E9410CQ.mshome.net:customer-service:8082
		Now:
		CUSTOMER-SERVICE/customer-service:8082
		* */
	}

}
