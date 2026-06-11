package com.nobitha.springbootREST.service;


import com.nobitha.springbootREST.model.User;
import com.nobitha.springbootREST.repo.UserDetailsRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserDetailsRepo repo;
    BCryptPasswordEncoder bCryptPasswordEncoder = new BCryptPasswordEncoder(12);
    public User saveUser(User user){
        user.setPassword(bCryptPasswordEncoder.encode(user.getPassword()));
        System.out.println(user.getPassword() + " new encrypted password...");
        return repo.save(user);
    }
    //BCryptPasswordEncoder bcrypt = new BCryptPasswordEncoder(12);

}

// here we create a objecy of bcryptEncoder which we can use for converting the given password to
// encrypted form
// here 12 in the obj is like we r giving 12 rounds which is default value
// here in this save method we are encrypting the password and storing in the database
// to retrieve the password from the database we should change only single line of code
// i.e. in SecurityConfig class we need to the BcryptEncoder in the
//
// for encrypt the password we used this website
//https://bcrypt.online/#:~:text=Secure%20Password%20Generator.%20Strong%20Random%20Password%20Generator.