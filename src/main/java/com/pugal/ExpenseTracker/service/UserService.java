package com.pugal.ExpenseTracker.service;

import com.pugal.ExpenseTracker.model.User;
import com.pugal.ExpenseTracker.repo.UserRepo;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
public class UserService {

    @Autowired
    private UserRepo repo;

    public void addOrUpdateUser(User user) {
        repo.save(user);
        System.out.println("service method called");
    }

    public User getUser(int id) {
        return repo.findById(id).orElse(null);
    }

    public List<User> getUsers() {
        return repo.findAll();
    }

    public void deleteUser(int id) {
        repo.deleteById(id);
    }
}
