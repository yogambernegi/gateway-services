package com.example.product_service.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.product_service.model.Product;
import com.example.product_service.repository.ProductRepository;

@Service
public class ProductServiceImpl implements ProductService {
    
    @Autowired
    ProductRepository repository;

    public List<Product> getListOfAllProducts() {
        return repository.findAll();
    }

    public List<Product> getPriceGreaterThan(double price) {
        return repository.getPriceGreaterThan(price);
    }

    public Product saveProduct(Product product) {
        return repository.save(product);
    }

    @Override
    public Product addUserToProduct(String userId, String productId) {
        System.out.println("hereeeeeeeeeeeee");
         Optional<Product> product = repository.findById(productId);
        if(product.isPresent()) {
            Product existingProduct = product.get();
            List<String> users = existingProduct.getUserIdList();
            users.add(userId);
            existingProduct.setUserIdList(users);
            System.out.println("reacheddddddddddd" + existingProduct);

            return repository.save(existingProduct);
        }
        else
        {
            throw new RuntimeException("Product not found");
        }
    }
    
}
