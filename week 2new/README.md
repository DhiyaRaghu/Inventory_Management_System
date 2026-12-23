# Inventory and Order Management System

## Project Description

The Inventory and Order Management System is a console-based Java
application developed to manage product details, track stock quantities,
and process orders.

Users can add products, view inventory, update stock, place orders
containing multiple items, and view order history. The application uses
text files to save and load product and order information so that data
is retained between application sessions.

## Features

-   Add new products with ID, name, price, and stock quantity.
-   View all available products.
-   Increase or decrease product stock.
-   Validate stock availability before placing an order.
-   Reject an entire order if any item has insufficient stock.
-   Place orders containing multiple products.
-   View order history.
-   Save and load product and order data using text files.
-   Handle missing or corrupted data files using exception handling.

## Technologies and Concepts Used

-   Java
-   Object-Oriented Programming
-   Classes and Objects
-   Composition
-   ArrayList and List
-   HashMap
-   Enum
-   File Handling (`BufferedReader` and `BufferedWriter`)
-   Exception Handling
-   Java Packages

## Project Structure

``` text
InventoryManagementSystem/
└── src/
    ├── product/
    │   └── Product.java
    ├── inventory/
    │   └── Inventory.java
    ├── Orders/
    │   ├── Order.java
    │   ├── OrderItem.java
    │   └── OrderService.java
    ├── storage/
    │   └── FileStorage.java
    └── main/
        └── Main.java
```

The application also creates or uses `products.txt` and `orders.txt` to
store data. Their location depends on the application's working
directory.

## Application Menu

``` text
===== INVENTORY MANAGEMENT SYSTEM =====

1. Add Product
2. List Products
3. Increase Stock
4. Decrease Stock
5. Place Order
6. View Order History
7. Exit
```

## How the Application Works

1.  When the application starts, it attempts to load saved products and
    orders from the text files.
2.  The user can add products and manage their stock quantities.
3.  To place an order, the user enters product IDs and quantities.
4.  The system validates all order items before changing stock.
5.  If a product is unavailable or the requested quantity exceeds
    available stock, the order is rejected and stock is not reduced.
6.  When an order is successful, the stock is updated and the order is
    added to the order history.
7.  When the user selects Exit, product and order information is saved
    to the text files.

## Order Status

Orders use an enum with the following statuses:

-   `PENDING`
-   `COMPLETED`
-   `CANCELLED`

## Future Enhancements

-   Add customer management.
-   Add product search functionality.
-   Generate bills and invoices.
-   Restore stock when an order is cancelled.
-   Use a database for data storage.
-   Develop a graphical user interface.

## Author

**Dhiya R**\
B.E. Computer Science and Engineering


## Internship

This project was built during the remote [Spring Boot internship](https://www.skill-me-intern.in/internships/java-spring-boot?utm_source=github&utm_medium=readme&utm_campaign=project_readme) at [SkillMe](https://www.skill-me-intern.in/?utm_source=github&utm_medium=readme). Each weekly milestone was reviewed and approved by the SkillMe team.

[![SkillMe Spring Boot internship](https://img.shields.io/static/v1?label=SkillMe&message=Spring%20Boot%20internship&color=4f46e5)](https://www.skill-me-intern.in/portfolio.html?student_id=2068)

Verified Proof of Work: https://www.skill-me-intern.in/portfolio.html?student_id=2068
