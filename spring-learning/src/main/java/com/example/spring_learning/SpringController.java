package com.example.spring_learning;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SpringController {

    @GetMapping("/heko")
    public String heko(){
        return "tb ";
    }
    
}
