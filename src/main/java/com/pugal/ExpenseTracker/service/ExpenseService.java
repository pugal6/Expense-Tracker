package com.pugal.ExpenseTracker.service;

import com.pugal.ExpenseTracker.model.Expense;
import com.pugal.ExpenseTracker.model.User;
import com.pugal.ExpenseTracker.repo.ExpenseRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ExpenseService {

    @Autowired
    private ExpenseRepo repo;

    private UserService userService;

    public ExpenseService(UserService userService) {
        this.userService = userService;
    }

    public Expense getExpense(int id) {
        return repo.findById(id).orElse(null);
    }

    public List<Expense> getExpenses() {
        return repo.findAll();
    }

    public void deleteExpense(int id) {
        repo.deleteById(id);
    }

    public void addOrUpdateExpense(Expense expense) {
        repo.save(expense);
    }

    public List<Expense> getExpenseForOneUser(int id) {
        User user = userService.getUser(id);
        return repo.findByUser(user);
    }

    public int getTotalExpenseForOneUser(int id) {
        User user = userService.getUser(id);
        List<Expense> expenses = repo.findByUser(user);
        int amount = 0;
        for(Expense e : expenses) {
            amount += e.getAmount();
        }
        return amount;
    }
}
