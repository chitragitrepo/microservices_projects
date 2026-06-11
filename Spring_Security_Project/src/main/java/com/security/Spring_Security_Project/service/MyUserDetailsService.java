package com.security.Spring_Security_Project.service;

import com.security.Spring_Security_Project.dao.UserDetailsRepo;
import com.security.Spring_Security_Project.model.User;
import com.security.Spring_Security_Project.model.UserDetailsImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class MyUserDetailsService implements UserDetailsService {

    @Autowired
    private UserDetailsRepo userDetailsRepo;
    // this is class where we have repo details or get values from the database

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        User user = userDetailsRepo.findByUsername(username);
        if(null == user){
            System.out.println("404 user not found");
            throw new UsernameNotFoundException("404");
        }
        return new UserDetailsImpl(user);
    }
}


// here in this class we are calling a repo method findByUsername where we are using the JPARepo
// so we get the user data from repo so we need to wrap that with some other things like expiry of password
// or account lock or etc so we created a class called UerDetailsImpl(we can also give as USerPrinciple)
//this class will implemnt the USerDetails interface which have the above mentioned methods in it
//so we are passing the user data which we got from the database to that class for all validation

//
//
//So here we have one drawback which is we are storing the password as it is in the database which
//is not a good practise so we need to encrypt the password by using Bcrypt method
