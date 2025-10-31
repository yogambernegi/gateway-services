package com.example.user_service.model;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Document(collection = "users")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class User {
    @Id
    private String id;

    private String name;
    private String email;
    private List<String> productList = new ArrayList<>();
    @CreatedDate Date timeStamp;
    //if annotions for getter setter not used 
    // public String getId() {
    //     return id;
    // }
    // public String getName() {
    //     return name;
    // }
    // public String getEmail() {
    //     return email;
    // }
    // public void setId(String id) {
    //     this.id = id;
    // }
    // public void setName(String name) {
    //     this.name = name;
    // }
    // public void setEmail(String email) {
    //     this.email = email;
    // }
}
