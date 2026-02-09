package com.example.ecomerce.core.domain.product;



public class ProductMapper {

    public static ProductEntity mapToEntity(Product product){
        return ProductEntity.builder()
                .id(product.getId())
                .name(product.getName())
                .description(product.getDescription())
                .price(product.getPrice())
                .build();
    }

    public static Product mapToModel(ProductEntity productEntity){
        return Product.builder()
                .id(productEntity.getId())
                .name(productEntity.getName())
                .description(productEntity.getDescription())
                .price(productEntity.getPrice())
                .build();
    }

    public static ProductRequest mapToDTO(ProductEntity productEntity){
        return ProductRequest.builder()
                .name(productEntity.getName())
                .description(productEntity.getDescription())
                .price(productEntity.getPrice())
                .categoryId(productEntity.getCategory().getId())
                .build();
    }

}
