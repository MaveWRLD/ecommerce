package com.ecommerce.api.messaging.events.cart;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CartItemEventPayload {

  private Long productId;

  private Integer quantity;

  private Integer previousQuantity;
}
