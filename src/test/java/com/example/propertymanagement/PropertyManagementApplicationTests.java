package com.example.propertymanagement;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertNotNull;

/**
 * JUnit 5 test class for {@link PropertyManagementApplication}.
 * <p>
 * This class contains test cases to verify that the Spring Boot application context loads successfully
 * and that the {@link PropertyManagementApplication} class is correctly configured as the entry point.
 * </p>
 *
 * @author Your Name
 * @version 1.0
 * @see PropertyManagementApplication
 * @see SpringBootTest
 * @since 2023-10-01
 */
@SpringBootTest
class PropertyManagementApplicationTest {

    /**
     * Tests that the Spring Boot application context loads successfully.
     * <p>
     * This test verifies that the application context is not null, indicating that the Spring Boot
     * application is correctly configured and can start without errors.
     * </p>
     *
     * @param context the {@link ApplicationContext} injected by Spring Boot for testing.
     */
    @Test
    @DisplayName("Test application context loads")
    void testApplicationContextLoads(ApplicationContext context) {
        // Assert
        assertNotNull(context, "Application context should not be null");
    }

    /**
     * Tests the {@link PropertyManagementApplication#main(String[])} method.
     * <p>
     * This test verifies that the `main` method runs without throwing any exceptions. It simulates
     * the execution of the `main` method in a controlled environment.
     * </p>
     */
    @Test
    @DisplayName("Test main method runs successfully")
    void testMainMethod() {
        // Arrange
        String[] args = {};

        // Act & Assert
        assertDoesNotThrow(() -> PropertyManagementApplication.main(args), "main method should run without exceptions");
    }
}