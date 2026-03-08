# Mini-Marketplace-API

Minimal backend marketplace API built with Spring Boot.

This project demonstrates practical backend ownership: user onboarding, simple authentication, product management, and order placement in a clean service/repository architecture.


## Tech Stack

- Java 25
- Spring Boot 4 (Web MVC, Validation, Spring Data JPA)
- MySQL
- Lombok
- ModelMapper
- Maven

## Run Locally

1. Create MySQL database:

```sql
CREATE DATABASE usersdb;
```

2. Configure environment in `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/usersdb
spring.datasource.username=<your-username>
spring.datasource.password=<your-password>
server.servlet.context-path=/api
```

3. Start the app:

```bash
./mvnw spring-boot:run
```

Windows:

```bash
mvnw.cmd spring-boot:run
```

Base URL:

```text
http://localhost:8080/api
```

## Core API Endpoints

### Auth

- `POST /auth/register` - Register user
- `POST /auth/login` - Login and receive token

### Products

- `GET /products/all/{email}` - List all products (requires `Authorization` header)
- `GET /products/{id}` - Get product by ID
- `POST /products/addproducts` - Create product
- `PUT /products/{id}` - Full update
- `PATCH /products/{id}` - Partial update

### Orders

- `POST /orders/place` - Place order (requires `Authorization` header)
- `GET /orders/all` - Get all orders for authenticated user

## Example Request Bodies

`POST /auth/register`

```json
{
	"name": "Satoshi",
	"email": "satoshi@example.com",
	"password": "password123"
}
```

`POST /auth/login`

```json
{
	"email": "satoshi@example.com",
	"password": "password123"
}
```

`POST /products/addproducts`

```json
{
	"name": "Laptop",
	"price": 1200,
	"stock": 5
}
```

`POST /orders/place`

```json
{
	"pid": 1
}
```

## Next Improvements

- Replace plain-text password handling with hashing (e.g., BCrypt)
- Add role-based authorization for product management endpoints
- Add integration tests for auth and order flows
