package crud.spring.controller;

import crud.spring.dto.ProductRequestDTO;
import crud.spring.dto.ProductResponseDTO;
import crud.spring.service.ProductService;
import crud.spring.util.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
@RequiredArgsConstructor
@CrossOrigin(origins = "*", maxAge = 3600)
public class ProductController {

    private final ProductService productService;

    /**
     * Create a new product
     * POST /api/products
     */
    @PostMapping
    public ResponseEntity<ApiResponse<ProductResponseDTO>> createProduct(@Valid @RequestBody ProductRequestDTO productRequestDTO) {
        ProductResponseDTO productResponseDTO = productService.createProduct(productRequestDTO);
        ApiResponse<ProductResponseDTO> response = new ApiResponse<>(
                HttpStatus.CREATED.value(),
                "Product created successfully",
                productResponseDTO
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    /**
     * Get all products
     * GET /api/products
     */
    @GetMapping
    public ResponseEntity<ApiResponse<List<ProductResponseDTO>>> getAllProducts() {
        List<ProductResponseDTO> products = productService.getAllProducts();
        ApiResponse<List<ProductResponseDTO>> response = new ApiResponse<>(
                HttpStatus.OK.value(),
                "Products retrieved successfully",
                products
        );
        return ResponseEntity.ok(response);
    }

    /**
     * Get product by ID
     * GET /api/products/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ProductResponseDTO>> getProductById(@PathVariable("id") Long productId) {
        ProductResponseDTO productResponseDTO = productService.getProductById(productId);
        ApiResponse<ProductResponseDTO> response = new ApiResponse<>(
                HttpStatus.OK.value(),
                "Product retrieved successfully",
                productResponseDTO
        );
        return ResponseEntity.ok(response);
    }

    /**
     * Update product
     * PUT /api/products/{id}
     */
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<ProductResponseDTO>> updateProduct(
            @PathVariable("id") Long productId,
            @Valid @RequestBody ProductRequestDTO productRequestDTO) {
        ProductResponseDTO productResponseDTO = productService.updateProduct(productId, productRequestDTO);
        ApiResponse<ProductResponseDTO> response = new ApiResponse<>(
                HttpStatus.OK.value(),
                "Product updated successfully",
                productResponseDTO
        );
        return ResponseEntity.ok(response);
    }

    /**
     * Delete product
     * DELETE /api/products/{id}
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> deleteProduct(@PathVariable("id") Long productId) {
        productService.deleteProduct(productId);
        ApiResponse<String> response = new ApiResponse<>(
                HttpStatus.OK.value(),
                "Product deleted successfully",
                "Product ID: " + productId
        );
        return ResponseEntity.ok(response);
    }

    /**
     * Get products by category
     * GET /api/products/category/{category}
     */
    @GetMapping("/category/{category}")
    public ResponseEntity<ApiResponse<List<ProductResponseDTO>>> getProductsByCategory(
            @PathVariable("category") String category) {
        List<ProductResponseDTO> products = productService.getProductsByCategory(category);
        ApiResponse<List<ProductResponseDTO>> response = new ApiResponse<>(
                HttpStatus.OK.value(),
                "Products by category retrieved successfully",
                products
        );
        return ResponseEntity.ok(response);
    }

    /**
     * Get active products
     * GET /api/products/active/all
     */
    @GetMapping("/active/all")
    public ResponseEntity<ApiResponse<List<ProductResponseDTO>>> getActiveProducts() {
        List<ProductResponseDTO> products = productService.getActiveProducts();
        ApiResponse<List<ProductResponseDTO>> response = new ApiResponse<>(
                HttpStatus.OK.value(),
                "Active products retrieved successfully",
                products
        );
        return ResponseEntity.ok(response);
    }

    /**
     * Search products by name
     * GET /api/products/search/{name}
     */
    @GetMapping("/search/{name}")
    public ResponseEntity<ApiResponse<List<ProductResponseDTO>>> getProductsByName(
            @PathVariable("name") String productName) {
        List<ProductResponseDTO> products = productService.getProductsByName(productName);
        ApiResponse<List<ProductResponseDTO>> response = new ApiResponse<>(
                HttpStatus.OK.value(),
                "Products by name retrieved successfully",
                products
        );
        return ResponseEntity.ok(response);
    }

    /**
     * Check if product exists
     * HEAD /api/products/check/{name}
     */
    @HeadMapping("/check/{name}")
    public ResponseEntity<Void> checkProductExists(@PathVariable("name") String productName) {
        boolean exists = productService.isProductExists(productName);
        if (exists) {
            return ResponseEntity.ok().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    /**
     * Get total product count
     * GET /api/products/count/total
     */
    @GetMapping("/count/total")
    public ResponseEntity<ApiResponse<Long>> getTotalProductCount() {
        long count = productService.getTotalProductCount();
        ApiResponse<Long> response = new ApiResponse<>(
                HttpStatus.OK.value(),
                "Total product count retrieved successfully",
                count
        );
        return ResponseEntity.ok(response);
    }

    /**
     * Get product count by category
     * GET /api/products/count/category/{category}
     */
    @GetMapping("/count/category/{category}")
    public ResponseEntity<ApiResponse<Long>> countProductsByCategory(
            @PathVariable("category") String category) {
        long count = productService.countProductsByCategory(category);
        ApiResponse<Long> response = new ApiResponse<>(
                HttpStatus.OK.value(),
                "Product count by category retrieved successfully",
                count
        );
        return ResponseEntity.ok(response);
    }
}
