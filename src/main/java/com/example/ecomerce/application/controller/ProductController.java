package com.example.ecomerce.application.controller;


import com.example.ecomerce.core.domain.product.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequestMapping("/api/v1/products")
public class ProductController {


    @Autowired
    private ProductService productService;

    @PostMapping("/")
    public ResponseEntity<?> createProduct(@RequestBody ProductRequest productRequest){
            Product product = productService.createProduct(productRequest);
            long productId = product.getId();
            URI location = URI.create("/api/v1/products/" + productId);
            return ResponseEntity.created(location).body(product);
    }

    @PutMapping("/{product_id}")
    public ResponseEntity<?> updateProduct(@RequestBody ProductRequest productRequest , @PathVariable Long product_id){
            productService.updateProduct(productRequest , product_id);
            return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{product_id}")
    public ResponseEntity<?> deleteProduct(@PathVariable Long product_id) {
            productService.deleteProduct(product_id);
            return ResponseEntity.noContent().build();
    }


    @GetMapping("/products")
    public ResponseEntity<?> getProducts(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String categoryName,
            @RequestParam(required = false) Double minPrice,
            @RequestParam(required = false) Double maxPrice,
            @RequestParam(defaultValue = "0") int offset,
            @RequestParam(defaultValue = "50") int limit
    ) {

        ProductQuery query = ProductQuery.builder()
                .name(name)
                .categoryName(categoryName)
                .minPrice(minPrice)
                .maxPrice(maxPrice)
                .offset(offset)
                .limit(limit)
                .build();

        ProductCollection products = productService.getProducts(query);
        return ResponseEntity.ok(products);
    }





}
