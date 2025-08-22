package com.ravibanik.JournalApp.service;

import com.ravibanik.JournalApp.entity.User;
import com.ravibanik.JournalApp.repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

@Component
public class UserDetailsServiceImplementation implements UserDetailsService {

    @Autowired
    private UserRepo userRepo;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User byusername = userRepo.findByUserName(username);

        if(byusername == null){
            throw new UsernameNotFoundException("User not found for username: " + username);
        }

        return new UserDetailsImpl(byusername);   //returning the user details and passing the user object for getting password and username in myUserDetails class
    }
}