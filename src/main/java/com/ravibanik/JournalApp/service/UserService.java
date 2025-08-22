package com.ravibanik.JournalApp.service;

import com.ravibanik.JournalApp.entity.User;
import com.ravibanik.JournalApp.repository.UserRepo;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class UserService {

    @Autowired
    public UserRepo userRepository;

    private final PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public void set(User user){
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setRoles(new ArrayList<>(List.of("USER"))); //this is for passing roles as list
        userRepository.save(user);
    }

    public void setAdmin(User user){
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setRoles(new ArrayList<>(List.of("ADMIN"))); //this is for passing roles as list
        userRepository.save(user);
    }

    public List<User> getAll(){
        return userRepository.findAll();
    }

    public User getDetails(String UserName){
        return userRepository.findByUserName(UserName);
    }

    public void delete(String userName){
        User u = userRepository.findByUserName(userName);
        userRepository.deleteByUserName(userName);
    }

    public void update(String userName, User user){
        User u = userRepository.findByUserName(userName);
        u.setPassword(passwordEncoder.encode(user.getPassword()));
        u.setUserName(user.getUserName());
        userRepository.save(u);
    }

//    public User update(ObjectId id, User user){
//        User old = userRepository.findById(id).orElse(null);
//
//        if (old != null){
//            old.setUserName(user.getUserName() != null ? user.getUserName() : old.getUserName());
//            old.setPassword(user.getPassword() != null ? user.getPassword() : old.getPassword());
//        }
//
//        userRepository.save(old);
//        return old;
//    }
}
