package com.lab4.controller;

import com.lab4.entity.Category;
import com.lab4.service.CategoryService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
@RequestMapping("/api")
public class CategoryController {

    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @GetMapping("/categories") // La ruta final será: /api/categories
    public List<Category> getAllCategories() {
        return categoryService.getAllCategories();
    }

    @GetMapping("/hello")
    public String sayHello() {
        return "Hola desde Spring Boot refactorizado!";
    }
}