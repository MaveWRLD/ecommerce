package com.ecommerce.api.service;

import java.time.Instant;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ecommerce.api.dto.request.CreateProductRequest;
import com.ecommerce.api.dto.response.ProductDto;
import com.ecommerce.api.exception.ResourceNotFoundException;
import com.ecommerce.api.mapper.ProductMapper;
import com.ecommerce.api.model.Product;
import com.ecommerce.api.repository.CategoryRepository;
import com.ecommerce.api.repository.ProductRepository;

@Slf4j
@Service
@AllArgsConstructor
public class ProductService {

    private final ProductMapper productMapper;
    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    @Transactional
    public void saveProduct(CreateProductRequest request) {
        Product product = productMapper.toEntity(request);
        product.setCreatedAt(Instant.now());

        if (request.categoryId() != null) {
            var category = categoryRepository.findById(request.categoryId()).orElse(null);
            product.setCategory(category);
        }

        productRepository.save(product);
    }

    public List<ProductDto> getAllProducts(Long categoryId) {
        List<Product> products = categoryId != null
                ? productRepository.findByCategoryId(categoryId, Pageable.unpaged()).getContent()
                : productRepository.findAll();
        return products.stream().map(productMapper::toDto).toList();
    }

    public ProductDto getProductById(Long id) {
        return productMapper.toDto(
                productRepository.findById(id).orElseThrow(
                        () -> new ResourceNotFoundException("Product", "id", id)
                )
        );
    }

    public Product findProductById(Long productId) {
        return productRepository.findById(productId).orElseThrow(
                () -> new ResourceNotFoundException("Product", "id", productId)
        );
    }

    @Transactional
    public ProductDto updateProduct(Long id, CreateProductRequest request) {
        var product = productRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Product", "id", id)
        );

        if (request.categoryId() != null) {
            var category = categoryRepository.findById(request.categoryId()).orElse(null);
            product.setCategory(category);
        }

        var updatedProduct = productMapper.partialUpdate(request, product);
        updatedProduct.setUpdatedAt(Instant.now());

        return productMapper.toDto(productRepository.save(updatedProduct));
    }

    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }
}
