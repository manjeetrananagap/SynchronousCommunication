package com.middleware.demo.controller;

import com.middleware.demo.model.Order;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Demo 1: Synchronous REST API - Order Service
 * 
 * This controller demonstrates synchronous communication patterns where:
 * - Client sends request and waits for response
 * - Server processes request completely before responding
 * - All operations are blocking and sequential
 */
@RestController
@RequestMapping("/api/orders")
@CrossOrigin(origins = "*")
public class OrderController {

    private static final Logger logger = LoggerFactory.getLogger(OrderController.class);
    
    // Thread-safe in-memory storage for demo purposes
    private final Map<String, Order> orders = new ConcurrentHashMap<>();

    /**
     * Synchronous GET - Request-Response pattern
     * Client waits for complete response before proceeding
     */
    @GetMapping("/{orderId}")
    public ResponseEntity<Order> getOrder(@PathVariable String orderId) {
        logger.info("Received synchronous GET request for order: {}", orderId);
        
        Order order = orders.get(orderId);
        if (order != null) {
            logger.info("Order found: {}", order);
            return ResponseEntity.ok(order);
        }
        
        logger.warn("Order not found: {}", orderId);
        return ResponseEntity.notFound().build();
    }

    /**
     * Get all orders - Synchronous operation
     */
    @GetMapping
    public ResponseEntity<Collection<Order>> getAllOrders() {
        logger.info("Received synchronous GET request for all orders");
        return ResponseEntity.ok(orders.values());
    }

    /**
     * Synchronous POST - Create order and wait for complete processing
     * This demonstrates blocking synchronous communication where:
     * 1. Order is created
     * 2. Payment is validated (blocking call)
     * 3. Order status is updated
     * 4. Response is sent back to client
     */
    @PostMapping
    public ResponseEntity<Order> createOrder(@Valid @RequestBody Order order) {
        logger.info("Received synchronous POST request to create order: {}", order);
        
        // Generate unique ID and set initial status
        order.setId(UUID.randomUUID().toString());
        order.setStatus("CREATED");
        order.setTimestamp(new Date());

        // Store the order
        orders.put(order.getId(), order);
        logger.info("Order stored with ID: {}", order.getId());

        // Simulate synchronous processing - client waits for this to complete
        processOrder(order);

        logger.info("Order processing completed: {}", order);
        return ResponseEntity.status(HttpStatus.CREATED).body(order);
    }

    /**
     * Synchronous PUT - Update existing order
     */
    @PutMapping("/{orderId}")
    public ResponseEntity<Order> updateOrder(@PathVariable String orderId, 
                                           @Valid @RequestBody Order updatedOrder) {
        logger.info("Received synchronous PUT request for order: {}", orderId);
        
        Order existingOrder = orders.get(orderId);
        if (existingOrder == null) {
            logger.warn("Order not found for update: {}", orderId);
            return ResponseEntity.notFound().build();
        }

        // Update order details
        existingOrder.setCustomerId(updatedOrder.getCustomerId());
        existingOrder.setAmount(updatedOrder.getAmount());
        existingOrder.setTimestamp(new Date());

        // Reprocess the updated order synchronously
        processOrder(existingOrder);

        logger.info("Order updated successfully: {}", existingOrder);
        return ResponseEntity.ok(existingOrder);
    }

    /**
     * Synchronous DELETE - Remove order
     */
    @DeleteMapping("/{orderId}")
    public ResponseEntity<Void> deleteOrder(@PathVariable String orderId) {
        logger.info("Received synchronous DELETE request for order: {}", orderId);
        
        Order removedOrder = orders.remove(orderId);
        if (removedOrder != null) {
            logger.info("Order deleted successfully: {}", orderId);
            return ResponseEntity.noContent().build();
        }
        
        logger.warn("Order not found for deletion: {}", orderId);
        return ResponseEntity.notFound().build();
    }

    /**
     * Synchronous order processing - demonstrates blocking operations
     * In real applications, this might involve:
     * - Database transactions
     * - External service calls
     * - Business rule validation
     */
    private void processOrder(Order order) {
        logger.info("Starting synchronous processing for order: {}", order.getId());
        
        // Simulate payment validation (blocking call)
        boolean paymentValid = validatePayment(order);

        if (paymentValid) {
            order.setStatus("CONFIRMED");
            logger.info("Order confirmed after payment validation: {}", order.getId());
        } else {
            order.setStatus("REJECTED");
            logger.warn("Order rejected due to payment validation failure: {}", order.getId());
        }
        
        // Update timestamp after processing
        order.setTimestamp(new Date());
    }

    /**
     * Simulates external payment service call - synchronous blocking operation
     * In real scenarios, this would be a call to payment gateway, bank API, etc.
     */
    private boolean validatePayment(Order order) {
        logger.info("Validating payment for order: {} with amount: {}", 
                   order.getId(), order.getAmount());
        
        try {
            // Simulate external payment service call - blocking for 2 seconds
            Thread.sleep(2000);
            
            // Simple validation logic for demo
            boolean isValid = order.getAmount() > 0 && order.getAmount() <= 10000;
            
            logger.info("Payment validation result for order {}: {}", 
                       order.getId(), isValid ? "VALID" : "INVALID");
            
            return isValid;
            
        } catch (InterruptedException e) {
            logger.error("Payment validation interrupted for order: {}", order.getId(), e);
            Thread.currentThread().interrupt();
            return false;
        }
    }

    /**
     * Health check endpoint - synchronous
     */
    @GetMapping("/health")
    public ResponseEntity<Map<String, Object>> health() {
        Map<String, Object> health = new HashMap<>();
        health.put("status", "UP");
        health.put("service", "Order Service");
        health.put("timestamp", new Date());
        health.put("totalOrders", orders.size());
        
        return ResponseEntity.ok(health);
    }
}