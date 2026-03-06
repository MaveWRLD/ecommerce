package com.ecommerce.api.repository;

import com.ecommerce.api.model.Product;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

  Optional<Product> findBySlug(String slug);

  Optional<Product> findBySku(String sku);

  Page<Product> findAll(Pageable pageable);

  Page<Product> findByCategoryId(Long categoryId, Pageable pageable);

  Page<Product> findByVendorId(Long vendorId, Pageable pageable);

  Page<Product> findByActiveTrue(Pageable pageable);

  Page<Product> findByFeaturedTrue(Pageable pageable);

  @Query(
      "SELECT p FROM Product p WHERE LOWER(p.name) LIKE"
          + " LOWER(CONCAT('%', :searchTerm, '%')) OR LOWER(p.description) LIKE"
          + " LOWER(CONCAT('%', :searchTerm, '%'))")
  Page<Product> searchProducts(@Param("searchTerm") String searchTerm, Pageable pageable);

  @Query(
      "SELECT p FROM Product p WHERE p.stockQuantity <="
          + " p.lowStockThreshold AND p.trackInventory = true")
  List<Product> findLowStockProducts();

  Boolean existsBySlug(String slug);

  Boolean existsBySku(String sku);
}
