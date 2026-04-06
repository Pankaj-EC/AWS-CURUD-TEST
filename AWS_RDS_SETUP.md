# AWS RDS Setup Guide for Product CRUD API

## Prerequisites
1. AWS Account with billing enabled
2. AWS CLI installed and configured (optional)
3. Java 21 installed locally
4. Maven 3.8+ installed

---

## Step 1: Create RDS Database Instance

### Via AWS Console

1. **Open RDS Dashboard**
   - Go to AWS Management Console
   - Navigate to RDS > Databases

2. **Create Database**
   - Click "Create database"
   - Choose "Standard create"

3. **Database Engine Selection**
   - Select "MySQL"
   - Version: 8.0.35 (or latest 8.0.x)

4. **Templates**
   - Select "Dev/Test"

5. **DB Instance Identifier**
   - Name: `crud-product-db` (or your preference)

6. **Credentials Settings**
   - Master Username: `admin`
   - Master Password: Generate secure password
   - Confirm Password: Re-enter password
   - Save credentials securely!

7. **Instance Configuration**
   - Instance Class: `db.t3.micro` (free tier eligible)
   - Storage Type: `gp2` (general purpose)
   - Allocated Storage: `20 GB`
   - Storage Autoscaling: Enable (optional)

8. **Connectivity**
   - VPC: Default VPC
   - Subnet: Default public subnet
   - Public Accessibility: Yes (for development only)
   - VPC Security Group: Create new or use default
   - Security Group Name: `crud-api-db-sg`

9. **Database Options**
   - Database Name: `crud_db`
   - Port: `3306`
   - Enable Multi-AZ: No (not needed for dev)

10. **Backup**
    - Backup retention period: `7 days`
    - Enable automated backups: Yes

11. **Monitoring & Logs**
    - Enable CloudWatch Logs: No (optional)
    - Enhanced Monitoring: No

12. **Review and Create**
    - Review all settings
    - Click "Create database"
    - Wait 5-10 minutes for database to be ready

---

## Step 2: Security Group Configuration

### Allow Inbound Traffic

1. **Locate Security Group**
   - Go to EC2 > Security Groups
   - Find `crud-api-db-sg`

2. **Edit Inbound Rules**
   - Click "Edit inbound rules"
   - Click "Add rule"
   - Type: MySQL/Aurora
   - Protocol: TCP
   - Port Range: 3306
   - Source: 
     - For development: `0.0.0.0/0` (anywhere)
     - For production: Specific IP or security group

3. **Save rules**

---

## Step 3: Get Database Endpoint

1. **In RDS Dashboard**
   - Click on your database instance
   - Look for "Endpoint" (e.g., `crud-product-db.c9akciq32.us-east-1.rds.amazonaws.com`)
   - Port: `3306`

2. **Copy Endpoint**
   - You'll need this for application.properties

---

## Step 4: Update Application Configuration

### Edit application.properties

Replace the placeholder values:

```properties
# Old values:
spring.datasource.url=jdbc:mysql://your-rds-endpoint.rds.amazonaws.com:3306/crud_db
spring.datasource.username=admin
spring.datasource.password=your-password

# New values (example):
spring.datasource.url=jdbc:mysql://crud-product-db.c9akciq32.us-east-1.rds.amazonaws.com:3306/crud_db?useSSL=true&serverTimezone=UTC
spring.datasource.username=admin
spring.datasource.password=YourSecurePassword123!
```

---

## Step 5: Build and Test Application

### Build the Application
```bash
cd C:\Users\Home\Desktop\AWS-CRUD
mvn clean install
```

### Run the Application
```bash
mvn spring-boot:run
```

### Test Connection
```bash
# Check health endpoint
curl http://localhost:8080/api/health

# Expected response:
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

---

## Step 6: Verify Database Tables

### Option 1: Using MySQL Workbench
1. Download MySQL Workbench
2. Create new connection:
   - Hostname: Your RDS endpoint
   - Username: admin
   - Password: Your password
   - Port: 3306
3. Test connection and browse tables

### Option 2: Using Command Line
```bash
mysql -h crud-product-db.c9akciq32.us-east-1.rds.amazonaws.com \
       -u admin \
       -p \
       -e "USE crud_db; SHOW TABLES;"
```

### Option 3: Using MySQL CLI in Docker
```bash
docker run -it mysql:8.0 \
  mysql -h crud-product-db.c9akciq32.us-east-1.rds.amazonaws.com \
        -u admin \
        -p crud_db
```

---

## Step 7: Create Sample Data (Optional)

### Via API
```bash
# Create first product
curl -X POST http://localhost:8080/api/products \
  -H "Content-Type: application/json" \
  -d '{
    "productName": "Laptop",
    "description": "High performance laptop",
    "price": 1299.99,
    "quantity": 10,
    "category": "Electronics",
    "isActive": true
  }'

# Create second product
curl -X POST http://localhost:8080/api/products \
  -H "Content-Type: application/json" \
  -d '{
    "productName": "Mouse",
    "description": "Wireless mouse",
    "price": 29.99,
    "quantity": 50,
    "category": "Accessories",
    "isActive": true
  }'

# Get all products
curl http://localhost:8080/api/products
```

---

## Common Issues & Troubleshooting

### Issue 1: "Can't connect to MySQL server"
**Solution:**
- Verify RDS instance is running (Status: "available")
- Check security group allows port 3306
- Verify credentials in application.properties
- Ensure RDS endpoint is correct

### Issue 2: "Public Accessibility: No"
**Solution:**
- Edit RDS instance
- Modify connectivity settings
- Set "Publicly accessible" to "Yes"
- Wait for changes to apply

### Issue 3: "Unknown database 'crud_db'"
**Solution:**
- Database name is case-sensitive
- Verify database name matches in application.properties
- RDS should create the database automatically on first schema creation

### Issue 4: Low Performance
**Troubleshoot:**
- Check RDS CPU/Memory usage
- Upgrade instance class if needed
- Review database logs
- Check network latency

### Issue 5: Connection Timeout
**Solution:**
```properties
# Add connection timeout settings
spring.datasource.hikari.connection-timeout=30000
spring.datasource.hikari.maximum-pool-size=5
spring.datasource.hikari.idle-timeout=600000
spring.datasource.hikari.max-lifetime=1800000
```

---

## Monitoring and Maintenance

### CloudWatch Metrics
1. Go to RDS > Databases > Select instance
2. Monitor tab shows:
   - CPU Utilization
   - Database Connections
   - Free Storage Space
   - Read/Write Latency

### Backup Strategy
1. Automated backups enabled (7 days retention)
2. Create manual snapshots before major changes
3. Test restore procedures regularly

### Database Maintenance
- Monitor slow query logs
- Optimize indexes
- Review connection pool settings
- Archive old data periodically

---

## Production Deployment Checklist

- [ ] RDS instance in private subnet
- [ ] NAT Gateway configured
- [ ] Multi-AZ enabled for high availability
- [ ] Automated backups with 30+ day retention
- [ ] CloudWatch alarms configured
- [ ] VPC security group properly configured
- [ ] Database encryption enabled
- [ ] Read replicas for scaling (if needed)
- [ ] Parameter group custom settings applied
- [ ] Enhanced Monitoring enabled
- [ ] Parameter group set to `mysql8.0` or higher

---

## Cost Optimization

### Free Tier Eligibility (12 months)
- Single-AZ database
- db.t3.micro instance class
- Up to 20 GB storage
- Up to 20 GB data transfer
- Up to 1 million I/O requests

### Reduce Costs
- Use db.t3.micro for development
- Set storage autoscaling limits
- Delete unused snapshots
- Use reserved instances for production
- Monitor data transfer costs

---

## Security Best Practices

### Password Security
✅ Use strong passwords (min 20 characters)
✅ Include uppercase, lowercase, numbers, symbols
✅ Store passwords in AWS Secrets Manager
✅ Rotate passwords regularly

### Network Security
✅ Use VPC and private subnets
✅ Restrict security group rules
✅ Enable database encryption
✅ Use SSL/TLS connections
✅ Enable IAM database authentication

### Backup & Recovery
✅ Enable automated backups
✅ Test restore procedures
✅ Monitor backup status
✅ Set backup retention policy
✅ Copy backups to different region

---

## Useful Commands

### Test Connection
```bash
# Windows/PowerShell
$env:MYSQL_PWD = 'your-password'
mysql -h your-endpoint.rds.amazonaws.com -u admin -e "SELECT 1"

# Linux/Mac
mysql -h your-endpoint.rds.amazonaws.com -u admin -p -e "SELECT 1"
```

### Backup Database
```bash
# Automated backup (via AWS Console)
# Manual backup via CLI:
aws rds create-db-snapshot \
  --db-instance-identifier crud-product-db \
  --db-snapshot-identifier crud-product-db-backup-$(date +%Y%m%d)
```

### Monitor Logs
```bash
# View application logs
tail -f logs/application.log

# Filter for database errors
grep -i "database\|connection\|sql" logs/application.log
```

---

## Support Resources

- AWS RDS Documentation: https://docs.aws.amazon.com/rds/
- MySQL Documentation: https://dev.mysql.com/doc/
- Spring Boot RDS Guide: https://spring.io/guides/gs/accessing-data-mysql/
- Hibernate Documentation: https://hibernate.org/orm/

---

## Next Steps

1. ✅ Create RDS database instance
2. ✅ Configure security groups
3. ✅ Update application.properties
4. ✅ Build and run application
5. ✅ Test API endpoints
6. ✅ Monitor and maintain
7. ✅ Set up CloudWatch alarms
8. ✅ Implement backup strategy

---

**Last Updated:** 2026-04-06
**Version:** 1.0.0
**Author:** Senior Spring Boot Developer
