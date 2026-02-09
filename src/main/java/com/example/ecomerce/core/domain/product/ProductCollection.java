package com.example.ecomerce.core.domain.product;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Builder
public class ProductCollection {
    private List<Product> products;
    private long totalCount;
}
