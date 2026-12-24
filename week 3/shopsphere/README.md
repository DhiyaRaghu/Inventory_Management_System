# ShopSphere – Spring Boot REST API

## Project Overview

ShopSphere is a Java-based inventory and order management application developed using Spring Boot. It provides REST APIs to manage products, track inventory, and process customer orders.

The application uses Spring Data JPA for database operations and an H2 in-memory database for data storage.

## Technologies Used

- Java 26
- Spring Boot 4.0.11
- Spring Web
- Spring Data JPA
- H2 Database
- Maven
- IntelliJ IDEA
- Postman
- Git and GitHub

## Features

- Add new products.
- Retrieve all products.
- Retrieve a product by ID.
- Update product details.
- Delete products.
- Identify low-stock products.
- Create customer orders.
- Retrieve all orders.
- Retrieve orders by ID.
- Automatically reduce product stock when an order is placed.
- Validate product availability before placing orders.
- Handle exceptions with appropriate HTTP status codes.
- Maintain data consistency using transaction management.

## Project Structure

```text
shopsphere/
│
├── src/
│   └── main/
│       ├── java/
│       │   └── com/
│       │       └── shopsphere/
│       │           │
│       │           ├── ShopsphereApplication.java
│       │           │
│       │           ├── entity/
│       │           │   ├── Product.java
│       │           │   ├── Order.java
│       │           │   └── OrderItem.java
│       │           │
│       │           ├── repository/
│       │           │   ├── ProductRepository.java
│       │           │   └── OrderRepository.java
│       │           │
│       │           ├── service/
│       │           │   ├── ProductService.java
│       │           │   └── OrderService.java
│       │           │
│       │           ├── controller/
│       │           │   ├── ProductController.java
│       │           │   └── OrderController.java
│       │           │
│       │           └── exception/
│       │               ├── GlobalExceptionHandler.java
│       │               └── ResourceNotFoundException.java
│       │
│       └── resources/
│           └── application.properties
│
├── pom.xml
└── README.md
```

## Database Configuration

ShopSphere uses an H2 in-memory database.

Database name: `shopspheredb`

Database URL:

```text
jdbc:h2:mem:shopspheredb
```

Username: `sa`

Password: Leave empty.

H2 Console:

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

### Order APIs

| Method | Endpoint | Description |
|---|---|---|
| POST | `/orders` | Place a new order |
| GET | `/orders` | Retrieve all orders |
| GET | `/orders/{id}` | Retrieve order by ID |

## Sample API Requests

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

### 3. Update Product

**PUT** `/products/1`

Request Body:

```json
{
  "name": "Gaming Laptop",
  "price": 65000.00,
  "stockQuantity": 15
}
```

### 4. Place Order

**POST** `/orders`

Request Body:

```json
[
  {
    "product": {
      "id": 1,
      "name": "Gaming Laptop",
      "price": 65000.00,
      "stockQuantity": 15
    },
    "quantity": 2
  }
]
```

When an order is successfully placed, the corresponding product stock is automatically reduced.

## Exception Handling

The application implements centralized exception handling using `@RestControllerAdvice`.

| Scenario | HTTP Status |
|---|---|
| Successful request | 200 OK |
| Product/order created | 201 Created |
| Resource not found | 404 Not Found |
| Invalid input | 400 Bad Request |
| Unexpected server error | 500 Internal Server Error |
| Successful deletion | 204 No Content |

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

All REST API endpoints can be tested using Postman.

The following operations were tested:

- Product creation and retrieval.
- Product updates and deletion.
- Low-stock product retrieval.
- Order creation and retrieval.
- Automatic inventory reduction.
- Invalid order quantity validation.
- Insufficient stock validation.
- Product and order not-found exception handling.

## Key Concepts Learned

- Building RESTful APIs using Spring Boot.
- Dependency Injection.
- Layered application architecture.
- Entity mapping using JPA.
- Spring Data JPA repositories.
- H2 database integration.
- HTTP methods and status codes.
- Transaction management using `@Transactional`.
- Input validation.
- Centralized exception handling.
- API testing using Postman.

## Author

**Dhiya R**

B.E. Computer Science and Engineering

GitHub: [github.com/DhiyaRaghu](https://github.com/DhiyaRaghu)