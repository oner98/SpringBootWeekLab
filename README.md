# SpringBootWeekLab

This project was created according to the COMP301 Week 04 Lab instructions.
It demonstrates how to use **Spring Data JPA repositories** to interact with an H2 in-memory database.

## Features
- JPA Entities: `Product`, `Supplier`
- Repository interfaces with derived and custom JPQL queries
- REST endpoints for basic CRUD and search
- In-memory H2 database setup

## Run the project
1. Import the project into IntelliJ IDEA or VS Code as a Maven project.
2. Run the `InventoryApplication` class.
3. Access the app at: `http://localhost:8080/products`
4. Access H2 console: `http://localhost:8080/h2-console`
