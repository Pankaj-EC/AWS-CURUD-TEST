package crud.spring.repository;

import crud.spring.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    /**
     * Find products by product name (case-insensitive)
     */
    List<Product> findByProductNameIgnoreCase(String productName);

    /**
     * Find products by category
     */
    List<Product> findByCategory(String category);

    /**
     * Find all active products
     */
    List<Product> findByIsActiveTrue();

    /**
     * Find all inactive products
     */
    List<Product> findByIsActiveFalse();

    /**
     * Find product by exact name and category
     */
    Optional<Product> findByProductNameAndCategory(String productName, String category);

    /**
     * Custom query to find products by category and active status
     */
    @Query("SELECT p FROM Product p WHERE p.category = :category AND p.isActive = true")
    List<Product> findActiveByCategoryCustom(@Param("category") String category);

    /**
     * Check if product exists by name
     */
    boolean existsByProductName(String productName);

    /**
     * Count products by category
     */
    long countByCategory(String category);

    /**
     * Count products by category
     */
    long countByCategory(String category);
}
