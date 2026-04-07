package com.ecommerce.api.service;

import java.time.Instant;

import lombok.AllArgsConstructor;
import org.apache.kafka.common.errors.ResourceNotFoundException;
import org.checkerframework.checker.units.qual.A;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.ecommerce.api.dto.request.CreateProductRequest;
import com.ecommerce.api.elasticSearch.ProductElasticSearch.ProductDocument;
import com.ecommerce.api.mapper.ProductMapper;
import com.ecommerce.api.model.Product;
import com.ecommerce.api.repository.CategoryRepository;
import com.ecommerce.api.repository.ProductRepository;
import com.ecommerce.api.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@AllArgsConstructor
public class ProductService {

    private final ProductMapper productMapper;
    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private final UserRepository userRepository;
    private final KafkaTemplate<String, Object> kafkaTemplate;


    public void saveProduct(CreateProductRequest request) {

        var user = userRepository.findById(request.vendorId()).orElseThrow(
                () -> new ResourceNotFoundException("Vendor not found")
        );

        Product product = productMapper.toEntity(request);
        product.setCreatedAt(Instant.now());

        product.setVendor(user);

        if (request.categoryId() != null) {
            var category = categoryRepository.findById(request.categoryId()).orElse(null);
            product.setCategory(category);
        }

        var saved = productRepository.save(product);

        var document = productMapper.toDocument(saved);

        kafkaTemplate.send(
                "save-product",
                document.id().toString(),
                document
        );
    }

    public Product findProductById(Long productId) {
        return productRepository.findById(productId).orElseThrow(
                () -> new ResourceNotFoundException("Product not found")
        );
    }

    public ProductDocument updateProduct(Long id, CreateProductRequest request) {

        var product = productRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Product not found")
        );

        if (request.categoryId() != null) {
            var category = categoryRepository.findById(request.categoryId()).orElse(null);
            product.setCategory(category);
        }

        var updatedProduct = productMapper.partialUpdate(request, product);
        updatedProduct.setUpdatedAt(Instant.now());

        var document = productMapper.toDocument(updatedProduct);
        kafkaTemplate.send("save-product", productMapper.toDocument(updatedProduct));

        return document;
    }

    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }
}
