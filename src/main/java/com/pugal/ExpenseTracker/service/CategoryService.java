package com.pugal.ExpenseTracker.service;

import com.pugal.ExpenseTracker.model.Category;
import com.pugal.ExpenseTracker.repo.CategoryRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService {
    @Autowired
    private CategoryRepo repo;

    public List<Category> getCategories() {
        return repo.findAll();
    }

    public void addOrUpdateCategory(Category category) {
        repo.save(category);
    }

    public Category getCategory(int id) {
        return repo.findById(id).orElse(null);
    }


    public void deleteCategory(Category category) {
        repo.delete(category);
    }
}
