package com.ecommerce.api.repository;

import com.ecommerce.api.model.Order;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface OrderRepository extends JpaRepository<Order, UUID> {

    @EntityGraph(attributePaths = {"items.product"})
    List<Order> findByCustomer_Id(Long customerId);

    @EntityGraph(attributePaths = {"items.product"})
    Optional<Order> findByIdAndCustomer_Id(UUID orderId, Long customerId);
}
