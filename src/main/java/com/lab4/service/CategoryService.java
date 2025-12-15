package com.lab4.service;

import com.lab4.entity.Category;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class CategoryService {

    public List<Category> getAllCategories() {
        List<Category> categories = new ArrayList<>();
        categories.add(new Category(1L, "Tecnología", "Artículos electrónicos y gadgets"));
        categories.add(new Category(2L, "Hogar", "Muebles y decoración"));
        categories.add(new Category(3L, "Deportes", "Equipamiento deportivo"));

        return categories;
    }
}