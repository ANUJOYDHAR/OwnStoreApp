package com.example.demo.controller;

import com.example.demo.dtos.OrderProductDto;
import com.example.demo.entity.OrderEntity;
import com.example.demo.entity.OrderProductEntity;
import com.example.demo.service.OrderProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/ownstoreapp/api/orders")
@RequiredArgsConstructor
public class OrderProductController {

    private final OrderProductService orderProductService;

    // ✅ POST /ownstoreapp/api/orders
    // Create a new order with products
    @PostMapping
    public ResponseEntity<OrderEntity> createOrder(@RequestBody OrderProductDto dto) {
        OrderEntity order = orderProductService.createOrder(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(order);
    }

    // ✅ GET /ownstoreapp/api/orders
    // Get all orders
    @GetMapping
    public ResponseEntity<List<OrderEntity>> getAllOrders() {
        return ResponseEntity.ok(orderProductService.getAllOrders());
    }

    // ✅ GET /ownstoreapp/api/orders/{id}
    // Get a single order by ID
    @GetMapping("/{id}")
    public ResponseEntity<OrderEntity> getOrderById(@PathVariable Long id) {
        return ResponseEntity.ok(orderProductService.getOrderById(id));
    }

    // ✅ GET /ownstoreapp/api/orders/by-email?email=someone@example.com
    // Get all orders for a customer email
    @GetMapping("/by-email")
    public ResponseEntity<List<OrderEntity>> getOrdersByEmail(@RequestParam String email) {
        return ResponseEntity.ok(orderProductService.getOrdersByEmail(email));
    }

    // ✅ GET /ownstoreapp/api/orders/by-status?status=PENDING
    // Filter orders by status
    @GetMapping("/by-status")
    public ResponseEntity<List<OrderEntity>> getOrdersByStatus(@RequestParam String status) {
        return ResponseEntity.ok(orderProductService.getOrdersByStatus(status));
    }

    // ✅ GET /ownstoreapp/api/orders/{id}/items
    // Get all line items (products) for an order
    @GetMapping("/{id}/items")
    public ResponseEntity<List<OrderProductEntity>> getOrderItems(@PathVariable Long id) {
        return ResponseEntity.ok(orderProductService.getOrderItems(id));
    }

    // ✅ PATCH /ownstoreapp/api/orders/{id}/status?status=CONFIRMED
    // Update order status
    @PatchMapping("/{id}/status")
    public ResponseEntity<OrderEntity> updateOrderStatus(
            @PathVariable Long id,
            @RequestParam String status) {
        return ResponseEntity.ok(orderProductService.updateOrderStatus(id, status));
    }

    // ✅ DELETE /ownstoreapp/api/orders/{id}
    // Delete an order (cascades to line items)
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteOrder(@PathVariable Long id) {
        orderProductService.deleteOrder(id);
        return ResponseEntity.noContent().build();
    }
}
