# Product CRUD API - Spring Boot Application

## Overview
This is a complete **End-to-End CRUD Application** built with Spring Boot that integrates with **Amazon RDS** for database operations. The application provides a fully functional REST API for managing products with comprehensive business logic, exception handling, and proper layered architecture.

## Project Structure

```
src/
├── main/
│   ├── java/crud/spring/
│   │   ├── Application.java                 # Main Spring Boot Application
│   │   ├── controller/
│   │   │   ├── ProductController.java       # REST API Endpoints
│   │   │   └── HealthController.java        # Health & Documentation Endpoints
│   │   ├── service/
│   │   │   ├── ProductService.java          # Service Interface
│   │   │   └── impl/
│   │   │       └── ProductServiceImpl.java   # Service Implementation
│   │   ├── repository/
│   │   │   └── ProductRepository.java       # DAO/Repository Layer
│   │   ├── entity/
│   │   │   └── Product.java                 # JPA Entity
│   │   ├── dto/
│   │   │   ├── ProductRequestDTO.java       # Request DTO
│   │   │   └── ProductResponseDTO.java      # Response DTO
│   │   ├── exception/
│   │   │   ├── ResourceNotFoundException.java
│   │   │   ├── InvalidDataException.java
│   │   │   └── GlobalExceptionHandler.java  # Global Exception Handler
│   │   ├── util/
│   │   │   ├── ProductMapper.java           # Entity-DTO Mapper
│   │   │   └── ApiResponse.java             # API Response Wrapper
│   │   └── config/
│   │       └── DatabaseConfiguration.java   # Database Configuration
│   └── resources/
│       └── application.properties            # Application Configuration
└── test/
    └── java/crud/spring/
        └── ApplicationTests.java
```

## Technology Stack

- **Java**: 21
- **Spring Boot**: 4.0.5
- **Spring Data JPA**: For ORM
- **Hibernate**: JPA implementation
- **MySQL**: Database (Amazon RDS)
- **Lombok**: Reduce boilerplate code
- **Maven**: Build tool

## Prerequisites

1. **Java 21** or higher
2. **Maven** 3.6+
3. **Amazon RDS MySQL Instance** configured
4. **MySQL Client** (optional, for testing)

## Setup Instructions

### 1. Configure Amazon RDS Connection

Edit `src/main/resources/application.properties`:

```properties
# Update these values with your AWS RDS credentials
spring.datasource.url=jdbc:mysql://your-rds-endpoint.rds.amazonaws.com:3306/crud_db?useSSL=false&serverTimezone=UTC
spring.datasource.username=admin
spring.datasource.password=your-password
```

**Example AWS RDS Endpoint:**
```
mydb.c9akciq32.us-east-1.rds.amazonaws.com
```

### 2. Build the Application

```bash
mvn clean package
```

### 3. Run the Application

```bash
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

## API Endpoints

### Base URL
```
http://localhost:8080/api
```

### 1. **Create Product**
```
POST /api/products
Content-Type: application/json

{
  "productName": "Laptop",
  "description": "High-performance laptop",
  "price": 999.99,
  "quantity": 10,
  "category": "Electronics",
  "isActive": true
}
```

**Response (201 Created):**
```json
{
  "status": 201,
  "message": "Product created successfully",
  "data": {
    "productId": 1,
    "productName": "Laptop",
    "description": "High-performance laptop",
    "price": 999.99,
    "quantity": 10,
    "category": "Electronics",
    "isActive": true,
    "createdAt": "2026-04-06 14:30:00",
    "updatedAt": "2026-04-06 14:30:00"
  }
}
```

### 2. **Get All Products**
```
GET /api/products
```

### 3. **Get Product by ID**
```
GET /api/products/{id}

Example: GET /api/products/1
```

### 4. **Update Product**
```
PUT /api/products/{id}
Content-Type: application/json

{
  "productName": "Updated Product",
  "price": 1299.99,
  "quantity": 15
}
```

### 5. **Delete Product**
```
DELETE /api/products/{id}

Example: DELETE /api/products/1
```

### 6. **Get Products by Category**
```
GET /api/products/category/{category}

Example: GET /api/products/category/Electronics
```

### 7. **Get Active Products**
```
GET /api/products/active/all
```

### 8. **Search Products by Name**
```
GET /api/products/search/{name}

Example: GET /api/products/search/Laptop
```

### 9. **Check Product Exists**
```
HEAD /api/products/check/{name}

Example: HEAD /api/products/check/Laptop
```

### 10. **Get Total Product Count**
```
GET /api/products/count/total
```

### 11. **Count Products by Category**
```
GET /api/products/count/category/{category}

Example: GET /api/products/count/category/Electronics
```

### Health & Documentation Endpoints

```
GET /api/              # Welcome message
GET /api/health        # Application health check
GET /api/docs          # API documentation
```

## Error Handling

The application includes comprehensive error handling with proper HTTP status codes:

### Error Response Format
```json
{
  "timestamp": "2026-04-06T14:35:00",
  "status": 404,
  "message": "Product not found with ID: 99",
  "description": "uri=/api/products/99"
}
```

### Common Error Codes
- **400**: Bad Request (Invalid data)
- **404**: Not Found (Resource not found)
- **500**: Internal Server Error

## Exception Handling

The application handles the following exceptions:
- `ResourceNotFoundException`: When product is not found
- `InvalidDataException`: When input validation fails
- Global exception handler for all other exceptions

## Database Schema

The application automatically creates the `products` table with the following structure:

```sql
CREATE TABLE products (
  product_id BIGINT PRIMARY KEY AUTO_INCREMENT,
  product_name VARCHAR(100) NOT NULL,
  description TEXT,
  price DECIMAL(10,2) NOT NULL,
  quantity INT NOT NULL,
  category VARCHAR(50),
  is_active BOOLEAN DEFAULT true,
  created_at DATETIME NOT NULL,
  updated_at DATETIME NOT NULL
);
```

## DTOs Explanation

### ProductRequestDTO
Used for incoming requests (CREATE/UPDATE operations)

```json
{
  "productName": "string",
  "description": "string",
  "price": "number",
  "quantity": "number",
  "category": "string",
  "isActive": "boolean"
}
```

### ProductResponseDTO
Used for outgoing responses with additional fields

```json
{
  "productId": "number",
  "productName": "string",
  "description": "string",
  "price": "number",
  "quantity": "number",
  "category": "string",
  "isActive": "boolean",
  "createdAt": "datetime",
  "updatedAt": "datetime"
}
```

## Service Layer

The `ProductService` interface provides:
- CRUD operations
- Business logic validation
- Custom query methods
- Transaction management

## Utility Classes

- **ProductMapper**: Convert between Entity and DTOs
- **ApiResponse**: Standardized API response wrapper
- **GlobalExceptionHandler**: Centralized exception handling

## Configuration Details

### application.properties
- Server Port: 8080
- Context Path: /api
- Database: MySQL with Hibernate ORM
- Transaction Management: Spring @Transactional
- Logging: Debug level for Spring Web and Hibernate

## Best Practices Implemented

1. **Layered Architecture**: Controller → Service → Repository
2. **DTO Pattern**: Separation of entity and DTOs
3. **Exception Handling**: Global exception handler with custom exceptions
4. **Transaction Management**: @Transactional annotations
5. **Validation**: Input validation in service layer
6. **Mapping**: Centralized mapper utility
7. **CORS Support**: Cross-origin requests enabled
8. **RESTful Design**: Proper HTTP methods and status codes
9. **JavaDoc**: Comprehensive documentation
10. **Lombok**: Reduces boilerplate code

## Testing the API

### Using cURL

```bash
# Create Product
curl -X POST http://localhost:8080/api/products \
  -H "Content-Type: application/json" \
  -d '{"productName":"Test","price":99.99,"quantity":5,"category":"Test"}'

# Get All Products
curl http://localhost:8080/api/products

# Get Product by ID
curl http://localhost:8080/api/products/1

# Update Product
curl -X PUT http://localhost:8080/api/products/1 \
  -H "Content-Type: application/json" \
  -d '{"productName":"Updated"}'

# Delete Product
curl -X DELETE http://localhost:8080/api/products/1
```

### Using Postman

1. Import the API endpoints in Postman
2. Use the provided request examples above
3. Test each endpoint with different data

## Troubleshooting

### Database Connection Error
- Verify RDS endpoint URL
- Check database credentials
- Ensure security group allows MySQL port (3306)
- Verify database name exists: `crud_db`

### Table Not Created
- Check JPA DDL settings: `spring.jpa.hibernate.ddl-auto=update`
- Ensure database user has CREATE permission

### Port Already in Use
- Change server port in `application.properties`
- Or kill process using port 8080

## Future Enhancements

1. Spring Security & JWT Authentication
2. Pagination and Sorting
3. Advanced Search & Filtering
4. Caching (Redis)
5. API Rate Limiting
6. Swagger/OpenAPI Documentation
7. Unit and Integration Tests
8. Actuator Endpoints
9. Event Publishing
10. Audit Logging

## Author

Senior Spring Boot Developer

## Version

1.0.0

## License

This project is open source and available under the MIT License.

---

**Happy Coding! 🚀**
