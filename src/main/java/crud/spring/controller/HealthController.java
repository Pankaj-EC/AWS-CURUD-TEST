package crud.spring.controller;

import crud.spring.repository.ProductRepository;
import crud.spring.util.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.LinkedHashMap;
import java.util.Map;

@RestController
@RequestMapping("/")
@RequiredArgsConstructor
public class HealthController {

    private final ProductRepository productRepository;

    /**
     * Welcome endpoint
     * GET /api/
     */
    @GetMapping
    public ResponseEntity<ApiResponse<Map<String, String>>> welcome() {
        Map<String, String> data = new LinkedHashMap<>();
        data.put("message", "Welcome to Product CRUD API");
        data.put("version", "1.0.0");
        data.put("description", "Simple CRUD API for managing products on AWS RDS");
        data.put("author", "Senior Spring Boot Developer");
        
        ApiResponse<Map<String, String>> response = new ApiResponse<>(
                HttpStatus.OK.value(),
                "Welcome to Product CRUD API",
                data
        );
        return ResponseEntity.ok(response);
    }

    /**
     * Health check endpoint
     * GET /api/health
     */
    @GetMapping("/health")
    public ResponseEntity<ApiResponse<Map<String, Object>>> health() {
        Map<String, Object> data = new LinkedHashMap<>();
        String databaseStatus = "CONNECTED";
        
        try {
            // Test database connection
            productRepository.count();
        } catch (Exception e) {
            databaseStatus = "DISCONNECTED";
            data.put("error", e.getMessage());
        }
        
        data.put("status", "UP");
        data.put("database", databaseStatus);
        data.put("timestamp", String.valueOf(System.currentTimeMillis()));
        data.put("application", "Product CRUD API");
        
        ApiResponse<Map<String, Object>> response = new ApiResponse<>(
                HttpStatus.OK.value(),
                "Application is healthy",
                data
        );
        return ResponseEntity.ok(response);
    }

    /**
     * API Documentation endpoint
     * GET /api/docs
     */
    @GetMapping("/docs")
    public ResponseEntity<ApiResponse<Map<String, Object>>> apiDocumentation() {
        Map<String, Object> endpoints = new LinkedHashMap<>();
        
        Map<String, String> createProduct = new LinkedHashMap<>();
        createProduct.put("method", "POST");
        createProduct.put("endpoint", "/api/products");
        createProduct.put("description", "Create a new product");
        
        Map<String, String> getAll = new LinkedHashMap<>();
        getAll.put("method", "GET");
        getAll.put("endpoint", "/api/products");
        getAll.put("description", "Get all products");
        
        Map<String, String> getById = new LinkedHashMap<>();
        getById.put("method", "GET");
        getById.put("endpoint", "/api/products/{id}");
        getById.put("description", "Get product by ID");
        
        Map<String, String> update = new LinkedHashMap<>();
        update.put("method", "PUT");
        update.put("endpoint", "/api/products/{id}");
        update.put("description", "Update product");
        
        Map<String, String> delete = new LinkedHashMap<>();
        delete.put("method", "DELETE");
        delete.put("endpoint", "/api/products/{id}");
        delete.put("description", "Delete product");
        
        Map<String, String> getByCategory = new LinkedHashMap<>();
        getByCategory.put("method", "GET");
        getByCategory.put("endpoint", "/api/products/category/{category}");
        getByCategory.put("description", "Get products by category");
        
        Map<String, String> getActive = new LinkedHashMap<>();
        getActive.put("method", "GET");
        getActive.put("endpoint", "/api/products/active/all");
        getActive.put("description", "Get active products");
        
        Map<String, String> search = new LinkedHashMap<>();
        search.put("method", "GET");
        search.put("endpoint", "/api/products/search/{name}");
        search.put("description", "Search products by name");
        
        endpoints.put("1. Create Product", createProduct);
        endpoints.put("2. Get All Products", getAll);
        endpoints.put("3. Get Product by ID", getById);
        endpoints.put("4. Update Product", update);
        endpoints.put("5. Delete Product", delete);
        endpoints.put("6. Get by Category", getByCategory);
        endpoints.put("7. Get Active Products", getActive);
        endpoints.put("8. Search by Name", search);
        
        ApiResponse<Map<String, Object>> response = new ApiResponse<>(
                HttpStatus.OK.value(),
                "API Service Documentation",
                endpoints
        );
        return ResponseEntity.ok(response);
    }
}
