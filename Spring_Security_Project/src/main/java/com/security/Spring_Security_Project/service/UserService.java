package com.security.Spring_Security_Project.service;

import com.security.Spring_Security_Project.dao.UserDetailsRepo;
import com.security.Spring_Security_Project.model.User;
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
//https://www.browserling.com/tools/bcrypt