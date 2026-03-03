package com.example.demo.service;

import com.example.demo.dtos.ProductDto;
import java.util.List;
import com.example.demo.entity.CategoryEntity;
import com.example.demo.entity.ProductEntity;
import com.example.demo.repository.CategoryRepository;
import com.example.demo.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    // Create product with category
    public ProductEntity createProduct(ProductDto productDto) {

        // ✅ Step 1: Fetch Category from DB
        CategoryEntity category = categoryRepository.findById(productDto.getCategoryId())
                .orElseThrow(() -> new RuntimeException("Category not found"));

        // ✅ Step 2: Map DTO to Entity
        ProductEntity product = ProductEntity.builder()
                .name(productDto.getName())
                .price(productDto.getPrice())
                .quantity(productDto.getQuantity())
                .brand(productDto.getBrand())
                .description(productDto.getDescription())
                .category(category) // Set the category here
                .build();

        // ✅ Step 3: Save Product
        return productRepository.save(product);
    }

    // Optional: Get all products
    public List<ProductEntity> getAllProducts() {
        return productRepository.findAll();
    }

    public ProductEntity getProductById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
    }
}