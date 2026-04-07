package com.ecommerce.api.controller.v1.cart;

import com.ecommerce.api.dto.request.AddItemToCartRequest;
import com.ecommerce.api.dto.request.UpdateCartItemRequest;
import com.ecommerce.api.dto.response.CartItemResponse;
import com.ecommerce.api.dto.response.CartResponse;
import com.ecommerce.api.mapper.CartMapper;
import com.ecommerce.api.service.CartService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import java.util.UUID;

import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/carts")
@AllArgsConstructor
@Tag(name = "Shopping Cart", description = "Shopping cart management APIs")
public class CartController {

  private final CartService cartService;
  private final CartMapper cartMapper;

  @PostMapping
  @Operation(summary = "Create a new shopping cart", description = "Creates a new empty shopping cart")
  @ApiResponses(
      value = {
        @ApiResponse(responseCode = "201", description = "Cart created successfully"),
        @ApiResponse(responseCode = "500", description = "Internal server error")
      })
  public ResponseEntity<CartResponse> createCart() {
    CartResponse cart = cartService.createCart();
    return ResponseEntity.status(HttpStatus.CREATED).body(cart);
  }

  @GetMapping("/{cartId}")
  @Operation(summary = "Get cart by ID", description = "Retrieves a cart with all its items")
  @ApiResponses(
      value = {
        @ApiResponse(responseCode = "200", description = "Cart retrieved successfully"),
        @ApiResponse(responseCode = "404", description = "Cart not found")
      })
  public ResponseEntity<CartResponse> getCart(
      @Parameter(description = "Cart UUID") @PathVariable UUID cartId) {
    CartResponse cart = cartMapper.toDto(cartService.getCart(cartId));
    return ResponseEntity.ok(cart);
  }

  @PostMapping("/{cartId}/items")
  @Operation(
      summary = "Add item to cart",
      description = "Adds a product to the cart or updates quantity if already exists")
  @ApiResponses(
      value = {
        @ApiResponse(responseCode = "201", description = "Item added successfully"),
        @ApiResponse(responseCode = "400", description = "Invalid request or product not available"),
        @ApiResponse(responseCode = "404", description = "Cart or product not found")
      })
  public ResponseEntity<CartItemResponse> addItemToCart(
          @Parameter(description = "Cart UUID") @PathVariable UUID cartId,
      @Valid @RequestBody AddItemToCartRequest request) {
    CartItemResponse cartItem = cartService.addItemToCart(cartId, request);
    return ResponseEntity.status(HttpStatus.CREATED).body(cartItem);
  }

  @PutMapping("/{cartId}/items/{productId}")
  @Operation(summary = "Update cart item quantity", description = "Updates the quantity of an item in the cart")
  @ApiResponses(
      value = {
        @ApiResponse(responseCode = "200", description = "Item updated successfully"),
        @ApiResponse(responseCode = "400", description = "Invalid quantity or insufficient stock"),
        @ApiResponse(responseCode = "404", description = "Cart or cart item not found")
      })
  public ResponseEntity<CartItemResponse> updateCartItem(
      @Parameter(description = "Cart UUID") @PathVariable UUID cartId,
      @Parameter(description = "Product ID") @PathVariable Long productId,
      @Valid @RequestBody UpdateCartItemRequest request) {
    CartItemResponse cartItem = cartService.updateCartItem(cartId, productId, request);
    return ResponseEntity.ok(cartItem);
  }

  @DeleteMapping("/{cartId}/items/{productId}")
  @Operation(summary = "Remove item from cart", description = "Removes a specific product from the cart")
  @ApiResponses(
      value = {
        @ApiResponse(responseCode = "204", description = "Item removed successfully"),
        @ApiResponse(responseCode = "404", description = "Cart or cart item not found")
      })
  public ResponseEntity<Void> removeItemFromCart(
      @Parameter(description = "Cart UUID") @PathVariable UUID cartId,
      @Parameter(description = "Product ID") @PathVariable Long productId) {
    cartService.removeItemFromCart(cartId, productId);
    return ResponseEntity.noContent().build();
  }

  @DeleteMapping("/{cartId}/items")
  @Operation(summary = "Clear cart", description = "Removes all items from the cart")
  @ApiResponses(
      value = {
        @ApiResponse(responseCode = "204", description = "Cart cleared successfully"),
        @ApiResponse(responseCode = "404", description = "Cart not found")
      })
  public ResponseEntity<Void> clearCart(
      @Parameter(description = "Cart UUID") @PathVariable UUID cartId) {
    cartService.clearCart(cartId);
    return ResponseEntity.noContent().build();
  }

//  @PostMapping("/merge")
//  @Operation(
//      summary = "Merge guest cart to user cart",
//      description = "Merges a guest cart into a user's cart when they log in")
//  @ApiResponses(
//      value = {
//        @ApiResponse(responseCode = "200", description = "Carts merged successfully"),
//        @ApiResponse(responseCode = "404", description = "Cart or user not found")
//      })
//  public ResponseEntity<CartResponse> mergeGuestCartToUserCart(
//      @Parameter(description = "Guest cart UUID") @RequestParam UUID guestCartId,
//      @Parameter(description = "User ID") @RequestParam Long userId) {
//    CartResponse cart = cartService.mergeGuestCartToUserCart(guestCartId, userId);
//    return ResponseEntity.ok(cart);
//  }
}
