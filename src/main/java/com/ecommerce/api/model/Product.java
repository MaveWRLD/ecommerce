package com.ecommerce.api.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Set;
import lombok.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

@Entity
@Table(name = "products")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@EntityListeners(AuditingEntityListener.class)
public class Product {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(nullable = false)
  private String name;

  @Column(nullable = false)
  private String slug;

  @Column(nullable = false)
  private String sku;

  @Column(columnDefinition = "TEXT")
  private String description;

  @Column(nullable = false, precision = 10, scale = 2)
  private BigDecimal price;

  @Column(precision = 10, scale = 2)
  private BigDecimal compareAtPrice;

  @Column(precision = 10, scale = 2)
  private BigDecimal costPerItem;

  @Column(nullable = false)
  private Integer stockQuantity = 0;

  private Integer lowStockThreshold = 10;

  @Column(nullable = false)
  private Boolean trackInventory = true;

  @ManyToOne
  @JoinColumn(name = "category_id")
  private Category category;

  @ManyToOne
  @JoinColumn(name = "vendor_id", nullable = false)
  private User vendor;

  
  @ElementCollection
  @CollectionTable(name = "product_images", joinColumns = @JoinColumn(name = "product_id"))
  @Column(name = "image_url")
  private Set<String> imageUrls;

  @Column(nullable = false)
  private Boolean active = true;

  @Column(nullable = false)
  private Boolean featured = false;

  private Double averageRating = 0.0;

  private Integer reviewCount = 0;

  @Column(columnDefinition = "TEXT")
  private String metaTitle;

  @Column(columnDefinition = "TEXT")
  private String metaDescription;

  @CreatedDate
  @Column(nullable = false, updatable = false)
  private LocalDateTime createdAt;

  @LastModifiedDate
  @Column(nullable = false)
  private LocalDateTime updatedAt;
}
