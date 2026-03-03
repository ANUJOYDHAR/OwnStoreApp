package com.example.demo.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "order_products")
@Data
@EqualsAndHashCode(callSuper = true)
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class OrderProductEntity extends BaseEntity {

    // Many order_products belong to one order
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_id", nullable = false)
    private OrderEntity order;

    // Many order_products refer to one product
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id", nullable = false)
    private ProductEntity product;

    // Quantity of this product in the order
    @Column(nullable = false)
    private Integer quantity;

    // Snapshot of the unit price at the time of the order
    @Column(nullable = false)
    private Double unitPrice;
}