package com.ecommerce.api.dto.request;

import com.ecommerce.api.model.Product;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * DTO for {@link Product}
 */
public record CreateProductRequest(
        @NotBlank(message = "Product name cannot be empty") String name,
        @NotBlank(message = "Product description cannot be empty") String description,
        @NotNull(message = "Product price cannot be empty") BigDecimal price,
        @NotNull(message = "Product stock quantity cannot be empty") Integer stockQuantity,
        @NotNull(message = "Product cost cannot be empty") BigDecimal costPrice,
        @NotNull(message = "Product category cannot be empty") Long vendorId,
        Long categoryId
    ) implements Serializable {}