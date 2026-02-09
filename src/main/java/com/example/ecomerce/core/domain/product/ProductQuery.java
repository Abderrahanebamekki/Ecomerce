package com.example.ecomerce.core.domain.product;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class ProductQuery {

    private String name;
    private String categoryName;
    private Double minPrice;
    private Double maxPrice;
    private int offset;
    private int limit;


}
