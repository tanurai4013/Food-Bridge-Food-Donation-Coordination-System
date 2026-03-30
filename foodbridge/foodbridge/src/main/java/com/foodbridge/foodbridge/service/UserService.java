package com.foodbridge.foodbridge.service;

import com.foodbridge.foodbridge.entity.User;
import com.foodbridge.foodbridge.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository repository;

    public UserService(UserRepository repository) {
        this.repository = repository;
    }

    public User registerUser(User user) {
        User saved = repository.save(user);
        saved.setPassword(null);
        return saved;

    }

    public List<User> getAllUsers() {
        return repository.findAll();
    }
}