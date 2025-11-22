package org.example.service;
import org.example.entity.Category;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class CategoryService {
    public ArrayList<Category> getAll() {
        return new ArrayList<>();
    }
}
