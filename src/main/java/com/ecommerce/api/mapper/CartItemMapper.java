package com.ecommerce.api.mapper;

import com.ecommerce.api.dto.request.AddItemToCartRequest;
import com.ecommerce.api.dto.response.CartItemResponse;
import com.ecommerce.api.model.CartItem;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CartItemMapper {

    CartItem toEntity(CartItemResponse cartItemResponse);

    @Mapping(target = "totalPrice", expression = "java(cartItem.getTotalPrice())")
    CartItemResponse toDto(CartItem cartItem);

    @Mapping(target = "cart", ignore = true)
    CartItem toEntity (AddItemToCartRequest request);
}
