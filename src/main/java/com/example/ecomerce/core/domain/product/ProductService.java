package com.example.ecomerce.core.domain.product;

public interface ProductService {
    Product createProduct(ProductRequest productRequest);
    Product updateProduct(ProductRequest productRequest, Long productId);
    void deleteProduct(Long id);
    ProductCollection getProducts(ProductQuery productQuery);

}

