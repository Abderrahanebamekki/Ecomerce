package com.example.ecomerce.core.domain.product;

import com.example.ecomerce.core.domain.category.Category;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Product {

    private Long id;
    private String name;
    private Double price;
    private String description;
    private Category category;


}
