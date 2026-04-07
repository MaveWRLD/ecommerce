package com.ecommerce.api.exception;

import java.util.UUID;

public class CartNotFoundException extends ResourceNotFoundException {

  public CartNotFoundException(UUID cartId) {
    super("Cart", "id", cartId.toString());
  }

  public CartNotFoundException(String message) {
    super(message);
  }
}
