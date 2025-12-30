package com.business.billingsoftware.service;

import org.springframework.stereotype.Service;

import com.business.billingsoftware.entity.CategoryEntity;
import com.business.billingsoftware.io.CategoryRequest;
import com.business.billingsoftware.io.CategoryResponse;
import java.util.UUID;
import com.business.billingsoftware.repository.CategoryRepository;




import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService{


    private final CategoryRepository categoryRepository;


    @Override
    public CategoryResponse add(CategoryRequest request) {
        CategoryEntity newCategory = convertToEntity(request);
      newCategory = categoryRepository.save(newCategory);
        return convertToResponse(newCategory);
    }

    private CategoryResponse convertToResponse(CategoryEntity newCategory) {
        return CategoryResponse.builder()
        
        .categoryId(newCategory.getCategoryId())
        .name(newCategory.getName())
        .description(newCategory.getDescription())
        .bgColor(newCategory.getBgColor())
        .imageUrl(newCategory.getImageUrl())
        .createdAt(newCategory.getCreatedAt())
        .updatedAt(newCategory.getUpdatedAt())
        .build();
    }


    private CategoryEntity convertToEntity(CategoryRequest request){
        return CategoryEntity.builder()
        .categoryId(UUID.randomUUID().toString())
        .name(request.getName())
        .description(request.getDescription())
        .bgColor(request.getBgColor())
        .build();
    }
    
}