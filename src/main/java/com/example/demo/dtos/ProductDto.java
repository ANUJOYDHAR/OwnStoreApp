package com.example.demo.dtos;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ProductDto {

    private String name;
    private Double price;
    private Integer quantity;
    private String brand;
    private Long categoryId;
    private String description;
}