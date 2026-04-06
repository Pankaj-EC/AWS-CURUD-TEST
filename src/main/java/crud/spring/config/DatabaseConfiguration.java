package crud.spring.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@Configuration
@EnableJpaRepositories(basePackages = "crud.spring.repository")
@EnableTransactionManagement
@EnableJpaAuditing
public class DatabaseConfiguration {
    // Database configuration is handled via application.properties
    // This class provides centralized configuration management
}
