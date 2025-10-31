package com.example.product_service.repository;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;

import com.example.product_service.model.Product;

public class ProductCustomRepoImpl implements ProductCustomRepo{

    @Autowired
    private MongoTemplate mongoTemplate;

    public List<Product> getPriceGreaterThan(double price) {
        Query query= new Query();
        query.addCriteria(Criteria.where("price").gt(price));
        return mongoTemplate.find(query,Product.class);
    }
}
