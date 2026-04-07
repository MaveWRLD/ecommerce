package com.ecommerce.api.mapper;

import com.ecommerce.api.dto.response.CartResponse;
import com.ecommerce.api.model.Cart;
import org.mapstruct.*;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE, componentModel = MappingConstants.ComponentModel.SPRING)
public interface CartMapper {
    Cart toEntity(CartResponse cartResponse);

    @AfterMapping
    default void linkItems(@MappingTarget Cart cart) {
        cart.getItems().forEach(item -> item.setCart(cart));
    }

    @Mapping(target = "totalPrice", expression = "java(cart.getTotalPrice())")
    CartResponse toDto(Cart cart);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    Cart partialUpdate(CartResponse cartResponse, @MappingTarget Cart cart);
}