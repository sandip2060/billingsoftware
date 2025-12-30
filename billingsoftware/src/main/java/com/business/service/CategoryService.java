package com.business.service;

import com.business.billingsoftware.io.CategoryRequest;
import com.business.billingsoftware.io.CategoryResponse;

public interface CategoryService {
    
    CategoryResponse add(CategoryRequest request);
}
