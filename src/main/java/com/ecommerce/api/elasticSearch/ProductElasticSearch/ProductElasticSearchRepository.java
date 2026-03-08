package com.ecommerce.api.elasticSearch.ProductElasticSearch;

import com.ecommerce.api.model.Product;
import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductElasticSearch extends ElasticsearchRepository<Product, Long> {
}
