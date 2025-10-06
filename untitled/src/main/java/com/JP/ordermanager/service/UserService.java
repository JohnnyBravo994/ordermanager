package com.JP.ordermanager.service;

import com.JP.ordermanager.entity.User;
import com.JP.ordermanager.repository.UserRepository;
import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import javax.persistence.EntityManager;
import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class UserService {

    @Inject
    private UserRepository userRepository;

    @Inject
    private EntityManager entityManager;

    public User createUser(String name, String email) {
        System.out.println("Creating user: " + name);
        User user = new User(name, email);
        User savedUser = userRepository.save(user);
        // Remove the flush() call since we're not in a transaction
        System.out.println("User created with ID: " + savedUser.getId());
        return savedUser;
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public Optional<User> getUserById(Long id) {
        System.out.println("Looking for user with ID: " + id);
        Optional<User> user = userRepository.findById(id);
        System.out.println("User found: " + user.isPresent());
        return user;
    }

    public User updateUser(Long id, String name, String email) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));
        user.setName(name);
        user.setEmail(email);
        return userRepository.update(user);
    }

    public void deleteUser(Long id) {
        userRepository.delete(id);
    }
}