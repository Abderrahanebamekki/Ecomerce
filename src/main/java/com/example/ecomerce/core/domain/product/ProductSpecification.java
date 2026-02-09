package com.example.ecomerce.core.domain.product;

import com.example.ecomerce.core.domain.category.CategoryEntity;
import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;


@Component
public class ProductSpecification {


    public Specification<ProductEntity> getProducts(ProductQuery productQuery) {
        return (root, query, criteriaBuilder) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (productQuery.getName() != null && !productQuery.getName().isBlank()) {
                predicates.add(criteriaBuilder.like(
                        criteriaBuilder.lower(root.get("name")),
                        "%" + productQuery.getName().toLowerCase() + "%"
                ));
            }

            if (productQuery.getCategoryName() != null && !productQuery.getCategoryName().isBlank()) {
                Join<ProductEntity, CategoryEntity> categoryJoin = root.join("category");
                predicates.add(criteriaBuilder.equal(categoryJoin.get("name"), productQuery.getCategoryName()));
            }

            if (productQuery.getMinPrice() != null) {
                predicates.add(criteriaBuilder.greaterThanOrEqualTo(root.get("price"), productQuery.getMinPrice()));
            }
            if (productQuery.getMaxPrice() != null) {
                predicates.add(criteriaBuilder.lessThanOrEqualTo(root.get("price"), productQuery.getMaxPrice()));
            }

            return criteriaBuilder.and(predicates.toArray(new Predicate[0]));
        };
    }


}
