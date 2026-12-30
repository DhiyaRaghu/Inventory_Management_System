# ShopSphere – Spring Boot REST API

## Project Overview

ShopSphere is a Java-based inventory and order management application developed using Spring Boot. It provides REST APIs to manage products, track inventory, and process customer orders.

The application uses Spring Data JPA for database operations and an H2 in-memory database for data storage.

It follows a layered architecture with separate controllers, services, repositories, entities, and DTOs.

## Technologies Used

- Java 26
- Spring Boot 4.0.11
- Spring Web
- Spring Data JPA
- Spring Boot Validation
- H2 Database
- Maven
- JUnit 5
- Mockito
- Springdoc OpenAPI (Swagger)
- IntelliJ IDEA
- Postman
- Git and GitHub

## Features

### Product Management
- Add new products.
- Retrieve all products.
- Retrieve a product by ID.
- Update product details.
- Delete products.
- Identify low-stock products.
- Retrieve stock quantity by product ID.

### Order Management
- Create customer orders.
- Retrieve all orders.
- Retrieve orders by ID.
- Automatically reduce product stock when an order is placed.
- Validate product availability before placing orders.
- Reject orders when stock is insufficient.

### API Validation and Error Handling
- Validate incoming requests using Bean Validation.
- Use DTOs to separate API requests from database entities.
- Handle exceptions centrally using `@RestControllerAdvice`.
- Return appropriate HTTP status codes and error messages.

### Testing and Documentation
- Automated service-layer tests using JUnit and Mockito.
- API documentation using Swagger UI.
- Transaction management using `@Transactional`.

## Project Structure

```text
shopsphere/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── shopsphere/
│   │   │           │
│   │   │           ├── ShopsphereApplication.java
│   │   │           │
│   │   │           ├── entity/
│   │   │           │   ├── Product.java
│   │   │           │   ├── Order.java
│   │   │           │   └── OrderItem.java
│   │   │           │
│   │   │           ├── dto/
│   │   │           │   ├── CreateProductRequest.java
│   │   │           │   ├── PlaceOrderRequest.java
│   │   │           │   └── OrderItemRequest.java
│   │   │           │
│   │   │           ├── repository/
│   │   │           │   ├── ProductRepository.java
│   │   │           │   └── OrderRepository.java
│   │   │           │
│   │   │           ├── service/
│   │   │           │   ├── ProductService.java
│   │   │           │   └── OrderService.java
│   │   │           │
│   │   │           ├── controller/
│   │   │           │   ├── ProductController.java
│   │   │           │   └── OrderController.java
│   │   │           │
│   │   │           └── exception/
│   │   │               ├── GlobalExceptionHandler.java
│   │   │               ├── ResourceNotFoundException.java
│   │   │               ├── ProductNotFoundException.java
│   │   │               └── InsufficientStockException.java
│   │   │
│   │   └── resources/
│   │       └── application.properties
│   │
│   └── test/
│       └── java/
│           └── com/
│               └── shopsphere/
│                   └── OrderServiceTest.java
│
├── pom.xml
└── README.md
```

## Database Configuration

ShopSphere uses an H2 in-memory database.

**Database name:** `shopspheredb`

**Database URL:**

```text
jdbc:h2:mem:shopspheredb
```

**Username:** `sa`

**Password:** Leave empty.

**H2 Console:**

```text
http://localhost:8080/h2-console
```

Note: Since the application uses an in-memory database, its data is reset when the application restarts.

## REST API Endpoints

### Product APIs

| Method | Endpoint | Description |
|---|---|---|
| POST | `/products` | Add a new product |
| GET | `/products` | Retrieve all products |
| GET | `/products/{id}` | Retrieve product by ID |
| PUT | `/products/{id}` | Update product |
| DELETE | `/products/{id}` | Delete product |
| GET | `/products/low-stock?threshold=5` | Retrieve low-stock products |
| GET | `/products/{id}/stock` | Retrieve stock quantity by product ID |

### Order APIs

| Method | Endpoint | Description |
|---|---|---|
| POST | `/orders` | Place a new order |
| GET | `/orders` | Retrieve all orders |
| GET | `/orders/{id}` | Retrieve order by ID |

## Sample API Requests

All request bodies should use JSON.

### 1. Add Product

**POST** `/products`

Request Body:

```json
{
  "name": "Laptop",
  "price": 55000.00,
  "stockQuantity": 20
}
```

### 2. Retrieve All Products

**GET** `/products`

### 3. Retrieve Product by ID

**GET** `/products/1`

### 4. Update Product

**PUT** `/products/1`

Request Body:

```json
{
  "name": "Gaming Laptop",
  "price": 65000.00,
  "stockQuantity": 15
}
```

### 5. Retrieve Low-Stock Products

**GET** `/products/low-stock?threshold=5`

### 6. Retrieve Product Stock

**GET** `/products/1/stock`

Returns the current stock quantity of the specified product.

### 7. Place Order

**POST** `/orders`

Request Body:

```json
{
  "items": [
    {
      "productId": 1,
      "quantity": 2
    }
  ]
}
```

When an order is successfully placed:

- Product availability is checked.
- The requested quantity is validated.
- An order is created with `PENDING` status.
- Product stock is automatically reduced.
- The transaction ensures that unsuccessful orders do not reduce stock.

### 8. Retrieve All Orders

**GET** `/orders`

### 9. Retrieve Order by ID

**GET** `/orders/1`

## Input Validation

ShopSphere uses Jakarta Bean Validation annotations to validate incoming API requests.

Examples include:

- `@NotBlank` – Product name cannot be empty.
- `@NotNull` – Required fields cannot be null.
- `@Positive` – Price, product ID, and quantity must be positive.
- `@PositiveOrZero` – Stock quantity cannot be negative.
- `@NotEmpty` – An order must contain at least one item.
- `@Valid` – Triggers validation of request objects and nested order items.

Invalid requests return a structured JSON error response.

## Exception Handling

The application implements centralized exception handling using `@RestControllerAdvice`.

| Scenario | HTTP Status |
|---|---|
| Successful request | 200 OK |
| Product/order created | 201 Created |
| Resource not found | 404 Not Found |
| Invalid input | 400 Bad Request |
| Insufficient stock | 400 Bad Request |
| Unexpected server error | 500 Internal Server Error |
| Successful deletion | 204 No Content |

## API Documentation – Swagger

ShopSphere uses Springdoc OpenAPI to generate interactive API documentation.

After starting the application, access:

**Swagger UI:**

```text
http://localhost:8080/swagger-ui.html
```

**OpenAPI JSON:**

```text
http://localhost:8080/v3/api-docs
```

Swagger UI allows developers to explore API endpoints, view request and response formats, and execute API requests directly from the browser.

## Automated Testing

ShopSphere uses JUnit 5 and Mockito for service-layer unit testing.

The `OrderServiceTest` class contains four test cases:

1. Successful order placement.
2. Order rejection when stock is insufficient.
3. Handling a product that does not exist.
4. Verifying that product stock is reduced after a successful order.

### Run Tests

Open the terminal in the project root directory and execute:

```powershell
.\mvnw.cmd test
```

The build should complete successfully when all tests pass.

## How to Run the Application

1. Clone or download the ShopSphere repository.
2. Open the project in IntelliJ IDEA.
3. Ensure Java 26 is configured.
4. Allow Maven to download the required dependencies.
5. Open `ShopsphereApplication.java`.
6. Run the application.
7. Wait until Spring Boot starts successfully.

The application runs at:

```text
http://localhost:8080
```

## API Testing

REST API endpoints were tested using Postman.

The following operations were tested:

- Product creation and retrieval.
- Product updates and deletion.
- Low-stock product retrieval.
- Product stock retrieval.
- Order creation and retrieval.
- Automatic inventory reduction.
- Invalid order quantity validation.
- Insufficient stock validation.
- Product and order not-found exception handling.
- Transaction rollback after unsuccessful order placement.

Automated service-layer tests were also executed using Maven.

## Key Concepts Learned

- Building RESTful APIs using Spring Boot.
- Dependency Injection.
- Layered application architecture.
- Entity mapping using JPA.
- Spring Data JPA repositories.
- H2 database integration.
- Data Transfer Objects (DTOs).
- Bean Validation.
- Centralized exception handling.
- Transaction management using `@Transactional`.
- Unit testing using JUnit and Mockito.
- API documentation using Swagger and OpenAPI.
- API testing using Postman.
- Maven build and dependency management.

## Internship

This project was built during the remote [Spring Boot internship](https://www.skill-me-intern.in/internships/java-spring-boot?utm_source=github&utm_medium=readme&utm_campaign=project_readme) at [SkillMe](https://www.skill-me-intern.in/?utm_source=github&utm_medium=readme). Each weekly milestone was reviewed and approved by the SkillMe team.

[![SkillMe Spring Boot internship](https://img.shields.io/static/v1?label=SkillMe&message=Spring%20Boot%20internship&color=4f46e5)](https://www.skill-me-intern.in/portfolio.html?student_id=2068)

Verified Proof of Work: https://www.skill-me-intern.in/portfolio.html?student_id=2068

## Author
**Dhiya R**

GitHub: github.com/DhiyaRaghu
