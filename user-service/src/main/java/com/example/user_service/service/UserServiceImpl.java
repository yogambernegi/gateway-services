package com.example.user_service.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.example.user_service.model.User;
import com.example.user_service.repository.UserRepository;

@Service
public class UserServiceImpl implements UserService {
    
    @Autowired
    UserRepository repository;

    @Autowired
        RestTemplate restTemplate ;

    public List<User> getListOfAllUsers() {
        return repository.findAll();
    }

    public List<User> getEmailsStartingFrom(String email) {
        return repository.getEmailsStartingFrom(email);
    }

    public User saveUser(User user) {
        return repository.save(user);
    }

    @Override
    public User addProduct(String userId, String productId) {
        Optional<User> user = repository.findById(userId);
        if(user.isPresent()) {
            User existingUser = user.get();
            List<String> products = existingUser.getProductList();
            products.add(productId);
            existingUser.setProductList(products);
            System.out.println("zzzzzzzzz"+existingUser.getProductList());
            productServiceAddUserToProduct(userId, productId);

            return repository.save(existingUser);
        }
        else
        {
            throw new RuntimeException("Product not found");
        }
    }

    public void productServiceAddUserToProduct(String userId, String productId) {
        // String url = "http://localhost:8081/api/product/addusertoproduct/" + userId + "/" + productId;
        
        // HttpHeaders headers = new HttpHeaders();
        // headers.setContentType(MediaType.APPLICATION_JSON);
        
        // HttpEntity<String> requestEntity = new HttpEntity<>(null, headers);
        // System.out.println("comessssssssssssss");

        // restTemplate.exchange(url, HttpMethod.PATCH, requestEntity, Void.class);
        String url = "http://product-service/api/product/addusertoproduct/{userId}/{productId}";
        System.out.println("xxxxxxxxxxxxxx"+url);
        restTemplate.put(url, null, userId, productId);
    }
    
}
