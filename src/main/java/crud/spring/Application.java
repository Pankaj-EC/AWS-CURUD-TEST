package crud.spring;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

/**
 * Main Spring Boot Application Class
 * 
 * This is a complete CRUD application with:
 * - REST API endpoints for Product management
 * - Amazon RDS integration
 * - Service layer for business logic
 * - Repository layer for data access
 * - Exception handling
 * - DTO mapping
 * 
 * @author Senior Spring Boot Developer
 * @version 1.0.0
 */
@SpringBootApplication
@ComponentScan(basePackages = {
    "crud.spring.controller",
    "crud.spring.service",
    "crud.spring.repository",
    "crud.spring.exception",
    "crud.spring.config",
    "crud.spring.util"
})
public class Application {

	public static void main(String[] args) {
		SpringApplication.run(Application.class, args);
	}

}
