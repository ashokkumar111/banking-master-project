package com.bank.gateway;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ApiGatewayApplication {

	public static void main(String[] args) {
		SpringApplication.run(ApiGatewayApplication.class, args);
		System.out.println("Hello Api Gateway.......");



		/**
		 * these url use for check and debug data.
		 * http://localhost:8888/api-gateway/dev
		 * http://localhost:8080/actuator/gateway/routes
		 *
		 * 1.Your request successfully reached API Gateway.
		 *2.JWT authentication appears to have passed.
		 *3.Gateway matched the customer-service route.
		 *4.Gateway tried to discover Customer Service through Eureka.
		 *5.DNS resolution failed because the hostname registered in Eureka is not resolvable.
		 *
		 * issue was in 5 point.
		 *
		 * Solution of 5 point:-
		 *  Previously: customer service register in eureka service registry by given name so
		 *  "CUSTOMER-SERVICE/LAPTOP-3E9410CQ.mshome.net:customer-service:8082"
		 * Now: need to more configuration in yaml file of customer-service, register by below given name
		 * 	"CUSTOMER-SERVICE/customer-service:8082"
		 * **/

	}
}
