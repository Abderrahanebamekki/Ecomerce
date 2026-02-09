package com.example.ecomerce.application.controller;


import com.example.ecomerce.core.domain.category.Category;
import com.example.ecomerce.core.domain.category.CategoryRequest;
import com.example.ecomerce.core.domain.category.CategoryService;
import com.example.ecomerce.core.domain.product.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequestMapping("/api/v1/categories")
public class CategoryController {


    @Autowired
    private CategoryService categoryService;

    @PostMapping("/")
    public ResponseEntity<?> createCategory(@RequestBody CategoryRequest categoryRequest){
            Category category = categoryService.createCategory(categoryRequest);
            long categoryId = category.getId();
            URI location = URI.create("/api/v1/categories/" + categoryId);
            return ResponseEntity.created(location).body(category);
    }

    @PutMapping("/{category_id}")
    public ResponseEntity<?> updateCategory(@RequestBody CategoryRequest categoryRequest , @PathVariable Long category_id){
            categoryService.updateCategory(categoryRequest , category_id);
            return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{category_id}")
    public ResponseEntity<?> deleteCategory(@PathVariable Long category_id) {
            categoryService.deleteCategory(category_id);
            return ResponseEntity.noContent().build();
    }



}
