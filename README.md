# Java E-Commerce Backend System

## Project Purpose
This project is a backend inventory management system for an e-commerce platform, built to demonstrate core Java database connectivity (JDBC) with a MySQL database. It follows best practices by keeping sensitive credentials separate from the source code.

## Technologies Used
* **Language:** Java
* **Database:** MySQL
* **Connectivity:** JDBC (Java Database Connectivity)

## Features
This application supports full CRUD (Create, Read, Update, Delete) functionality for managing products:
* List all products in the inventory.
* Find a specific product by its ID.
* Add a new product to the inventory.
* Update the price of an existing product.
* Delete a product from the inventory.

***

## Getting Started

### 1. Database Setup
First, ensure you have MySQL Server running. Create a database named `ecommerce_db` and run the provided SQL script to create the necessary tables and sample data.

### 2. Configuration
Before running the application, you need to create a configuration file to store your database credentials.

In the root directory of the project, create a file named `config.properties` and add the following content, replacing `"your_password"` with your actual MySQL root password:

```properties
db.url=jdbc:mysql://localhost:3306/ecommerce_db
db.user=root
db.password=your_password