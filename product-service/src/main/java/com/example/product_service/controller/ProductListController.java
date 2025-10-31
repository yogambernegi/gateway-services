package com.example.product_service.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
// import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
// import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.product_service.model.Product;
import com.example.product_service.service.ProductService;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
// @RequestMapping("/api/productslist")
public class ProductListController {
    @Autowired
    ProductService service;

    @GetMapping("/api/productslist")
    public List<Product> getProductsList() {
        return service.getListOfAllProducts();
    }

    @GetMapping("/api/pricegreaterthan/{price}")
    public List<Product> getPriceGreaterThan(@PathVariable double price) {
        return service.getPriceGreaterThan(price);
    }

    @PostMapping("/api/product/save")
    public ResponseEntity<Product> saveProduct(@RequestBody Product Product) {
        Product savedProduct = service.saveProduct(Product);
        return new ResponseEntity<>(savedProduct, HttpStatus.CREATED);
    }

    @PutMapping("/api/product/addusertoproduct/{userId}/{productId}")
    public ResponseEntity<Product> addProduct(@PathVariable String userId, @PathVariable String productId) {
        System.out.println("bbbbbbbbbb"+userId+productId);
        Product savedUser = service.addUserToProduct(userId,productId);
        return new ResponseEntity<>(savedUser, HttpStatus.ACCEPTED);
    }
}
