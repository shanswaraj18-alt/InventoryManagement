Inventory Management System

A Java-based inventory management application to manage products, stock, and customer orders with file-based data storage.

Features

- Add, view, and manage products.
- Place customer orders with automatic stock reduction.
- Validate stock availability before placing orders.
- Maintain order history and order status.
- Save and load products and orders using text files.
- Handle missing files and exceptions safely.
- Cancel pending orders and automatically restore product stock.

Technical Concepts

- Java OOP and Composition
- Enums for order status
- ArrayList and Collections
- File Handling ("BufferedReader", "BufferedWriter")
- Exception Handling ("try-catch")

Project Structure

- "Main.java" – Application entry point and menu.
- "Product.java" – Product information.
- "Inventory.java" – Inventory operations.
- "OrderItem.java" – Individual order items.
- "Order.java" – Order management.
- "OrderStatus.java" – Order status definitions.
- "OrderService.java" – Order processing and stock validation.
- "FileStorage.java" – Data persistence.
- "products.txt" and "orders.txt" – Stored application data.

Developed as part of the SkillMe Java Internship – Week 2.
