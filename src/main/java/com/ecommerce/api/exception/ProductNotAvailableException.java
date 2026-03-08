package com.ecommerce.api.exception;

public class ProductNotAvailableException extends BadRequestException {

  public ProductNotAvailableException(Long productId) {
    super(String.format("Product with id '%s' is not available", productId));
  }

  public ProductNotAvailableException(String message) {
    super(message);
  }
}
