package com.example.ecomerce.core.domain.product;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class ProductRequest {
    private Long id;
    private String name;
    private Double price;
    private String description;
    private Long categoryId;
}
