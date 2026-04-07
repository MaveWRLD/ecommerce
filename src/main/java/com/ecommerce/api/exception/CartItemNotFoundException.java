package com.ecommerce.api.exception;

import java.util.UUID;

public class CartItemNotFoundException extends ResourceNotFoundException {

  public CartItemNotFoundException(UUID cartId, Long productId) {
    super(
        String.format(
            "Cart item not found with cartId: '%s' and productId: '%s'", cartId, productId));
  }

  public CartItemNotFoundException(String message) {
    super(message);
  }
}
