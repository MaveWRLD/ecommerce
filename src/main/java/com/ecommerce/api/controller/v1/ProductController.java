package com.ecommerce.api.controller.v1;

import com.ecommerce.api.dto.request.CreateProductRequest;
import com.ecommerce.api.elasticSearch.ProductElasticSearch.ProductDocument;
import com.ecommerce.api.service.ProductElasticSearchService;
import com.ecommerce.api.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;

@RestController
@RequestMapping("/v1/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;
    private final ProductElasticSearchService productElasticSearchService;


    @PostMapping
    public ResponseEntity<Void> createProduct(@RequestBody CreateProductRequest request) {
        productService.saveProduct(request);
        return ResponseEntity.status(201).build();
    }

    @GetMapping
    public ResponseEntity<Iterable<ProductDocument>> getAllProducts(
            @RequestParam(required = false) Long categoryId
    ) throws IOException {
        var products = productElasticSearchService.getProducts(categoryId);
        return ResponseEntity.ok(products);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductDocument> getProductDetails(@PathVariable Long id) {
        var product = productElasticSearchService.getProductById(id);
        return ResponseEntity.ok(product);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProductDocument> updateProduct(
            @PathVariable Long id,
            @RequestBody CreateProductRequest request) {
        var updatedProduct = productService.updateProduct(id, request);
        return ResponseEntity.ok(updatedProduct);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
        return ResponseEntity.noContent().build();
    }
}
