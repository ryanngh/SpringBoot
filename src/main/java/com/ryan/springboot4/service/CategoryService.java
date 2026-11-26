package com.ryan.springboot4.service;

import com.ryan.springboot4.dto.CategoryForm;
import com.ryan.springboot4.entity.Category;
import com.ryan.springboot4.repository.CategoryRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    @Transactional(readOnly = true)
    public Page<Category> search(String keyword, int page, int size) {
        int safePage = Math.max(0, page);
        int safeSize = Math.min(Math.max(1, size), 50);
        Pageable pageable = PageRequest.of(safePage, safeSize, Sort.by(Sort.Direction.DESC, "id"));
        String normalized = keyword != null ? keyword.trim() : null;
        return categoryRepository.searchCategories(normalized, pageable);
    }

    @Transactional(readOnly = true)
    public Category findById(Long id) {
        return categoryRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Category not found with ID: " + id));
    }

    public Category createCategory(CategoryForm form) {
        String name = form.getName().trim();
        if (categoryRepository.existsByNameIgnoreCase(name)) {
            throw new IllegalArgumentException("Category name already exists.");
        }

        Category category = new Category();
        category.setName(name);
        category.setDescription(form.getDescription() != null ? form.getDescription().trim() : null);
        category.setActive(form.isActive());
        return categoryRepository.save(category);
    }

    public Category updateCategory(Long id, CategoryForm form) {
        Category category = findById(id);
        String name = form.getName().trim();
        if (categoryRepository.existsByNameIgnoreCaseAndIdNot(name, id)) {
            throw new IllegalArgumentException("Category name already exists.");
        }

        category.setName(name);
        category.setDescription(form.getDescription() != null ? form.getDescription().trim() : null);
        category.setActive(form.isActive());
        return categoryRepository.save(category);
    }

    public void deleteCategory(Long id) {
        Category category = findById(id);
        categoryRepository.delete(category);
    }

    @Transactional(readOnly = true)
    public long countAll() {
        return categoryRepository.count();
    }
}
