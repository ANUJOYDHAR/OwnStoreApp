package com.example.demo.dtos;

import lombok.*;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class OrderProductDto {

    private String customerName;
    private String customerEmail;

    // List of products included in the order
    private List<OrderItemDto> items;

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    @Builder
    public static class OrderItemDto {
        private Long productId;
        private Integer quantity;
    }
}
