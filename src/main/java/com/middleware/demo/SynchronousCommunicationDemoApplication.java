package com.middleware.demo;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

/**
 * Main Spring Boot Application for Synchronous Communication Demo
 * 
 * This application demonstrates synchronous communication patterns including:
 * - Synchronous REST API endpoints
 * - Request-Response communication
 * - Blocking operations and sequential processing
 * 
 * To run this application:
 * 1. From Eclipse: Right-click -> Run As -> Java Application
 * 2. From Maven: mvn spring-boot:run
 * 3. From JAR: java -jar target/synchronous-communication-demo-1.0.0.jar
 */
@SpringBootApplication
public class SynchronousCommunicationDemoApplication {

    private static final Logger logger = LoggerFactory.getLogger(SynchronousCommunicationDemoApplication.class);

    public static void main(String[] args) {
        logger.info("Starting Synchronous Communication Demo Application...");
        
        ConfigurableApplicationContext context = SpringApplication.run(SynchronousCommunicationDemoApplication.class, args);
        
        String port = context.getEnvironment().getProperty("server.port", "8080");
        logger.info("=================================================================");
        logger.info("Synchronous Communication Demo Application started successfully!");
        logger.info("Server running on port: {}", port);
        logger.info("API Base URL: http://localhost:{}/api/orders", port);
        logger.info("Health Check: http://localhost:{}/api/orders/health", port);
        logger.info("Actuator: http://localhost:{}/actuator/health", port);
        logger.info("=================================================================");
        logger.info("Available Endpoints:");
        logger.info("  GET    /api/orders           - Get all orders");
        logger.info("  GET    /api/orders/{id}      - Get specific order");
        logger.info("  POST   /api/orders           - Create new order");
        logger.info("  PUT    /api/orders/{id}      - Update existing order");
        logger.info("  DELETE /api/orders/{id}      - Delete order");
        logger.info("  GET    /api/orders/health    - Service health check");
        logger.info("=================================================================");
        
        // Add shutdown hook for graceful shutdown
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            logger.info("Shutting down Synchronous Communication Demo Application...");
            context.close();
        }));
    }
}