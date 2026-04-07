package com.ecommerce.api.dto.response;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class OrderItemSummaryDto {
    private ProductSummaryDto product;
    private Integer quantity;
    private BigDecimal totalPrice;
}
