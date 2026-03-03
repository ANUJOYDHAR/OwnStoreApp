package com.example.demo.repository;

import com.example.demo.entity.OrderProductEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderProductRepository extends JpaRepository<OrderProductEntity, Long> {

    // Get all line items for a specific order
    List<OrderProductEntity> findByOrderId(Long orderId);

    // Get all line items for a specific product (useful for sales reports)
    List<OrderProductEntity> findByProductId(Long productId);
}
