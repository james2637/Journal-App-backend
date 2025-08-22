package com.ravibanik.JournalApp.controller;

import com.ravibanik.JournalApp.entity.User;
import com.ravibanik.JournalApp.service.UserService;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    //post mapping is in public to create user

    @GetMapping("/getDetails")
    public User getUserDetails(){
        return userService.getDetails(SecurityContextHolder.getContext().getAuthentication().getName());
    }


    @PutMapping("/update")
    public ResponseEntity<Boolean> updateUser(@RequestBody User user){
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        userService.update(username,user);
        return new ResponseEntity<>(true,HttpStatus.OK );
    }

    @DeleteMapping("/delete")
    public ResponseEntity<?> deleteUser(){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        userService.delete(authentication.getName());
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
