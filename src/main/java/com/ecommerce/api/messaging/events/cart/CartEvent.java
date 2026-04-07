package com.ecommerce.api.messaging.events.cart;

import java.time.LocalDateTime;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CartEvent {

  private UUID cartId;

  private Long userId;

  private CartEventType eventType;

  private LocalDateTime timestamp;

  private Object payload;

  public enum CartEventType {
    CART_CREATED,
    ITEM_ADDED,
    ITEM_UPDATED,
    ITEM_REMOVED,
    CART_CLEARED,
    CART_MERGED
  }
}
