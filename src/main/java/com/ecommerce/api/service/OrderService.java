package com.ecommerce.api.service;

import com.ecommerce.api.model.Cart;
import com.ecommerce.api.model.Order;
import com.ecommerce.api.model.OrderItem;
import com.ecommerce.api.model.User;
import com.ecommerce.api.model.enums.OrderStatus;
import com.ecommerce.api.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.Instant;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final CartService cartService;
    private final AuthService authService;

    @Transactional
    public Order createOrder(UUID cartId) {
        Cart cart = cartService.getCart(cartId);
        log.info("Cart {} loaded: {} items, total={}", cart.getId(), cart.getItems().size(), cart.getTotalPrice());

        User customer = authService.getCurrentUser();
        log.info("Creating order for customerId={}", customer.getId());

        Order order = new Order();
        order.setCustomer(customer);
        order.setStatus(OrderStatus.PENDING);
        order.setCreatedAt(Instant.now());
        order.setTotalPrice(cart.getTotalPrice());

        setOrderItems(order, cart);
        log.info("Order items mapped: {} items", order.getItems().size());

        cart.clearItems();

        Order savedOrder = orderRepository.save(order);
        log.info("Order created: id={}, total={}", savedOrder.getId(), savedOrder.getTotalPrice());

        return savedOrder;
    }

    @Transactional
    public List<Order> getOrders() {
        var user = authService.getCurrentUser();
        return orderRepository.findByCustomer_Id(user.getId());
    }

    @Transactional
    public Order getOrderById(UUID orderId) {
        var user = authService.getCurrentUser();
        var order = orderRepository.findByIdAndCustomer_Id(orderId, user.getId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.FORBIDDEN, "Access denied"));

        if (!Objects.equals(order.getCustomer().getId(), user.getId())) {
            throw new RuntimeException("You are not authorized to view this order");
        }

        return order;
    }

    private void setOrderItems(Order order, Cart cart) {
        cart.getItems().forEach(item -> {
            log.debug("Mapping item: productId={}, qty={}, total={}",
                    item.getProduct().getId(), item.getQuantity(), item.getTotalPrice());

            OrderItem orderItem = new OrderItem();
            orderItem.setOrder(order);
            orderItem.setProduct(item.getProduct());
            orderItem.setQuntity(item.getQuantity());
            orderItem.setUnitPrice(item.getProduct().getPrice());
            orderItem.setTotalPrice(item.getTotalPrice());

            order.addItem(orderItem);
        });
    }
}
