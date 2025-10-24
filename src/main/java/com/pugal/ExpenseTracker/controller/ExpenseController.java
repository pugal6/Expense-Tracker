package com.pugal.ExpenseTracker.controller;

import com.pugal.ExpenseTracker.model.Expense;
import com.pugal.ExpenseTracker.service.ExpenseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ExpenseController {

    @Autowired
    private ExpenseService service;

    @GetMapping("/expenses/{id}")
    public ResponseEntity<Expense> getExpense(@PathVariable int id) {
         Expense expense = service.getExpense(id);
         if(expense != null) {
             return new ResponseEntity<>(expense, HttpStatus.OK);
         }
         return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @GetMapping("/expenses")
    public ResponseEntity<List<Expense>> getExpenses() {
        List<Expense> expenses = service.getExpenses();
        if(expenses.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(expenses, HttpStatus.OK);
    }

    @PostMapping("/expenses")
    public ResponseEntity<Expense> addExpense(@RequestBody Expense expense) {
        service.addOrUpdateExpense(expense);
        return new ResponseEntity<>(expense, HttpStatus.OK);
    }

    @PutMapping("/expenses/{id}")
    public ResponseEntity<String> updateExpense(@PathVariable int id, @RequestBody Expense expense) {
        Expense e = service.getExpense(id);
        if(e != null) {
            expense.setId(id);
            service.addOrUpdateExpense(expense);
            return new ResponseEntity<>("Expense details updated", HttpStatus.OK);
        }
        return new ResponseEntity<>("Expense not found", HttpStatus.NOT_FOUND);
    }

    @DeleteMapping("/expenses/{id}")
    public ResponseEntity<String> deleteExpense(@PathVariable int id) {
        Expense expense = service.getExpense(id);
        if(expense != null) {
            service.deleteExpense(id);
            return new ResponseEntity<>("Deleted expense: " + id, HttpStatus.OK);
        }
        return new ResponseEntity<>("Expense not found", HttpStatus.NOT_FOUND);
    }


}
