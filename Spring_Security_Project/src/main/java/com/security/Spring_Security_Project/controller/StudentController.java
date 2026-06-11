package com.security.Spring_Security_Project.controller;

import com.security.Spring_Security_Project.model.Student;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@RestController
public class StudentController {

    List<Student> students = new ArrayList<>(Arrays.asList(
            new Student(1, "Doremon", "Java"),
            new Student(2, "Nobitha", "Python")
    ));


    @GetMapping("csrf-token")
    public CsrfToken getCsrfToken(HttpServletRequest request){
        return (CsrfToken) request.getAttribute("_csrf");
    }

    @GetMapping("students")
    public List<Student> getAllStudents(){
       return students;
    }

    @PostMapping("students")
    public void addStudent(@RequestBody Student student){
        students.add(student);
        System.out.println("new student got added!!");// here we will get an error 401
        // becoz we did not set the CSRF token value so
        // we can create a method for getting the CSRF token
    }
}

// basically this csrf token or this will restricts other web sites to access our data
// so for example If we open a banking website and did some work its is still open and logged in
// and after that if we open some site which is malicious so it will get the banking details from the
// website which is opened in other page soo
// to restrict this we can add a value in the application.propety file
//server.servlet.session.cookie.same-site=strict
// this session cookie will not be sent in requests from other domains, protecting against certain
// types of cross-site attacks but possibly affecting some functionality

// this is also called as Cross-site attacks

//JWT -- Json Web Tokens  these changes are also done in this SpringSecurityProject onlyy
