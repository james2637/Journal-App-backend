package com.ravibanik.JournalApp.controller;

import com.ravibanik.JournalApp.entity.User;
import com.ravibanik.JournalApp.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    UserService userService;

    @GetMapping("/getAllUser")
    public ResponseEntity<List<User>> getAllUser(){
       List<User> all = userService.getAll();
       if(all.isEmpty()){
           return new ResponseEntity<>(HttpStatus.NO_CONTENT);
       }

       return new ResponseEntity<>(all,HttpStatus.OK);
    }

    @PostMapping("/CreateAdmin")
    public ResponseEntity<?> createAdmin(@RequestBody User user){
        try {
            userService.setAdmin(user);
            return new ResponseEntity<>(HttpStatus.CREATED);
        }catch (Exception e){
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

}
