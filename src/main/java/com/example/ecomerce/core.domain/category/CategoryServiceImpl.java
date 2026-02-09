package com.example.ecomerce.core.domain.category;


import com.example.ecomerce.core.domain.exception.EntityAlreadyExistsException;
import com.example.ecomerce.core.domain.exception.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;

    @Override
    public Category createCategory(CategoryRequest categoryRequest) {

        CategoryEntity categoryEntity = CategoryMapper.mapToEntity(categoryRequest);

        if(categoryRepository.existsByName(categoryEntity.getName())){
            throw new EntityAlreadyExistsException("Category" , "name" , categoryEntity.getName());
        }

        categoryEntity = categoryRepository.save(categoryEntity);

        return CategoryMapper.mapToDto(categoryEntity);
    }

    @Override
    public Category updateCategory(CategoryRequest categoryRequest, Long id) {

        CategoryEntity categoryEntity = CategoryMapper.mapToEntity(categoryRequest);

        if(!categoryRepository.existsById(id)){
            throw new EntityNotFoundException("Category", "ID", id);
        }

        categoryEntity = categoryRepository.save(categoryEntity);

        return CategoryMapper.mapToDto(categoryEntity);

    }

    @Override
    public void deleteCategory(Long id) {
        categoryRepository.deleteById(id);
    }
}
