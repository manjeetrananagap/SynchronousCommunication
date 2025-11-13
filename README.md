# Synchronous Communication Demo

This project demonstrates synchronous communication patterns using Spring Boot REST API. It showcases how traditional request-response communication works where the client waits for the server to complete processing before receiving a response.

## Features

- **Synchronous REST API**: Traditional request-response pattern
- **Order Management**: CRUD operations for orders
- **Payment Validation**: Simulated blocking payment processing
- **Eclipse IDE Compatible**: Ready to import into Eclipse
- **Maven Project**: Standard Maven structure
- **Spring Boot**: Modern Java framework with embedded server

## Project Structure

```
synchronous-communication-demo/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/middleware/demo/
│   │   │       ├── SynchronousCommunicationDemoApplication.java
│   │   │       ├── controller/
│   │   │       │   └── OrderController.java
│   │   │       └── model/
│   │   │           └── Order.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
│       └── java/
├── .project                    # Eclipse project file
├── .classpath                  # Eclipse classpath configuration
├── .settings/                  # Eclipse settings
├── pom.xml                     # Maven configuration
└── README.md
```

## Requirements

- Java 17 or higher
- Maven 3.6 or higher
- Eclipse IDE (optional, but recommended)

## Getting Started

### Option 1: Import into Eclipse IDE

1. Open Eclipse IDE
2. Go to `File` → `Import`
3. Select `Existing Maven Projects`
4. Browse to the project directory
5. Click `Finish`
6. Right-click on the project → `Run As` → `Java Application`
7. Select `SynchronousCommunicationDemoApplication`

### Option 2: Command Line

```bash
# Navigate to project directory
cd synchronous-communication-demo

# Run with Maven
mvn spring-boot:run

# Or build and run JAR
mvn clean package
java -jar target/synchronous-communication-demo-1.0.0.jar
```

## API Endpoints

The application runs on `http://localhost:8080` by default.

### Order Management

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/orders` | Get all orders |
| GET | `/api/orders/{id}` | Get specific order |
| POST | `/api/orders` | Create new order |
| PUT | `/api/orders/{id}` | Update existing order |
| DELETE | `/api/orders/{id}` | Delete order |

### Health Check

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/orders/health` | Service health check |
| GET | `/actuator/health` | Spring Boot actuator health |

## Example Usage

### Create an Order

```bash
curl -X POST http://localhost:8080/api/orders \
  -H "Content-Type: application/json" \
  -d '{
    "customerId": "CUST001",
    "amount": 99.99
  }'
```

### Get an Order

```bash
curl http://localhost:8080/api/orders/{orderId}
```

### Get All Orders

```bash
curl http://localhost:8080/api/orders
```

## Synchronous Communication Characteristics

This demo illustrates the following synchronous communication patterns:

1. **Blocking Operations**: Client waits for server response
2. **Sequential Processing**: Operations happen one after another
3. **Immediate Response**: Server processes completely before responding
4. **Payment Validation**: Simulated 2-second blocking call to payment service
5. **Request-Response**: Traditional HTTP request-response cycle

## Order Processing Flow

1. Client sends POST request to create order
2. Server generates unique order ID
3. Server validates payment (2-second blocking operation)
4. Server updates order status based on validation
5. Server returns complete order details to client
6. Client receives response only after all processing is complete

## Configuration

Key configuration properties in `application.properties`:

- `server.port=8080`: Application port
- `logging.level.com.middleware.demo=INFO`: Logging level
- `spring.jackson.serialization.indent-output=true`: Pretty JSON output

## Development

### Eclipse IDE Setup

The project includes Eclipse configuration files:
- `.project`: Eclipse project definition
- `.classpath`: Java build path configuration
- `.settings/`: IDE-specific settings

### Maven Commands

```bash
# Compile
mvn compile

# Run tests
mvn test

# Package
mvn package

# Clean and package
mvn clean package

# Run application
mvn spring-boot:run
```

## Monitoring

- Application logs show detailed request/response flow
- Health check endpoint: `/api/orders/health`
- Spring Boot Actuator: `/actuator/health`

## Next Steps

This synchronous demo can be extended with:
- Database integration (JPA/Hibernate)
- Security (Spring Security)
- API documentation (Swagger/OpenAPI)
- Unit and integration tests
- Docker containerization
- Asynchronous communication patterns (message queues, events)