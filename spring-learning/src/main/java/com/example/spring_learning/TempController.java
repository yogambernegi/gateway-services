package com.example.spring_learning;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
public class TempController {
    
    @GetMapping("/heko9")
    public String heko(){
        log.info("jkjkjjkv");
        return "567";
    }
}
