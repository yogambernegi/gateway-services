package com.example.product_service.service;

import java.util.List;

import com.example.product_service.model.Product;

public interface ProductService {
    public List<Product> getListOfAllProducts();
    public List<Product> getPriceGreaterThan(double price);
    public Product saveProduct(Product product);
    public Product addUserToProduct(String userId, String productId);
}
