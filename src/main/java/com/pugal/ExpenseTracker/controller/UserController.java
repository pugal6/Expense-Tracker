package com.pugal.ExpenseTracker.controller;

import com.pugal.ExpenseTracker.model.Expense;
import com.pugal.ExpenseTracker.model.User;
import com.pugal.ExpenseTracker.service.ExpenseService;
import com.pugal.ExpenseTracker.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class UserController {

    @Autowired
    private UserService service;

    private ExpenseService expense;

    public UserController(ExpenseService expense) {
        this.expense = expense;
    }
    @PostMapping("/users")
    public ResponseEntity<String> addUser(@RequestBody User user) {
        service.addOrUpdateUser(user);
        System.out.println("controller add user called");
        return new ResponseEntity<>("user added", HttpStatus.CREATED);

    }

    @GetMapping("/users/{id}")
    public ResponseEntity<User> getUser(@PathVariable int id) {
        User user = service.getUser(id);
        if(user != null) {
            return new ResponseEntity<>(user, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.CONFLICT);
    }

    @GetMapping("/users")
    public ResponseEntity<List<User>> getUsers() {
        List<User> users = service.getUsers();
        if(users.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(users, HttpStatus.OK);
    }

    @GetMapping("/users/{id}/expenses")
    public ResponseEntity<List<Expense>> getExpenseForOneUser(@PathVariable int id) {
        List<Expense> expenses = expense.getExpenseForOneUser(id);
        if(expenses != null) {
            return new ResponseEntity<>(expenses, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @GetMapping("/users/{id}/expenses/total")
    public ResponseEntity<Integer> getTotalExpenseForOneUser(@PathVariable int id) {
        int total = expense.getTotalExpenseForOneUser(id);
        return new ResponseEntity<>(total, HttpStatus.OK);
    }

    @PutMapping("/users/{id}")
    public ResponseEntity<String> updateUser(@PathVariable int id, @RequestBody User user) {
        User u = service.getUser(id);
        if(u != null) {
            user.setId(id);
            service.addOrUpdateUser(user);
            return new ResponseEntity<>("User updated", HttpStatus.OK);
        }
        return new ResponseEntity<>("User not found", HttpStatus.NOT_FOUND);
    }

    @DeleteMapping("users/{id}")
    public ResponseEntity<String> deleteUser(@PathVariable int id) {
        User user = service.getUser(id);
        if(user != null) {
            service.deleteUser(id);
            return new ResponseEntity<>("Deleted user: " + id, HttpStatus.OK);
        }
        return new ResponseEntity<>("User not found", HttpStatus.NOT_FOUND);
    }
}
