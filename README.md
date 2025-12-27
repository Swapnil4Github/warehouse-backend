# Warehouse Backend – Java Microservices Assignment

This repository contains two Spring Boot microservices:

- inventory-service (port 8081)
- order-service (port 8082)

They simulate an e-commerce scenario with inventory batches (with expiry dates) and order placement that checks and reserves inventory in real-time.

## Tech Stack
- Java 17
- Spring Boot 3.x
- Spring Web, Spring Data JPA
- H2 (in-memory)
- Liquibase (schema + CSV seed)
- JUnit 5, Mockito

## Project Structure
- inventory-service
  - Exposes:
    - GET `/inventory/{productId}`: list inventory batches sorted by expiry
    - POST `/inventory/update`: reserve inventory after an order
  - Factory Pattern: `InventoryAllocationStrategy` with `FEFOInventoryAllocationStrategy`
  - Liquibase: creates `product` and `inventory_batch`, then loads CSV data
- order-service
  - Exposes:
    - POST `/order`: places an order, calls Inventory Service to reserve stock
  - Uses `RestTemplate` to talk to Inventory Service
  - Liquibase: creates `orders` and loads CSV data

## Getting Started
Prerequisites: JDK 17+. Maven is not required; each module includes the Maven Wrapper (`mvnw`).

### 1) Build and Run
Open two terminals.

Terminal A – Inventory Service
- cd inventory-service
- ./mvnw -DskipTests clean package
- ./mvnw -DskipTests spring-boot:run

Terminal B – Order Service
- cd order-service
- ./mvnw -DskipTests clean package
- ./mvnw -DskipTests spring-boot:run

Liquibase will automatically create tables and import CSV data into H2 at startup.

### 2) H2 Consoles (optional)
Add the H2 console dependency if you need it, then configure spring.h2.console.*. Not required for this exercise.

## API Documentation

### Inventory Service (8081)
- GET `/inventory/{productId}`
  - Response example:
  ```json
  {
    "productId": 1001,
    "productName": "Laptop",
    "batches": [
      { "batchId": 1, "quantity": 50, "expiryDate": "2025-12-31" },
      { "batchId": 2, "quantity": 30, "expiryDate": "2026-03-15" }
    ]
  }
  ```
- POST `/inventory/update`
  - Request example:
  ```json
  { "productId": 1002, "quantity": 3 }
  ```
  - Response example:
  ```json
  {
    "productId": 1002,
    "quantity": 3,
    "reservedFromBatchIds": [9],
    "message": "Order placed. Inventory reserved."
  }
  ```

### Order Service (8082)
- POST `/order`
  - Request example:
  ```json
  { "productId": 1002, "quantity": 3 }
  ```
  - Response example:
  ```json
  {
    "orderId": 5012,
    "productId": 1002,
    "productName": "Smartphone",
    "quantity": 3,
    "status": "PLACED",
    "reservedFromBatchIds": [9],
    "message": "Order placed. Inventory reserved."
  }
  ```
 
## Swagger / OpenAPI
Swagger UI and OpenAPI docs are available once each service is running.

- Inventory Service (port 8081)
  - Swagger UI: http://localhost:8081/swagger-ui.html
  - OpenAPI JSON: http://localhost:8081/v3/api-docs

- Order Service (port 8082)
  - Swagger UI: http://localhost:8082/swagger-ui.html
  - OpenAPI JSON: http://localhost:8082/v3/api-docs

## Testing
Run tests per module using the wrapper.

Inventory Service
- cd inventory-service
- ./mvnw test

Order Service
- cd order-service
- ./mvnw test

Coverage includes:
- Unit tests using JUnit 5 and Mockito (e.g., FEFO strategy and OrderService logic)
- Integration tests using `@SpringBootTest` + H2 + Liquibase
  - Inventory Service: REST endpoints covered against seeded H2 data
  - Order Service: `POST /order` covered using `MockRestServiceServer` to stub Inventory Service calls
  - Ensures REST endpoints are exercised end-to-end at the web and persistence layers

## Extensibility (Factory Pattern)
The Inventory Service uses a Factory to select an inventory allocation strategy. Currently, FEFO (First-Expire-First-Out) is implemented. New strategies can be added and wired via the factory without changing controllers/services.

## Notes
- Swagger/OpenAPI is enabled via springdoc-openapi. See the Swagger / OpenAPI section above for URLs.
