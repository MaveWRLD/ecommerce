package com.ecommerce.api.mapper;

import com.ecommerce.api.dto.request.CreateProductRequest;
import com.ecommerce.api.elasticSearch.ProductElasticSearch.ProductDocument;
import com.ecommerce.api.model.Product;
import org.mapstruct.*;


@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE, componentModel = MappingConstants.ComponentModel.SPRING)
public interface ProductMapper {
    Product toEntity(CreateProductRequest createProductRequest);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    Product partialUpdate(CreateProductRequest createProductRequest, @MappingTarget Product product);

    @Mapping(source = "category.id", target = "categoryId")
    @Mapping(source = "category.name", target = "categoryName")
    ProductDocument toDocument(Product product);
}