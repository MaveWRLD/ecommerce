package com.ecommerce.api.util;

import com.ecommerce.api.exception.InsufficientStockException;
import com.ecommerce.api.exception.ProductNotAvailableException;
import com.ecommerce.api.model.Product;

public class ProductUtil {

    public static void validateProduct(Product product) {

        if (!product.getActive()) {
            throw new ProductNotAvailableException(product.getId());
        }

        if (product.getVendor() != null && !product.getVendor().getEnabled()) {
            throw new ProductNotAvailableException(
                    "Product vendor is not active for product: " + product.getId());
        }
    }

    public static void validateStock(Product product, Integer requestedQuantity) {
        if (product.getTrackInventory()
                && product.getStockQuantity() < requestedQuantity) {
            throw new InsufficientStockException(
                    product.getId(), product.getStockQuantity(), requestedQuantity);
        }
    }
}