# Quick Start Guide

## Setup in 5 Minutes

### 1. Update Database Configuration
Edit `src/main/resources/application.properties`:
```properties
spring.datasource.url=jdbc:mysql://YOUR_AWS_RDS_ENDPOINT:3306/crud_db?useSSL=false&serverTimezone=UTC
spring.datasource.username=admin
spring.datasource.password=YOUR_PASSWORD
```

### 2. Build Project
```bash
mvn clean package
```

### 3. Run Application
```bash
mvn spring-boot:run
```

### 4. Test API
```bash
# Welcome
curl http://localhost:8080/api/

# Health Check
curl http://localhost:8080/api/health

# Create Product
curl -X POST http://localhost:8080/api/products \
  -H "Content-Type: application/json" \
  -d '{
    "productName":"Laptop",
    "description":"Gaming Laptop",
    "price":1299.99,
    "quantity":5,
    "category":"Electronics"
  }'

# Get All Products
curl http://localhost:8080/api/products

# Get Product by ID
curl http://localhost:8080/api/products/1
```

## Project Structure Overview

| Layer | Location | Purpose |
|-------|----------|---------|
| **Controller** | `controller/` | REST API endpoints |
| **Service** | `service/impl/` | Business logic |
| **Repository** | `repository/` | Data access (DAO) |
| **Entity** | `entity/` | Database models |
| **DTO** | `dto/` | Data transfer objects |
| **Mapper** | `util/` | Entity-DTO conversion |
| **Exception** | `exception/` | Error handling |
| **Config** | `config/` | Application configuration |

## Key Features Implemented

✅ Complete CRUD Operations
✅ Amazon RDS Integration
✅ Global Exception Handling
✅ DTO Pattern
✅ Service Layer
✅ Repository Pattern
✅ Request Validation
✅ API Response Wrapper
✅ CORS Support
✅ Health Check Endpoints
✅ Comprehensive Documentation
✅ Unit Tests

## API Response Format

All responses follow this format:

```json
{
  "status": 200,
  "message": "Success message",
  "data": { ... },
  "timestamp": "2026-04-06T14:30:00"
}
```

## Common Operations

### Create Product
```bash
POST /api/products
{
  "productName": "Product Name",
  "description": "Description",
  "price": 99.99,
  "quantity": 10,
  "category": "Category",
  "isActive": true
}
```

### Update Product
```bash
PUT /api/products/{id}
{
  "productName": "Updated Name",
  "price": 199.99,
  "quantity": 20
}
```

### Delete Product
```bash
DELETE /api/products/{id}
```

### Search/Filter
```bash
GET /api/products              # All products
GET /api/products/{id}         # By ID
GET /api/products/category/{name}    # By category
GET /api/products/search/{name}      # By name
GET /api/products/active/all   # Active only
GET /api/products/count/total  # Total count
```

## Database Schema

```
products table:
- product_id (PRIMARY KEY, AUTO_INCREMENT)
- product_name (VARCHAR 100, NOT NULL)
- description (TEXT)
- price (DECIMAL 10,2, NOT NULL)
- quantity (INT, NOT NULL)
- category (VARCHAR 50)
- is_active (BOOLEAN, DEFAULT true)
- created_at (DATETIME, AUTO-POPULATED)
- updated_at (DATETIME, AUTO-UPDATED)
```

## Troubleshooting

| Issue | Solution |
|-------|----------|
| Cannot connect to RDS | Check endpoint, port 3306, security groups |
| Port 8080 in use | Change in `application.properties` or kill process |
| Table not created | Ensure `spring.jpa.hibernate.ddl-auto=update` |
| 404 errors | Check endpoint paths start with `/api/` |
| 400 validation error | Check required fields and data types |

## Dependencies Added

```xml
- spring-boot-starter-web
- spring-boot-starter-data-jpa
- mysql-connector-java
- lombok
```

## Development Tips

1. **Validation**: All inputs are validated in the service layer
2. **Transactions**: Use `@Transactional` for data consistency
3. **Logging**: Check application logs at DEBUG level
4. **Testing**: Run with `mvn test`
5. **Performance**: Enable query logging in properties

## Next Steps

1. ✅ Configure AWS RDS credentials
2. ✅ Build and run the application
3. ✅ Test API endpoints
4. ✅ Monitor logs for any errors
5. ✅ Deploy to AWS (EC2, Elastic Beanstalk, etc.)

---

For detailed documentation, see `CRUD_API_DOCUMENTATION.md`
