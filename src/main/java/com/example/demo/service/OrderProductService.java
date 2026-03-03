package com.example.demo.service;

import com.example.demo.dtos.OrderProductDto;
import com.example.demo.entity.OrderEntity;
import com.example.demo.entity.OrderProductEntity;
import com.example.demo.entity.ProductEntity;
import com.example.demo.repository.OrderProductRepository;
import com.example.demo.repository.OrderRepository;
import com.example.demo.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderProductService {

    private final OrderRepository orderRepository;
    private final OrderProductRepository orderProductRepository;
    private final ProductRepository productRepository;

    // ✅ Create a new order with line items
    @Transactional
    public OrderEntity createOrder(OrderProductDto dto) {

        // Step 1: Build and save the order
        OrderEntity order = OrderEntity.builder()
                .customerName(dto.getCustomerName())
                .customerEmail(dto.getCustomerEmail())
                .status("PENDING")
                .build();
        order.setCreatedAt(LocalDateTime.now());

        OrderEntity savedOrder = orderRepository.save(order);

        // Step 2: Map each OrderItemDto → OrderProductEntity
        for (OrderProductDto.OrderItemDto item : dto.getItems()) {

            // Fetch the product
            ProductEntity product = productRepository.findById(item.getProductId())
                    .orElseThrow(() -> new RuntimeException(
                            "Product not found with id: " + item.getProductId()));

            // Build the line item — snapshot the current unit price
            OrderProductEntity lineItem = OrderProductEntity.builder()
                    .order(savedOrder)
                    .product(product)
                    .quantity(item.getQuantity())
                    .unitPrice(product.getPrice()) // price snapshot
                    .build();

            orderProductRepository.save(lineItem);
        }

        // Return the order with relationships loaded
        return orderRepository.findById(savedOrder.getId())
                .orElseThrow(() -> new RuntimeException("Order not found after save"));
    }

    // ✅ Get all orders
    public List<OrderEntity> getAllOrders() {
        return orderRepository.findAll();
    }

    // ✅ Get a single order by ID
    public OrderEntity getOrderById(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found with id: " + id));
    }

    // ✅ Get all orders for a customer (by email)
    public List<OrderEntity> getOrdersByEmail(String email) {
        return orderRepository.findByCustomerEmail(email);
    }

    // ✅ Get all orders by status
    public List<OrderEntity> getOrdersByStatus(String status) {
        return orderRepository.findByStatus(status);
    }

    // ✅ Get all line items for a specific order
    public List<OrderProductEntity> getOrderItems(Long orderId) {
        // Ensure the order exists first
        orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found with id: " + orderId));
        return orderProductRepository.findByOrderId(orderId);
    }

    // ✅ Update order status (e.g. CONFIRMED, SHIPPED, DELIVERED, CANCELLED)
    @Transactional
    public OrderEntity updateOrderStatus(Long id, String status) {
        OrderEntity order = orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found with id: " + id));
        order.setStatus(status);
        order.setUpdatedAt(LocalDateTime.now());
        return orderRepository.save(order);
    }

    // ✅ Delete an order and its line items (cascaded)
    @Transactional
    public void deleteOrder(Long id) {
        OrderEntity order = orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found with id: " + id));
        orderRepository.delete(order);
    }
}
