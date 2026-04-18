package com.mvc_unit_test.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.mvc_unit_test.entity.User;
import com.mvc_unit_test.repository.UserRepository;

@Service
public class UserService {

    private final UserRepository repository;

    public UserService(UserRepository repository) {
        this.repository = repository;
    }

    public String getUserName(int id) {
        return repository.findById(id)
                .map(User::getName)
                .orElse("Unknown User");
    }

    public User createUser(User user) {
        return repository.save(user);
    }

    public Optional<User> updateUser(int id, User user) {
        return repository.findById(id)
                .map(existing -> {
                    existing.setName(user.getName());
                    return repository.save(existing);
                });
    }

    public boolean deleteUser(int id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return true;
        }
        return false;
    }

    public List<User> findAllUsers() {
        return repository.findAll();
    }
}
