package com.assessment.javaapi.service;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.stereotype.Service;

import com.assessment.javaapi.dto.CreateUserRequest;
import com.assessment.javaapi.dto.UpdateUserRequest;
import com.assessment.javaapi.exception.ResourceNotFoundException;
import com.assessment.javaapi.model.User;

@Service
public class UserService {
    private final Map<Long, User> users = new ConcurrentHashMap<>();
    private final AtomicLong nextId = new AtomicLong(1);

    public UserService() {
        create(new CreateUserRequest("Avery", "Johnson", "avery.johnson@example.com"));
        create(new CreateUserRequest("Mina", "Santos", "mina.santos@example.com"));
        create(new CreateUserRequest("Leo", "Garcia", "leo.garcia@example.com"));
    }

    public List<User> findAll() {
        return users.values().stream()
                .sorted(Comparator.comparing(User::getId))
                .map(this::copy)
                .toList();
    }

    public User findById(Long id) {
        return copy(getExistingUser(id));
    }

    public User create(CreateUserRequest request) {
        Long id = nextId.getAndIncrement();
        User user = new User(id, request.firstName(), request.lastName(), request.email());
        users.put(id, user);
        return copy(user);
    }

    public User update(Long id, UpdateUserRequest request) {
        User user = getExistingUser(id);
        user.setFirstName(request.firstName());
        user.setLastName(request.lastName());
        user.setEmail(request.email());
        return copy(user);
    }

    public boolean exists(Long id) {
        return users.containsKey(id);
    }

    private User getExistingUser(Long id) {
        User user = users.get(id);
        if (user == null) {
            throw new ResourceNotFoundException("User with id " + id + " was not found");
        }
        return user;
    }

    private User copy(User user) {
        return new User(user.getId(), user.getFirstName(), user.getLastName(), user.getEmail());
    }
}
