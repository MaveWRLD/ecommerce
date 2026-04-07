package com.ecommerce.api.service;

import com.ecommerce.api.dto.request.AddItemToCartRequest;
import com.ecommerce.api.dto.request.UpdateCartItemRequest;
import com.ecommerce.api.dto.response.CartItemResponse;
import com.ecommerce.api.dto.response.CartResponse;
import com.ecommerce.api.exception.*;
import com.ecommerce.api.mapper.CartItemMapper;
import com.ecommerce.api.mapper.CartMapper;
import com.ecommerce.api.model.Product;
import com.ecommerce.api.model.Cart;
import com.ecommerce.api.model.CartItem;
import com.ecommerce.api.repository.CartRepository;
import java.util.UUID;

import com.ecommerce.api.util.ProductUtil;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@AllArgsConstructor
@Slf4j
public class CartService {

  private final CartRepository cartRepository;
  private final ProductService productService;
  private final KafkaTemplate<String, Object> kafkaTemplate;
  private final CartItemMapper cartItemMapper;
  private final CartMapper cartMapper;

  @Transactional
  public CartResponse createCart() {
    Cart cart = Cart.builder().build();

    cart = cartRepository.save(cart);
    log.info("Created new cart with id: {}", cart.getId());

    kafkaTemplate.send(
            "save-cart",
            cart.getId().toString(),
            cart
    );

    return cartMapper.toDto(cart);
  }

  @Transactional(readOnly = true)
  public Cart getCart(UUID cartId) {
    Cart cart = cartRepository.findByIdWithItems(cartId).orElseThrow(
            () -> new CartNotFoundException(cartId)
    );
    return cart;
  }

    @Transactional
    public CartItemResponse addItemToCart(UUID cartId, AddItemToCartRequest request) {
        Cart cart = cartRepository.findById(cartId).orElseThrow(
                () -> new CartItemNotFoundException("Cart with id: " + cartId + " not found")
        );


        Product product = productService.findProductById(request.getProductId());
        ProductUtil.validateProduct(product);

        CartItem cartItem = cart.addItem(product);

        var quantity = cartItem.getQuantity();

        ProductUtil.validateStock(product, quantity);
        cartItem.setProduct(product);

        return cartItemMapper.toDto(cartItem);
    }

  @Transactional
  public CartItemResponse updateCartItem(
      UUID cartId, Long productId, UpdateCartItemRequest request) {

    Cart cart = cartRepository.findById(cartId).orElseThrow(
            () -> new CartItemNotFoundException("Cart with id: " + cartId + " not found")
    );

    Product product = productService.findProductById(productId);

    ProductUtil.validateProduct(product);

    CartItem cartItem = cart.getItem(productId);

    cartItem.setQuantity(request.getQuantity() + 1);

    return cartItemMapper.toDto(cartItem);
  }

  @Transactional
  public void removeItemFromCart(UUID cartId, Long productId) {
      Cart cart = cartRepository.findById(cartId).orElseThrow(
                () -> new CartItemNotFoundException("Cart with id: " + cartId + " not found")
        );

      cart.removeItem(productId);
  }

  @Transactional
  public void clearCart(UUID cartId) {
        Cart cart = cartRepository.findById(cartId).orElseThrow(
                () -> new CartItemNotFoundException("Cart with id: " + cartId + " not found")
        );
        cart.clearItems();
        log.info("Cleared all items from cart {}", cartId);
  }

//  @Transactional
//  public CartResponse mergeGuestCartToUserCart(UUID guestCartId, Long userId) {
//    Cart guestCart = cartRepository.findByIdWithItems(guestCartId).orElseThrow(
//            () -> new CartNotFoundException(guestCartId)
//    );
//
//    User user = userRepository.findById(userId).orElseThrow(() -> new ResourceNotFoundException("User", "id", userId));
//
//    // Find or create user's cart
//    Cart userCart =
//        cartRepository.findByUserId(userId).orElseGet(() -> {
//          Cart newCart = Cart.builder().user(user).build();
//          return cartRepository.save(newCart);
//        });
//
//    // Merge items from guest cart to user cart
//    for (CartItem guestItem : guestCart.getItems()) {
//      CartItem existingItem =
//          cartItemRepository
//              .findByCartIdAndProductId(userCart.getId(), guestItem.getProductId())
//              .orElse(null);
//
//      if (existingItem != null) {
//        // Update quantity if item already exists
//        existingItem.setQuantity(existingItem.getQuantity() + guestItem.getQuantity());
//        cartItemRepository.save(existingItem);
//      } else {
//        // Add new item to user cart
//        CartItem newItem =
//            CartItem.builder()
//                .cart(userCart)
//                .productId(guestItem.getProductId())
//                .quantity(guestItem.getQuantity())
//                .build();
//        userCart.addItem(newItem);
//        cartItemRepository.save(newItem);
//      }
//    }
//
//    // Delete guest cart
//    cartRepository.delete(guestCart);
//    log.info("Merged guest cart {} into user cart {} for user {}", guestCartId, userCart.getId(), userId);
//
//    return cartMapper.toDto(userCart);
//  }
}
