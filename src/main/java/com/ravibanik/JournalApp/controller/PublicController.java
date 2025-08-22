package com.ravibanik.JournalApp.controller;

import com.mongodb.DuplicateKeyException;
import com.ravibanik.JournalApp.entity.User;
import com.ravibanik.JournalApp.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/journal-app")
public class PublicController {

    @Autowired
    private UserService userService;

    @GetMapping("/health-check")
    public String healthCheck(){
        return "Ok";
    }

    @PostMapping("/CreateUser")
    public String setUser(@RequestBody User user){
        try {
            userService.set(user);
            return "User created successfully";
        }catch (Exception e){
            return "Error creating user  " + e.getMessage();
        }
    }
}
