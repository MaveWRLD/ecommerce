package com.ecommerce.api.dto.response;

import java.math.BigDecimal;

public record ProductDto(
        Long id,
        String name,
        String slug,
        String description,
        BigDecimal price,
        Long categoryId,
        String categoryName
) {}
