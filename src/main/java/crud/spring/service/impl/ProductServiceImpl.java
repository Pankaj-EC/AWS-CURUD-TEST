package crud.spring.service.impl;

import crud.spring.dto.ProductRequestDTO;
import crud.spring.dto.ProductResponseDTO;
import crud.spring.entity.Product;
import crud.spring.exception.InvalidDataException;
import crud.spring.exception.ResourceNotFoundException;
import crud.spring.repository.ProductRepository;
import crud.spring.service.ProductService;
import crud.spring.util.ProductMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    @Override
    public ProductResponseDTO createProduct(ProductRequestDTO productRequestDTO) {
        validateProductRequest(productRequestDTO);

        if (productRepository.existsByProductName(productRequestDTO.getProductName())) {
            throw new InvalidDataException("Product with name '" + productRequestDTO.getProductName() + "' already exists");
        }

        Product product = productMapper.mapToEntity(productRequestDTO);
        Product savedProduct = productRepository.save(product);
        return productMapper.mapToResponseDTO(savedProduct);
    }

    @Override
    @Transactional(readOnly = true)
    public ProductResponseDTO getProductById(Long productId) {
        if (productId == null || productId <= 0) {
            throw new InvalidDataException("Invalid product ID");
        }

        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with ID: " + productId));

        return productMapper.mapToResponseDTO(product);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductResponseDTO> getAllProducts() {
        return productRepository.findAll()
                .stream()
                .map(productMapper::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    public ProductResponseDTO updateProduct(Long productId, ProductRequestDTO productRequestDTO) {
        if (productId == null || productId <= 0) {
            throw new InvalidDataException("Invalid product ID");
        }

        validateProductRequest(productRequestDTO);

        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with ID: " + productId));

        // Update product fields
        if (productRequestDTO.getProductName() != null) {
            product.setProductName(productRequestDTO.getProductName());
        }
        if (productRequestDTO.getDescription() != null) {
            product.setDescription(productRequestDTO.getDescription());
        }
        if (productRequestDTO.getPrice() != null) {
            product.setPrice(productRequestDTO.getPrice());
        }
        if (productRequestDTO.getQuantity() != null) {
            product.setQuantity(productRequestDTO.getQuantity());
        }
        if (productRequestDTO.getCategory() != null) {
            product.setCategory(productRequestDTO.getCategory());
        }
        if (productRequestDTO.getIsActive() != null) {
            product.setIsActive(productRequestDTO.getIsActive());
        }

        Product updatedProduct = productRepository.save(product);
        return productMapper.mapToResponseDTO(updatedProduct);
    }

    @Override
    public void deleteProduct(Long productId) {
        if (productId == null || productId <= 0) {
            throw new InvalidDataException("Invalid product ID");
        }

        if (!productRepository.existsById(productId)) {
            throw new ResourceNotFoundException("Product not found with ID: " + productId);
        }

        productRepository.deleteById(productId);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductResponseDTO> getProductsByCategory(String category) {
        if (category == null || category.trim().isEmpty()) {
            throw new InvalidDataException("Category cannot be null or empty");
        }

        return productRepository.findByCategory(category)
                .stream()
                .map(productMapper::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductResponseDTO> getActiveProducts() {
        return productRepository.findByIsActiveTrue()
                .stream()
                .map(productMapper::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductResponseDTO> getProductsByName(String productName) {
        if (productName == null || productName.trim().isEmpty()) {
            throw new InvalidDataException("Product name cannot be null or empty");
        }

        return productRepository.findByProductNameIgnoreCase(productName)
                .stream()
                .map(productMapper::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public boolean isProductExists(String productName) {
        if (productName == null || productName.trim().isEmpty()) {
            throw new InvalidDataException("Product name cannot be null or empty");
        }

        return productRepository.existsByProductName(productName);
    }

    @Override
    @Transactional(readOnly = true)
    public long getTotalProductCount() {
        return productRepository.count();
    }

    @Override
    @Transactional(readOnly = true)
    public long countProductsByCategory(String category) {
        if (category == null || category.trim().isEmpty()) {
            throw new InvalidDataException("Category cannot be null or empty");
        }

        return productRepository.countByCategory(category);
    }

    /**
     * Validate product request data
     */
    private void validateProductRequest(ProductRequestDTO productRequestDTO) {
        if (productRequestDTO == null) {
            throw new InvalidDataException("Product request cannot be null");
        }

        if (productRequestDTO.getProductName() == null || productRequestDTO.getProductName().trim().isEmpty()) {
            throw new InvalidDataException("Product name cannot be null or empty");
        }

        if (productRequestDTO.getPrice() == null || productRequestDTO.getPrice().signum() <= 0) {
            throw new InvalidDataException("Price must be greater than zero");
        }

        if (productRequestDTO.getQuantity() == null || productRequestDTO.getQuantity() < 0) {
            throw new InvalidDataException("Quantity cannot be negative");
        }
    }
}
