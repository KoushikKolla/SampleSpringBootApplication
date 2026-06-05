package com.example.SampleApplication.controller;


import com.example.SampleApplication.entity.User;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class SampleController {
    @GetMapping("/hello")
    public String hello() {
        System.out.println("/hello API init");
        return " Hello from SpringBoot";
    }

    @GetMapping("/user")
    public User user(){
        System.out.println("/user API init");
        return new  User("Koushik Kolla","Male");
    }

}
