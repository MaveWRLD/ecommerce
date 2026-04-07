package com.ecommerce.api.dto.response;


import com.ecommerce.api.model.enums.OrderStatus;
import lombok.*;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderResponseDto {

    private UUID id;
    private OrderStatus status;
    private Instant createdAt;
    private List<OrderItemSummaryDto> items;
    private UserDetailsSummaryDto customer;
    private BigDecimal totalPrice;
}
