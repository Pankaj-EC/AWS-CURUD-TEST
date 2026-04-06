# Product CRUD API - Complete Endpoint Documentation

## Overview
This is a complete Spring Boot CRUD application with Amazon RDS integration for product management. The API provides comprehensive endpoints for creating, reading, updating, and deleting products.

---

## Base URL
```
http://localhost:8080/api
```

---

## 1. Health & Information Endpoints

### 1.1 Welcome Endpoint
- **Endpoint:** `GET /`
- **Description:** Welcome message and API information
- **Response:** 200 OK
```json
{
  "status": 200,
  "message": "Welcome to Product CRUD API",
  "data": {
    "message": "Welcome to Product CRUD API",
    "version": "1.0.0",
    "description": "Simple CRUD API for managing products on AWS RDS",
    "author": "Senior Spring Boot Developer"
  },
  "timestamp": "2026-04-06T12:00:00"
}
```

### 1.2 Health Check Endpoint
- **Endpoint:** `GET /health`
- **Description:** Check application and database health status
- **Response:** 200 OK
```json
{
  "status": 200,
  "message": "Application is healthy",
  "data": {
    "status": "UP",
    "database": "CONNECTED",
    "timestamp": "1712425200000",
    "application": "Product CRUD API"
  }
}
```

### 1.3 API Documentation Endpoint
- **Endpoint:** `GET /docs`
- **Description:** Get all available API endpoints
- **Response:** 200 OK

---

## 2. Product Management Endpoints

### 2.1 Create Product
- **Endpoint:** `POST /products`
- **Method:** POST
- **Description:** Create a new product
- **Authentication:** None
- **Request Body:**
```json
{
  "productName": "Laptop",
  "description": "High-performance laptop",
  "price": 1299.99,
  "quantity": 50,
  "category": "Electronics",
  "isActive": true
}
```
- **Response:** 201 Created
```json
{
  "status": 201,
  "message": "Product created successfully",
  "data": {
    "productId": 1,
    "productName": "Laptop",
    "description": "High-performance laptop",
    "price": 1299.99,
    "quantity": 50,
    "category": "Electronics",
    "isActive": true,
    "createdAt": "2026-04-06 12:00:00",
    "updatedAt": "2026-04-06 12:00:00"
  }
}
```

**Validation Rules:**
- `productName`: Required, min 2 chars, max 100 chars
- `price`: Required, must be > 0, max 999999.99
- `quantity`: Required, min 0, max 999999
- `description`: Optional, max 500 chars
- `category`: Optional, max 50 chars

### 2.2 Get All Products
- **Endpoint:** `GET /products`
- **Method:** GET
- **Description:** Retrieve all products
- **Response:** 200 OK
```json
{
  "status": 200,
  "message": "Products retrieved successfully",
  "data": [
    {
      "productId": 1,
      "productName": "Laptop",
      "description": "High-performance laptop",
      "price": 1299.99,
      "quantity": 50,
      "category": "Electronics",
      "isActive": true,
      "createdAt": "2026-04-06 12:00:00",
      "updatedAt": "2026-04-06 12:00:00"
    }
  ]
}
```

### 2.3 Get Product by ID
- **Endpoint:** `GET /products/{id}`
- **Method:** GET
- **Description:** Retrieve a specific product by ID
- **Path Parameters:**
  - `id` (Long, required): Product ID
- **Response:** 200 OK
- **Error Responses:**
  - 404 Not Found: If product doesn't exist
  - 400 Bad Request: If ID is invalid

### 2.4 Update Product
- **Endpoint:** `PUT /products/{id}`
- **Method:** PUT
- **Description:** Update an existing product
- **Path Parameters:**
  - `id` (Long, required): Product ID
- **Request Body:**
```json
{
  "productName": "Updated Laptop",
  "description": "Updated description",
  "price": 1399.99,
  "quantity": 45,
  "category": "Electronics",
  "isActive": true
}
```
- **Response:** 200 OK
- **Error Responses:**
  - 404 Not Found: If product doesn't exist
  - 400 Bad Request: If validation fails

### 2.5 Delete Product
- **Endpoint:** `DELETE /products/{id}`
- **Method:** DELETE
- **Description:** Delete a product
- **Path Parameters:**
  - `id` (Long, required): Product ID
- **Response:** 200 OK
```json
{
  "status": 200,
  "message": "Product deleted successfully",
  "data": "Product ID: 1"
}
```
- **Error Responses:**
  - 404 Not Found: If product doesn't exist
  - 400 Bad Request: If ID is invalid

---

## 3. Product Query Endpoints

### 3.1 Get Products by Category
- **Endpoint:** `GET /products/category/{category}`
- **Method:** GET
- **Description:** Get all products in a specific category
- **Path Parameters:**
  - `category` (String, required): Category name
- **Response:** 200 OK
- **Error Responses:**
  - 400 Bad Request: If category is empty

### 3.2 Get Active Products
- **Endpoint:** `GET /products/active/all`
- **Method:** GET
- **Description:** Get all active products
- **Response:** 200 OK

### 3.3 Search Products by Name
- **Endpoint:** `GET /products/search/{name}`
- **Method:** GET
- **Description:** Search products by name (case-insensitive)
- **Path Parameters:**
  - `name` (String, required): Product name to search
- **Response:** 200 OK
- **Error Responses:**
  - 400 Bad Request: If name is empty

### 3.4 Check if Product Exists
- **Endpoint:** `HEAD /products/check/{name}`
- **Method:** HEAD
- **Description:** Check if a product exists by name
- **Path Parameters:**
  - `name` (String, required): Product name
- **Response:** 
  - 200 OK: If product exists
  - 404 Not Found: If product doesn't exist

### 3.5 Get Total Product Count
- **Endpoint:** `GET /products/count/total`
- **Method:** GET
- **Description:** Get total count of all products
- **Response:** 200 OK
```json
{
  "status": 200,
  "message": "Total product count retrieved successfully",
  "data": 10
}
```

### 3.6 Get Product Count by Category
- **Endpoint:** `GET /products/count/category/{category}`
- **Method:** GET
- **Description:** Get count of products in a specific category
- **Path Parameters:**
  - `category` (String, required): Category name
- **Response:** 200 OK
- **Error Responses:**
  - 400 Bad Request: If category is empty

---

## Error Handling

### Error Response Format
```json
{
  "timestamp": "2026-04-06T12:00:00",
  "status": 400,
  "message": "Error message",
  "description": "Error description"
}
```

### HTTP Status Codes
- **200 OK**: Successful GET/PUT request
- **201 Created**: Successful POST request
- **400 Bad Request**: Invalid input data
- **404 Not Found**: Resource not found
- **500 Internal Server Error**: Server error

### Validation Error Response
```json
{
  "timestamp": "2026-04-06T12:00:00",
  "status": 400,
  "message": "Validation failed",
  "errors": {
    "productName": "Product name is required",
    "price": "Price must be greater than zero"
  },
  "description": "URI=/api/products"
}
```

---

## Database Setup for Amazon RDS

### Prerequisites
1. AWS Account
2. Create MySQL database instance on RDS

### Configuration Steps

1. **Create RDS Database**
   - Engine: MySQL 8.0
   - DB Instance Identifier: `crud-product-db`
   - Master Username: `admin`
   - Master Password: Create secure password
   - Database Name: `crud_db`
   - Storage: 20 GB
   - Instance Class: db.t3.micro (for development)

2. **Update application.properties**
   ```properties
   spring.datasource.url=jdbc:mysql://your-rds-endpoint.c9akciq32.us-east-1.rds.amazonaws.com:3306/crud_db
   spring.datasource.username=admin
   spring.datasource.password=your-secure-password
   ```

3. **Security Group Configuration**
   - Allow inbound traffic on port 3306
   - From: Your application security group

---

## Running the Application

### Prerequisites
- Java 21
- Maven 3.8+
- MySQL database (or AWS RDS)

### Build and Run
```bash
# Build the project
mvn clean install

# Run the application
mvn spring-boot:run

# Or using Java directly
java -jar target/spring-0.0.1-SNAPSHOT.jar
```

### Access the Application
- Welcome: http://localhost:8080/api/
- Health: http://localhost:8080/api/health
- API Docs: http://localhost:8080/api/docs

---

## cURL Examples

### Create Product
```bash
curl -X POST http://localhost:8080/api/products \
  -H "Content-Type: application/json" \
  -d '{
    "productName": "Mouse",
    "description": "Wireless mouse",
    "price": 29.99,
    "quantity": 100,
    "category": "Electronics",
    "isActive": true
  }'
```

### Get All Products
```bash
curl -X GET http://localhost:8080/api/products
```

### Get Product by ID
```bash
curl -X GET http://localhost:8080/api/products/1
```

### Update Product
```bash
curl -X PUT http://localhost:8080/api/products/1 \
  -H "Content-Type: application/json" \
  -d '{
    "productName": "Wireless Mouse",
    "price": 34.99,
    "quantity": 95
  }'
```

### Delete Product
```bash
curl -X DELETE http://localhost:8080/api/products/1
```

### Get Products by Category
```bash
curl -X GET http://localhost:8080/api/products/category/Electronics
```

### Search Products
```bash
curl -X GET http://localhost:8080/api/products/search/Mouse
```

### Get Health Status
```bash
curl -X GET http://localhost:8080/api/health
```

---

## Technology Stack

- **Framework:** Spring Boot 4.0.5
- **Language:** Java 21
- **Database:** MySQL 8.0 (AWS RDS)
- **ORM:** Hibernate/JPA
- **Build Tool:** Maven
- **Libraries:** Lombok, Jakarta Validation
- **Connection Pool:** HikariCP
- **Logging:** SLF4J with Logback

---

## Project Structure
```
src/main/java/crud/spring/
├── Application.java                 # Main application class
├── config/
│   └── DatabaseConfiguration.java   # Database configuration
├── controller/
│   ├── ProductController.java       # Product REST endpoints
│   └── HealthController.java        # Health check endpoints
├── dto/
│   ├── ProductRequestDTO.java       # Request DTO
│   └── ProductResponseDTO.java      # Response DTO
├── entity/
│   └── Product.java                 # JPA entity
├── exception/
│   ├── GlobalExceptionHandler.java  # Exception handling
│   ├── InvalidDataException.java    # Custom exception
│   └── ResourceNotFoundException.java # Custom exception
├── repository/
│   └── ProductRepository.java       # Data access layer
├── service/
│   ├── ProductService.java          # Service interface
│   └── impl/
│       └── ProductServiceImpl.java   # Service implementation
└── util/
    ├── ApiResponse.java             # API response wrapper
    ├── AppConstants.java            # Application constants
    └── ProductMapper.java           # DTO entity mapper
```

---

## Author Notes
This is a production-ready Spring Boot CRUD application with:
- ✅ Complete CRUD operations
- ✅ AWS RDS integration
- ✅ Input validation
- ✅ Error handling
- ✅ Database connection pooling
- ✅ JPA/Hibernate ORM
- ✅ RESTful API design
- ✅ Logging configuration
- ✅ Transaction management
- ✅ Health checks

---

## Support & Contact
For issues or questions, refer to the application logs at `logs/application.log`

Last Updated: 2026-04-06
Version: 1.0.0
