package com.example.ecomerce.core.domain.product;

import com.example.ecomerce.core.domain.category.CategoryEntity;
import com.example.ecomerce.core.domain.category.CategoryRepository;
import com.example.ecomerce.core.domain.exception.EntityAlreadyExistsException;
import com.example.ecomerce.core.domain.exception.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {


    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private final ProductSpecification productSpecification;

    @Override
    public Product createProduct(ProductRequest productRequest) {

        if(productRepository.existsByName(productRequest.getName())){
            throw new EntityAlreadyExistsException("Product" , "name" , productRequest.getName());
        }
        CategoryEntity categoryEntity = categoryRepository.findById(productRequest.getCategoryId())
                .orElseThrow(() -> new EntityNotFoundException("Category", "ID",productRequest.getCategoryId()));

        ProductEntity productEntity = ProductEntity.builder()
                .name(productRequest.getName())
                .description(productRequest.getDescription())
                .price(productRequest.getPrice())
                .category(categoryEntity)
                .build();

        ProductEntity productEntitySaved = productRepository.save(productEntity);

        return ProductMapper.mapToModel(productEntitySaved);


    }

    @Override
    public Product updateProduct(ProductRequest productRequest, Long productId) {
        if (!productRepository.existsById(productId)) {
            throw new EntityNotFoundException("Product","ID" ,productId);
        }
        CategoryEntity categoryEntity = categoryRepository.findById(productRequest.getCategoryId())
                .orElseThrow(() -> new EntityNotFoundException("Category", "ID",productRequest.getCategoryId()));
        ProductEntity productEntity = ProductEntity.builder()
                .name(productRequest.getName())
                .description(productRequest.getDescription())
                .price(productRequest.getPrice())
                .category(categoryEntity)
                .build();

        ProductEntity productEntitySaved = productRepository.save(productEntity);

        return ProductMapper.mapToModel(productEntitySaved);
    }

    @Override
    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }

    @Override
    public ProductCollection getProducts(ProductQuery productQuery) {
        Specification<ProductEntity> productEntitySpecification = productSpecification.getProducts(productQuery);
        Pageable pageable = PageRequest.of(productQuery.getOffset(), productQuery.getLimit());
        Page<ProductEntity> page =  productRepository.findAll(productEntitySpecification, pageable);

        long count = page.getTotalElements();

        List<Product> products = page.getContent()
                .stream()
                .map(ProductMapper::mapToModel) // or your mapping method
                .toList();

        return ProductCollection.builder()
                .products(products)
                .totalCount(count)
                .build();

    }

}
