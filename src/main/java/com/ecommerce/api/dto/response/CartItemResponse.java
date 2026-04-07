package com.ecommerce.api.dto.response;

import java.math.BigDecimal;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CartItemResponse {

  private ProductSummary product;

  private Integer quantity;

  private BigDecimal totalPrice;

  @Data
  @NoArgsConstructor
  @AllArgsConstructor
  @Builder
  public static class ProductSummary {
    private Long id;
    private String name;
    private BigDecimal price;
  }
}
