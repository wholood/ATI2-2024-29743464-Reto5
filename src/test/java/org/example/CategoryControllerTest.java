package org.example;

import org.example.controller.CategoryController;
import org.example.entity.Category;
import org.example.service.CategoryService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CategoryControllerTest {
    int wantedSize = 3;

    @Mock
    CategoryService myTestcategoryService;

    @InjectMocks
    CategoryController myTestcategoryController;

    @Test
    void whenGetAllCategories_shouldCallServiceAndReturnTheCorrectList() {
        try {
            ArrayList<Category> expected = this.generateCategoriesList(wantedSize);
            doReturn(expected).when(myTestcategoryService).getAll();
            ArrayList<Category> result = myTestcategoryController.getAllCategories();

            verify(myTestcategoryService, times(1)).getAll();
            assertEquals(expected.size(), result.size());
            for (int i = 0; i < expected.size(); i++) {
                assertEquals(expected.get(i).getId(), result.get(i).getId());
                assertEquals(expected.get(i).getName(), result.get(i).getName());
                assertEquals(expected.get(i).getDescription(), result.get(i).getDescription());
            }

            System.out.println("Test finalizado con éxito. Expected=" + expected.size() + ", Result=" + result.size());

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private ArrayList<Category> generateCategoriesList(int wantedSize) {
        ArrayList<Category> categories = new ArrayList<>();
        for (int i = 0; i < wantedSize; i++) {
            Category category = new Category((long) i, "Category " + i, "Description " + i);
            categories.add(category);
        }
        return categories;
    }
}