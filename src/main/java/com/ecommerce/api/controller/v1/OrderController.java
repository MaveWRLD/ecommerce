package com.ecommerce.api.controller.v1;

import com.ecommerce.api.dto.request.CheckoutRequest;
import com.ecommerce.api.dto.response.CheckoutResponse;
import com.ecommerce.api.dto.response.OrderResponseDto;
import com.ecommerce.api.mapper.OrderMapper;
import com.ecommerce.api.model.Order;
import com.ecommerce.api.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;


@RestController
@RequestMapping("/v1")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;
    private final OrderMapper orderMapper;

    @PostMapping("/checkout")
    public ResponseEntity<CheckoutResponse> checkout(
            @RequestBody CheckoutRequest request
    ) {
       Order order = orderService.createOrder(request.getCartId());
       return ResponseEntity.ok(new CheckoutResponse(order.getId()));
    }

    @GetMapping
    public ResponseEntity<List<OrderResponseDto>> getOrders() {
        var orders = orderService.getOrders();
        return ResponseEntity.ok(orders.stream().map(orderMapper::toDto).toList());
    }

    @GetMapping("/{orderId}")
    public ResponseEntity<OrderResponseDto> getOrderById(@PathVariable("orderId") UUID orderId) {
        var orders = orderService.getOrderById(orderId);
        return ResponseEntity.ok(orderMapper.toDto(orders));
    }

}
