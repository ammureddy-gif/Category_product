package com.example.demo.Service;

import java.util.List;

import com.example.demo.repositary.CategoryRespositary;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Category;
import com.example.demo.repositary.CategoryRespositary;

@Service
public class CategortService{

    private final CategoryRespositary categoryRepository;

public CategortService(CategoryRespositary categoryRepository) {
    this.categoryRepository = categoryRepository;
}

// CREATE
public Category create(Category category) {
    return categoryRepository.save(category);
}

// READ ALL
public List<Category> findAll() {
    return categoryRepository.findAll();
}

// UPDATE
public Category updateById(Long id, Category category) {
    Category existing = categoryRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Category not found"));

    existing.setName(category.getName());
    existing.setDescription(category.getDescription());

    return categoryRepository.save(existing);
}

// DELETE
public void deleteById(Long id) {
    categoryRepository.deleteById(id);
}
}