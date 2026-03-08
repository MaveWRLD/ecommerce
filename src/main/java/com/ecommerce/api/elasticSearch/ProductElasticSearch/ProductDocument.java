package com.ecommerce.api.elasticSearch.ProductElasticSearch;

import org.springframework.data.elasticsearch.annotations.Document;

import java.math.BigDecimal;

@Document(indexName = "products")
public record ProductDocument(Long id, String name, String slug, String Description, BigDecimal price,
                              Long categoryId, String categoryName) {
}
