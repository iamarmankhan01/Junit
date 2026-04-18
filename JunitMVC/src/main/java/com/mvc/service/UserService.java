package com.mvc.service;



import org.springframework.stereotype.Service;

import com.mvc.entity.User;
import com.mvc.repository.UserRepository;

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
}
