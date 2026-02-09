package com.example.ecomerce.core.domain.category;

public interface CategoryService {

    Category createCategory(CategoryRequest category);
    Category updateCategory(CategoryRequest category , Long id);
    void deleteCategory(Long id);

}
