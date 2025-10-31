package com.example.user_service.repository;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;

import com.example.user_service.model.User;

public class UserCustomRepoImpl implements UserCustomRepo{

    @Autowired
    private MongoTemplate mongoTemplate;

    public List<User> getEmailsStartingFrom(String email) {
        Query query= new Query();
        query.addCriteria(Criteria.where("email").regex("^"+email));
        return mongoTemplate.find(query,User.class);
    }
}
