package com.ecommerce.api.service;

import java.io.IOException;

import lombok.AllArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.ecommerce.api.elasticSearch.ProductElasticSearch.ProductDocument;
import com.ecommerce.api.elasticSearch.ProductElasticSearch.ProductElasticSearchRepository;

import co.elastic.clients.elasticsearch.ElasticsearchClient;
import co.elastic.clients.elasticsearch.core.SearchResponse;
import co.elastic.clients.elasticsearch.core.search.Hit;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@AllArgsConstructor
public class ProductElasticSearchService {

    private final ProductElasticSearchRepository productElasticSearchRepository;
    private final ElasticsearchClient client;

    @KafkaListener(topics = "save-product")
    public void saveProductToElasticSearch(ProductDocument productDocument) {
        productElasticSearchRepository.save(productDocument);
    }

    public Iterable<ProductDocument> getWithProducts(Long categoryId) throws IOException {
        SearchResponse<ProductDocument> response = client.search(s -> {
            s.index("products");
            if (categoryId == null) {
                s.query(q -> q.matchAll(ma -> ma));
            } else {
                s.query(q -> q.term(t -> t.field("categoryId").value(categoryId)));
            }
                    return s;
            },
                ProductDocument.class
        );
        return response.hits().hits().stream()
                .map(Hit::source)
                .toList();
    }

    public Iterable<ProductDocument> getProducts(Long categoryId) {
        if (categoryId == null) {
            return productElasticSearchRepository.findAll();
        } else {
            return productElasticSearchRepository.findByCategoryId(categoryId);
        }
    }

    public ProductDocument getProductById(Long id) {
        return productElasticSearchRepository.findById(id).orElseThrow(
                () -> new RuntimeException("Product not found")
        );
    }

    @KafkaListener(topics = "delete-product")
    public void deleteProduct(Long id) {

        log.info("Deleting product with id: {}", id);

        productElasticSearchRepository.deleteById(id);

        log.info("Product deleted with id: {}", id);
    }
}
