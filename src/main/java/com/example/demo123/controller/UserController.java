package com.example.demo123.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api")
public class UserController {

    @GetMapping("/user")
    public List<String> getUsers(){
        List<String> users = new ArrayList<>();
        users.add("test1");
       return  users;
    }
}
