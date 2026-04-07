package com.ecommerce.api.model;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;
import lombok.*;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

@Entity
@Table(name = "carts")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@EntityListeners(AuditingEntityListener.class)
public class Cart {

  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  @Column(name = "id", nullable = false)
  private UUID id;

  @Column(name = "date_created", insertable = false, updatable = false)
  private LocalDateTime dateCreated;

  @OneToMany(mappedBy = "cart", cascade = CascadeType.ALL, orphanRemoval = true)
  @Builder.Default
  private Set<CartItem> items = new HashSet<>();

  public BigDecimal getTotalPrice(){
      return items.stream()
              .map(CartItem::getTotalPrice)
              .reduce(BigDecimal.ZERO, BigDecimal::add);
  };

  public CartItem getItem(Long productId){
      return items
              .stream()
              .filter(item -> item.getProduct().getId().equals(productId))
              .findFirst()
              .orElse(null);
  }

  public CartItem addItem(Product product){
      CartItem cartItem = getItem(product.getId());

      if (cartItem != null) {
          cartItem.setQuantity(cartItem.getQuantity() + 1);
      } else {
          cartItem = new CartItem();
          cartItem.setProduct(product);
          cartItem.setCart(this);
          cartItem.setQuantity(1);
          items.add(cartItem);
      }

      return cartItem;
  }

  public void removeItem(Long productId){
      this.getItems().removeIf(item -> item.getProduct().getId().equals(productId));
  }

  public void clearItems(){
      items.clear();
  }
}
