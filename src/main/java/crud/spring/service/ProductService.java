package crud.spring.service;

import crud.spring.dto.ProductRequestDTO;
import crud.spring.dto.ProductResponseDTO;
import java.util.List;

public interface ProductService {

    /**
     * Create a new product
     */
    ProductResponseDTO createProduct(ProductRequestDTO productRequestDTO);

    /**
     * Get product by ID
     */
    ProductResponseDTO getProductById(Long productId);

    /**
     * Get all products
     */
    List<ProductResponseDTO> getAllProducts();

    /**
     * Update product
     */
    ProductResponseDTO updateProduct(Long productId, ProductRequestDTO productRequestDTO);

    /**
     * Delete product by ID
     */
    void deleteProduct(Long productId);

    /**
     * Get products by category
     */
    List<ProductResponseDTO> getProductsByCategory(String category);

    /**
     * Get active products
     */
    List<ProductResponseDTO> getActiveProducts();

    /**
     * Get products by name
     */
    List<ProductResponseDTO> getProductsByName(String productName);

    /**
     * Check if product exists
     */
    boolean isProductExists(String productName);

    /**
     * Get count of products
     */
    long getTotalProductCount();

    /**
     * Count products by category
     */
    long countProductsByCategory(String category);
}
