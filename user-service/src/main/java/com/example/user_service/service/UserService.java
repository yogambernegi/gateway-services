package com.example.user_service.service;

import java.util.List;

import com.example.user_service.model.User;

public interface UserService {
    public List<User> getListOfAllUsers();
    public List<User> getEmailsStartingFrom(String email);
    public User saveUser(User user);
    public User addProduct(String userId, String productId);
}
