package com.example.user_service.repository;

import java.util.List;

import com.example.user_service.model.User;

public interface UserCustomRepo {
    public List<User> getEmailsStartingFrom(String email);
}
