package com.example.demo.controller;

import com.example.demo.Service.CategortService;
import com.example.demo.entity.Category;
import com.example.demo.entity.Category;
import com.example.demo.Service.CategortService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/api/category")
public class CategoryController {

    private final CategortService categoryService;

    public CategoryController(CategortService categoryService) {
        this.categoryService = categoryService;
    }

    // CREATE
    @PostMapping
    public Category createCategory(@RequestBody Category category) {
        return categoryService.create(category);
    }

    // READ ALL
    @GetMapping
    public List<Category> findAll() {
        return categoryService.findAll();
    }

    // UPDATE
    @PutMapping("/{id}")
    public Category updateById(
            @PathVariable Long id,
            @RequestBody Category category) {
        return categoryService.updateById(id, category);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable Long id) {
        categoryService.deleteById(id);
    }
}