package com.example.learning;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import static org.springframework.boot.test.context.SpringBootTest.WebEnvironment.RANDOM_PORT;

@SpringBootTest(webEnvironment = RANDOM_PORT)
@Testcontainers
public abstract class IntegrationTest {

    @Container
    static PostgreSQLContainer<?> postgreSQLContainer =
            new PostgreSQLContainer<>("postgres:16");

    @DynamicPropertySource
    static void configurePropetries(DynamicPropertyRegistry registry) {
        registry.add("spring.datasource.url", IntegrationTest.postgreSQLContainer::getJdbcUrl);
        registry.add("spring.datasource.username", IntegrationTest.postgreSQLContainer::getUsername);
        registry.add("spring.datasource.password", IntegrationTest.postgreSQLContainer::getPassword);
    }
}

