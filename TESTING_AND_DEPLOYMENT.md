# Product CRUD API - Testing & Deployment Guide

## 1. Local Development Setup

### Prerequisites Installation
```bash
# Install Java 21
# Download from: https://www.oracle.com/java/technologies/javase/jdk21-archive-downloads.html

# Install Maven
# Download from: https://maven.apache.org/download.cgi

# Verify installations
java -version
mvn -version

# Install MySQL (optional, if using local database)
# Windows: Download from https://dev.mysql.com/downloads/mysql/
# or use Docker:
docker run -d -p 3306:3306 -e MYSQL_ROOT_PASSWORD=root -e MYSQL_DATABASE=crud_db mysql:8.0
```

---

## 2. Build the Application

### Clean and Build
```bash
cd C:\Users\Home\Desktop\AWS-CRUD

# Clean previous builds
mvn clean

# Install dependencies and build
mvn install

# Or use package to skip tests temporarily
mvn package -DskipTests=true
```

### Build Output
```
BUILD SUCCESS
Total time: XX.XXXs
Finished at: YYYY-MM-DDTHH:MM:SS.SSSZ
```

---

## 3. Running the Application

### Option 1: Using Maven
```bash
mvn spring-boot:run
```

### Option 2: Using Java
```bash
java -jar target/spring-0.0.1-SNAPSHOT.jar
```

### Option 3: Using Docker (if available)
```bash
docker run -d \
  -e "SPRING_DATASOURCE_URL=jdbc:mysql://host.docker.internal:3306/crud_db" \
  -e "SPRING_DATASOURCE_USERNAME=admin" \
  -e "SPRING_DATASOURCE_PASSWORD=password" \
  -p 8080:8080 \
  spring-crud-api:latest
```

### Successful Startup Logs
```
2026-04-06 12:00:00.000  INFO 12345 --- [main] crud.spring.Application: Started Application in 5.123 seconds (JVM running for 6.789)
2026-04-06 12:00:01.000  INFO 12345 --- [main] o.s.b.w.embedded.tomcat.TomcatWebServer: Tomcat started on port(s): 8080 (http)
```

---

## 4. API Testing

### 4.1 Using cURL (Command Line)

#### Test 1: Check Application Health
```bash
curl -X GET http://localhost:8080/api/health -w "\n"
```

#### Test 2: Create a Product
```bash
curl -X POST http://localhost:8080/api/products \
  -H "Content-Type: application/json" \
  -d '{
    "productName": "Gaming Laptop",
    "description": "High-end gaming laptop",
    "price": 2499.99,
    "quantity": 15,
    "category": "Electronics",
    "isActive": true
  }' \
  -w "\n"
```

#### Test 3: Get All Products
```bash
curl -X GET http://localhost:8080/api/products \
  -H "Content-Type: application/json" \
  -w "\n"
```

#### Test 4: Get Product by ID
```bash
curl -X GET http://localhost:8080/api/products/1 \
  -w "\n"
```

#### Test 5: Update Product
```bash
curl -X PUT http://localhost:8080/api/products/1 \
  -H "Content-Type: application/json" \
  -d '{
    "productName": "Gaming Laptop Pro",
    "price": 2799.99,
    "quantity": 10
  }' \
  -w "\n"
```

#### Test 6: Delete Product
```bash
curl -X DELETE http://localhost:8080/api/products/1 \
  -w "\n"
```

#### Test 7: Search by Category
```bash
curl -X GET http://localhost:8080/api/products/category/Electronics \
  -w "\n"
```

#### Test 8: Get Active Products
```bash
curl -X GET http://localhost:8080/api/products/active/all \
  -w "\n"
```

#### Test 9: Search by Name
```bash
curl -X GET "http://localhost:8080/api/products/search/Laptop" \
  -w "\n"
```

#### Test 10: Get Total Count
```bash
curl -X GET http://localhost:8080/api/products/count/total \
  -w "\n"
```

---

### 4.2 Using Postman

#### Setup
1. Download Postman: https://www.postman.com/downloads/
2. Create new Collection: "Product CRUD API"
3. Set Base URL: `http://localhost:8080/api`

#### Test Requests

**1. Create Product**
- Method: POST
- URL: `{{base_url}}/products`
- Body (JSON):
```json
{
  "productName": "Monitor",
  "description": "4K Monitor",
  "price": 599.99,
  "quantity": 20,
  "category": "Electronics",
  "isActive": true
}
```

**2. Get All Products**
- Method: GET
- URL: `{{base_url}}/products`

**3. Get by ID**
- Method: GET
- URL: `{{base_url}}/products/1`

**4. Update Product**
- Method: PUT
- URL: `{{base_url}}/products/1`
- Body (JSON):
```json
{
  "productName": "4K Monitor UltraWide",
  "price": 699.99,
  "quantity": 18
}
```

**5. Delete Product**
- Method: DELETE
- URL: `{{base_url}}/products/1`

---

### 4.3 Validation Testing

#### Test Invalid Price (negative)
```bash
curl -X POST http://localhost:8080/api/products \
  -H "Content-Type: application/json" \
  -d '{
    "productName": "Test Product",
    "price": -100,
    "quantity": 10
  }'
```

Expected: 400 Bad Request with validation error

#### Test Missing Required Field
```bash
curl -X POST http://localhost:8080/api/products \
  -H "Content-Type: application/json" \
  -d '{
    "description": "Missing product name",
    "quantity": 10
  }'
```

Expected: 400 Bad Request

#### Test Duplicate Product
```bash
# First request - succeeds
curl -X POST http://localhost:8080/api/products \
  -H "Content-Type: application/json" \
  -d '{"productName": "Unique Product", "price": 100, "quantity": 5}'

# Second request - should fail
curl -X POST http://localhost:8080/api/products \
  -H "Content-Type: application/json" \
  -d '{"productName": "Unique Product", "price": 150, "quantity": 8}'
```

Expected: 400 Bad Request with "already exists" message

---

## 5. Load Testing

### Using Apache JMeter

1. **Download JMeter:** https://jmeter.apache.org/download_jmeter.html

2. **Create Test Plan**
   - Add Thread Group: 10 threads, 5 iterations
   - Add HTTP Request: GET /api/products
   - Add Results Listener

3. **Run Test**
   - Monitor response times
   - Check error rate
   - Analyze throughput

### Using Apache Bench
```bash
# Simple load test: 1000 requests with 10 concurrent
ab -n 1000 -c 10 http://localhost:8080/api/products

# Results show:
# Requests per second
# Average response time
# Failed requests
```

---

## 6. Database Verification

### Check Tables
```bash
# Connect to database
mysql -h localhost -u admin -p -e "USE crud_db; SHOW TABLES;"

# Show table structure
mysql -h localhost -u admin -p -e "USE crud_db; DESC products;"

# Query products
mysql -h localhost -u admin -p -e "USE crud_db; SELECT * FROM products;"
```

### Monitor Queries
```bash
# Check slow queries
mysql -h localhost -u admin -p -e "USE crud_db; SHOW PROCESSLIST;"
```

---

## 7. Logging & Monitoring

### View Application Logs
```bash
# Real-time logs
tail -f logs/application.log

# Search for errors
grep ERROR logs/application.log

# Search for specific endpoint
grep "GET /api/products" logs/application.log

# Count requests by type
grep "POST /api/products" logs/application.log | wc -l
```

### Log Levels
- **DEBUG**: Detailed information for diagnostics
- **INFO**: General informational messages
- **WARN**: Potentially harmful situations
- **ERROR**: Error events with possible system failure
- **TRACE**: Very detailed diagnostic information

---

## 8. Performance Testing Results

### Expected Performance Metrics
- **Response Time (p50):** < 50ms
- **Response Time (p99):** < 200ms
- **Throughput:** 500+ requests/second
- **Error Rate:** < 0.1%

### Optimization Tips
1. Increase connection pool size (if bottleneck)
2. Add database indexes for frequently queried fields
3. Enable query result caching
4. Use pagination for large result sets
5. Monitor and optimize slow queries

---

## 9. Deployment Checklist

### Pre-Deployment
- [ ] All tests passing
- [ ] Code review completed
- [ ] Security vulnerabilities checked
- [ ] Environment configuration verified
- [ ] Database backups created
- [ ] Documentation updated

### Deployment Steps
```bash
# 1. Stop existing application (if running)
# 2. Backup database
aws rds create-db-snapshot --db-instance-identifier crud-product-db

# 3. Deploy new version
java -jar target/spring-0.0.1-SNAPSHOT.jar

# 4. Verify application started
curl http://localhost:8080/api/health

# 5. Run smoke tests
./test-smoke.sh

# 6. Monitor logs
tail -f logs/application.log
```

### Post-Deployment
- [ ] Monitor application for errors
- [ ] Check database connectivity
- [ ] Verify all endpoints working
- [ ] Test with sample requests
- [ ] Check performance metrics
- [ ] Document deployment notes

---

## 10. Troubleshooting

### Application Won't Start
```
Error: Could not connect to database
Solution:
1. Check RDS instance is running
2. Verify credentials in application.properties
3. Check security group allows port 3306
4. Verify endpoint is correct
```

### Slow Queries
```bash
# Enable query logging
SET GLOBAL slow_query_log = 'ON';
SET GLOBAL long_query_time = 2;

# Check slow query log
tail -f /var/log/mysql/slow.log
```

### High Memory Usage
```bash
# Increase JVM heap
java -Xmx1024m -Xms512m -jar target/spring-0.0.1-SNAPSHOT.jar

# Monitor memory
jps
jstat -gc <process_id>
```

### Database Connection Issues
```bash
# Check active connections
mysql -h localhost -u admin -p -e "SHOW PROCESSLIST;"

# Check connection pool status in logs
grep "HikariPool\|connection" logs/application.log
```

---

## 11. CI/CD Integration

### GitHub Actions Example
```yaml
name: Build and Deploy

on: [push, pull_request]

jobs:
  build:
    runs-on: ubuntu-latest
    steps:
      - uses: actions/checkout@v2
      - name: Set up Java
        uses: actions/setup-java@v2
        with:
          java-version: '21'
      - name: Build with Maven
        run: mvn clean install
      - name: Run tests
        run: mvn test
      - name: Build Docker image
        run: docker build -t spring-crud-api .
```

---

## 12. Useful Scripts

### test-endpoints.sh
```bash
#!/bin/bash

BASE_URL="http://localhost:8080/api"

echo "Testing application health..."
curl -s $BASE_URL/health | jq .

echo "Testing create product..."
curl -s -X POST $BASE_URL/products \
  -H "Content-Type: application/json" \
  -d '{"productName": "Test", "price": 100, "quantity": 10}' | jq .

echo "Testing get all products..."
curl -s $BASE_URL/products | jq '.data | length'

echo "All tests completed!"
```

### run-load-test.sh
```bash
#!/bin/bash

echo "Running load test..."
ab -n 1000 -c 10 -p test-payload.json \
   -T application/json \
   http://localhost:8080/api/products

echo "Load test completed!"
```

---

## Summary

This guide covers:
✅ Local development setup
✅ Building and running the application
✅ API testing with cURL and Postman
✅ Validation and error testing
✅ Load testing methodologies
✅ Logging and monitoring
✅ Performance benchmarks
✅ Deployment procedures
✅ Troubleshooting common issues
✅ CI/CD integration
✅ Useful automation scripts

---

**Last Updated:** 2026-04-06
**Version:** 1.0.0
