package com.lab4.controller;

import com.lab4.entity.Category;
import com.lab4.service.CategoryService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.doReturn;
import static org.mockito.Mockito.verify;
import static org.mockito.internal.verification.VerificationModeFactory.times;

@ExtendWith(MockitoExtension.class)
class CategoryControllerTest {

    @Mock
    CategoryService categoryService;

    @InjectMocks
    CategoryController categoryController;

    @Test
    void whenGetAllCategories_shouldCallServiceAndReturnTheCorrectList() {
        ArrayList<Category> expectedList = this.getListOfCategories();
        doReturn(expectedList).when(categoryService).getAllCategories();

        List<Category> result = categoryController.getAllCategories();

        verify(categoryService, times(1)).getAllCategories();
        assertEquals(expectedList, result);
        System.out.println("Test completado con éxito");
    }

    private ArrayList<Category> getListOfCategories() {
        ArrayList<Category> categories = new ArrayList<>();
        categories.add(new Category(1L, "Tecnología", "Gadgets"));
        return categories;
    }
}