package crud.spring.util;

import crud.spring.dto.ProductRequestDTO;
import crud.spring.dto.ProductResponseDTO;
import crud.spring.entity.Product;
import org.springframework.stereotype.Component;

@Component
public class ProductMapper {

    /**
     * Convert ProductRequestDTO to Product Entity
     */
    public Product mapToEntity(ProductRequestDTO productRequestDTO) {
        if (productRequestDTO == null) {
            return null;
        }

        return Product.builder()
                .productName(productRequestDTO.getProductName())
                .description(productRequestDTO.getDescription())
                .price(productRequestDTO.getPrice())
                .quantity(productRequestDTO.getQuantity())
                .category(productRequestDTO.getCategory())
                .isActive(productRequestDTO.getIsActive() != null ? productRequestDTO.getIsActive() : true)
                .build();
    }

    /**
     * Convert Product Entity to ProductResponseDTO
     */
    public ProductResponseDTO mapToResponseDTO(Product product) {
        if (product == null) {
            return null;
        }

        return ProductResponseDTO.builder()
                .productId(product.getProductId())
                .productName(product.getProductName())
                .description(product.getDescription())
                .price(product.getPrice())
                .quantity(product.getQuantity())
                .category(product.getCategory())
                .isActive(product.getIsActive())
                .createdAt(product.getCreatedAt())
                .updatedAt(product.getUpdatedAt())
                .build();
    }

    /**
     * Convert Product Entity to ProductRequestDTO
     */
    public ProductRequestDTO mapToRequestDTO(Product product) {
        if (product == null) {
            return null;
        }

        return ProductRequestDTO.builder()
                .productName(product.getProductName())
                .description(product.getDescription())
                .price(product.getPrice())
                .quantity(product.getQuantity())
                .category(product.getCategory())
                .isActive(product.getIsActive())
                .build();
    }
}
