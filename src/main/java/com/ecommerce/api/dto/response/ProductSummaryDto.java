package com.ecommerce.api.dto.response;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class ProductSummaryDto{
    private Long id;
    private String name;
    private BigDecimal price;
}
