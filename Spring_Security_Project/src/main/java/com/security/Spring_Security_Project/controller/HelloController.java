package com.security.Spring_Security_Project.controller;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {
//JWT - Json Web Token --> changes are slo done in this project
    @GetMapping("hello")
    public String greet(HttpServletRequest request){
        //return "Hello Doremon World!! " + request.getSession().getId();
        return  "Hello Doremon World!!!!";
    }

    @GetMapping("about")
    public String about(HttpServletRequest request){
        return "Doremon App "+ request.getSession().getId();
    }
}

// so here in the Controller when we dont add the security dependency in th pom file
// @GetMapping("/hello") -->this will work when we hit the http://localhost:8080/hello
// but when we add the security dependency we will get a Form page where it will
// ask for login details like username and password it is generated automatically when security dependency added
// so we can give the password from the console or terminal the password will generate when we run the application
//
// in the page which we get or any page or web application will have session ID we can see in inspect -> Network
// so once we login, with the help of session ID we can navigate to different tab or modules in the web page
// like first I have logged in with hello next I want to go to about() page I can do that if did not logout and with the help of session ID I can navigate to diiferent page
// we can get the sessionId by passing the HttpsServletRequest in the method and get in the page
// but should not do that in ur production of a project
// So if dont want a default userName and password the we can create the username and password in application.property file
// even we can get the output from the postman by setting the Authentication or autherization
//basic Auth in that we can set the username and password