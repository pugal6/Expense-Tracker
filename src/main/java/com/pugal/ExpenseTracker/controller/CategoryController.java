package com.pugal.ExpenseTracker.controller;

import com.pugal.ExpenseTracker.model.Category;
import com.pugal.ExpenseTracker.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class CategoryController {
    @Autowired
    private CategoryService service;

    @GetMapping("/categories")
    public ResponseEntity<List<Category>> getCategories() {
        List<Category> categories = service.getCategories();
        if(categories.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(categories, HttpStatus.OK);
    }

    @GetMapping("/categories/{id}")
    public ResponseEntity<Category> getCategory(@PathVariable int id) {
        Category category = service.getCategory(id);
        if(category != null) {
            return new ResponseEntity<>(category, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @PostMapping("/categories")
    public ResponseEntity<String> addCategory(@RequestBody Category category) {
        service.addOrUpdateCategory(category);
        System.out.println("cat controller post called");
        return new ResponseEntity<>("Category saved", HttpStatus.OK);
    }

    @PutMapping("/categories/{id}")
    public ResponseEntity<String> updateCategory(@PathVariable int id, @RequestBody Category category) {
        Category cat = service.getCategory(id);
        if(cat != null) {
            category.setId(id);
            service.addOrUpdateCategory(category);
            return new ResponseEntity<>("Category updated", HttpStatus.OK);
        }
        return new ResponseEntity<>("Category not found", HttpStatus.NOT_FOUND);
    }

    @DeleteMapping("/categories/{id}")
    public ResponseEntity<String> deleteCategory(@PathVariable int id) {
        Category category = service.getCategory(id);
        if(category != null) {
            service.deleteCategory(category);
            return new ResponseEntity<>("Deleted category no:  " + id, HttpStatus.OK);
        }
        return new ResponseEntity<>("Category not found", HttpStatus.NOT_FOUND);
    }
}
