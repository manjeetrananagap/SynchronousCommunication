# Synchronous Communication Demo

A Spring Boot application demonstrating synchronous communication patterns with Eclipse IDE compatibility.

## Overview

This project showcases synchronous request-response communication patterns using Spring Boot REST APIs. The application implements an Order Service that demonstrates blocking, synchronous operations including payment validation.

## Features

- **Synchronous REST API**: Traditional request-response pattern
- **Order Management**: CRUD operations for orders
- **Payment Validation**: Simulated blocking payment service call (2-second delay)
- **Health Monitoring**: Service health check endpoint
- **Eclipse IDE Compatible**: Includes Eclipse project configuration files
- **Spring Boot Actuator**: Built-in monitoring and management endpoints

## Technology Stack

- **Java 21**
- **Spring Boot 3.1.5**
- **Spring Web MVC**
- **Spring Boot Actuator**
- **Spring Boot DevTools**
- **Jackson JSON Processing**
- **Maven 3.x**

## API Endpoints

### Order Management
- `GET /api/orders` - Retrieve all orders
- `GET /api/orders/{id}` - Retrieve specific order by ID
- `POST /api/orders` - Create new order (includes synchronous payment validation)
- `PUT /api/orders/{id}` - Update existing order
- `DELETE /api/orders/{id}` - Delete order

### Health Check
- `GET /api/orders/health` - Service health status

### Spring Boot Actuator
- `GET /actuator/health` - Application health status
- `GET /actuator/info` - Application information

## Synchronous Communication Patterns Demonstrated

1. **Request-Response Pattern**: All endpoints follow traditional synchronous request-response model
2. **Blocking Operations**: Payment validation includes a 2-second blocking operation
3. **Immediate Response**: Client waits for complete processing before receiving response
4. **Error Handling**: Synchronous error responses for invalid requests

## Getting Started

### Prerequisites
- Java 21 or higher
- Maven 3.6 or higher
- Eclipse IDE (optional, for IDE integration)

### Running the Application

1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd synchronous-communication-demo
   ```

2. **Build the project**
   ```bash
   mvn clean compile
   ```

3. **Run the application**
   ```bash
   mvn spring-boot:run
   ```

4. **Access the application**
   - Base URL: http://localhost:8080
   - API Base: http://localhost:8080/api/orders
   - Health Check: http://localhost:8080/api/orders/health

## Testing the Synchronous Communication

### Create an Order (Demonstrates Blocking Behavior)
```bash
curl -X POST http://localhost:8080/api/orders \
  -H "Content-Type: application/json" \
  -d '{"customerId": "CUST001", "amount": 99.99}'
```

**Expected Behavior**: 
- Request blocks for ~2 seconds during payment validation
- Returns complete order with CONFIRMED status
- Demonstrates synchronous processing

### Retrieve Order
```bash
curl -X GET http://localhost:8080/api/orders/{order-id}
```

### Health Check
```bash
curl -X GET http://localhost:8080/api/orders/health
```

## Key Synchronous Communication Characteristics

1. **Blocking Nature**: Client waits for server to complete processing
2. **Immediate Response**: Full result returned in single response
3. **Simple Error Handling**: Errors returned immediately in response
4. **Resource Coupling**: Client and server are tightly coupled during request
5. **Predictable Flow**: Linear request -> process -> response pattern

## License

This project is created for educational purposes to demonstrate synchronous communication patterns in Spring Boot applications.