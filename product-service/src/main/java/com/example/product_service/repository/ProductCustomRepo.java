package com.example.product_service.repository;

import java.util.List;

import com.example.product_service.model.Product;

public interface ProductCustomRepo {
    public List<Product> getPriceGreaterThan(double price);
}
