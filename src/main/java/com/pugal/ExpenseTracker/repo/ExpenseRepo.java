package com.pugal.ExpenseTracker.repo;

import com.pugal.ExpenseTracker.model.Expense;
import com.pugal.ExpenseTracker.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ExpenseRepo extends JpaRepository<Expense, Integer> {

public List<Expense> findByUser(User user);
}
