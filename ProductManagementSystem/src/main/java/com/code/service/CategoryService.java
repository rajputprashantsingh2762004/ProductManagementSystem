package com.code.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.code.dto.CategoryDTO;
import com.code.entity.Category;
import com.code.entity.Product;
import com.code.exception.CategoryAlreadyExistsException;
import com.code.repository.CategoryRepository;

@Service
public class CategoryService {

	@Autowired
	private ProductService productService;
	
    @Autowired
    private CategoryRepository categoryRepository;

    // SAVE CATEGORY
    public void saveCategory(CategoryDTO dto) {

        Category existingCategory =
                categoryRepository.findByName(dto.getName());

        if(existingCategory != null) {

            throw new CategoryAlreadyExistsException(
                    "Category already exists");
        }

        Category category = new Category();

        category.setName(dto.getName());
        category.setDescription(dto.getDescription());

        categoryRepository.save(category);
    }

    // GET ALL
    public List<Category> getAllCategories() {

        return categoryRepository.findAll();
    }

    // GET BY ID
    public Category getCategoryById(Long id) {

        return categoryRepository.findById(id)
                .orElse(null);
    }

    // UPDATE
    public void updateCategory(Category category) {

        categoryRepository.save(category);
    }

    @Transactional
    public void deleteCategory(Long id) {

        Category category =
                categoryRepository
                        .findById(id)
                        .orElse(null);

        if(category == null) {
            return;
        }

        // DELETE ALL PRODUCTS
        for(Product product : category.getProducts()) {

            productService.deleteProduct(
                    product.getId());
        }

        // DELETE CATEGORY
        categoryRepository.delete(category);
    }
}