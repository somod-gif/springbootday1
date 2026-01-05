package com.example.springbootday1;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {
    @GetMapping("/")
    public String Hello(){
        return "Spring Boot + PostgreSQL is working \uD83D\uDE80";
    }
}
