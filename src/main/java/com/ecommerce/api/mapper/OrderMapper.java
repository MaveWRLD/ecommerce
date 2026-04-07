package com.ecommerce.api.mapper;

import com.ecommerce.api.dto.response.OrderResponseDto;
import com.ecommerce.api.model.Order;
import org.mapstruct.Mapper;


@Mapper(componentModel = "spring")
public interface OrderMapper {

    OrderResponseDto toDto(Order order);
}
