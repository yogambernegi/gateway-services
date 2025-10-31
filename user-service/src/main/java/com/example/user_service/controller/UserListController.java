package com.example.user_service.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
// import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.user_service.model.User;
import com.example.user_service.service.UserService;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
// @RequestMapping("/api/userslist")
public class UserListController {
    @Autowired
    UserService service;

    @GetMapping("/api/userslist")
    public List<User> getUsersList() {
        return service.getListOfAllUsers();
    }

    @GetMapping("/api/usersEmail/{email}")
    public List<User> getEmailsStartingFrom(@PathVariable String email) {
        return service.getEmailsStartingFrom(email);
    }

    @PostMapping("/api/user/save")
    public ResponseEntity<User> saveUser(@RequestBody User user) {
        User savedUser = service.saveUser(user);
        return new ResponseEntity<>(savedUser, HttpStatus.CREATED);
    }

    @PatchMapping("/api/user/addproduct/{userId}/{productId}")
    public ResponseEntity<User> addProduct(@PathVariable String userId, @PathVariable String productId) {
        User savedUser = service.addProduct(userId,productId);
        return new ResponseEntity<>(savedUser, HttpStatus.ACCEPTED);
    }
}
