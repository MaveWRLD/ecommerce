package com.ecommerce.api.exception;

public class InsufficientStockException extends BadRequestException {

  public InsufficientStockException(Long productId, Integer available, Integer requested) {
    super(
        String.format(
            "Insufficient stock for product '%s'. Available: %d, Requested: %d",
            productId, available, requested));
  }

  public InsufficientStockException(String message) {
    super(message);
  }
}
