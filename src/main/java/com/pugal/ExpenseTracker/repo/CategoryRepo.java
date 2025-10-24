package com.pugal.ExpenseTracker.repo;

import com.pugal.ExpenseTracker.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepo extends JpaRepository<Category,Integer> {

}
