package com.example.spring_ai.controller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    @GetMapping("/hello")
    public String health(){
        String message = "hello from spring AI app";
        System.out.println(message);
        return message;
    }

}
