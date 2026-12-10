package com.durgasoft.employee;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/** Entry point for the employee command service. */
@SpringBootApplication
public class EmployeeCommandServiceApplication {

	/**
	 * Starts the Spring Boot application and its embedded HTTP server.
	 *
	 * <p>Spring Boot scans the application package for components and configures
	 * Spring MVC and JPA using the application's configuration. The resulting
	 * context serves employee commands and connects to the configured datasource.
	 *
	 * @param args command-line arguments passed to Spring Boot
	 */
	public static void main(String[] args) {
		SpringApplication.run(EmployeeCommandServiceApplication.class, args);
	}

}
