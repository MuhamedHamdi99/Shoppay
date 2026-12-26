# Shoppay

An e-commerce web application built with Spring Boot, Spring Security, and Thymeleaf. Customers browse products by category and fill a cart, while admins manage the catalog.

## Features

**Customers**
- Register and log in, with passwords hashed using BCrypt
- Browse products and filter them by category
- View product details
- Add and remove cart items, with a running total
- Review the total on a checkout page

**Admins**
- Add, update, and delete categories
- Add, update, and delete products, including image upload
- Land on a separate dashboard after login, based on role

> The checkout page is a demo. Payment and order processing are not implemented.

## Tech stack

- Java 17, Spring Boot 3.2
- Spring MVC, Spring Data JPA, Spring Security
- Thymeleaf
- MySQL
- Maven

## Project structure

```
src/main/java/com/global
├── Configration   # Security configuration
├── Controller     # Admin, customer, cart, and login controllers
├── DTO            # Product and user form objects
├── Entity         # Category, Products, User
├── Global         # Session-scoped shopping cart
├── Repositopy     # Spring Data repositories
└── Service        # Business logic and user details service
```

## Run it locally

1. Create the database:
   ```sql
   CREATE DATABASE ShoppayDB;
   ```
2. Set your MySQL credentials as environment variables:
   ```bash
   export DB_USERNAME=root
   export DB_PASSWORD=your_password
   ```
   On Windows PowerShell, use `$env:DB_PASSWORD="your_password"`.
3. Start the application:
   ```bash
   mvn spring-boot:run
   ```
4. Open http://localhost:8085/register and create an account.

### Create an admin

New accounts get the `USER` role. To make one an admin, update it in the database and log in again:

```sql
UPDATE user SET role = 'ADMIN' WHERE email = 'you@example.com';
```
