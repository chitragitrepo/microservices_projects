package com.nobitha.springbootREST.controller;


import com.nobitha.springbootREST.model.User;
import com.nobitha.springbootREST.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

    @Autowired
    private UserService service;

    @PostMapping("register")
    public User register(@RequestBody User user){
        return service.saveUser(user);
    }
}

// this controller we are using for getting the value from the page and store that data in database
