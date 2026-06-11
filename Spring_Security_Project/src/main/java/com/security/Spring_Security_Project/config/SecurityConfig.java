package com.security.Spring_Security_Project.config;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cglib.proxy.NoOp;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.provisioning.UserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    // when ever we provide springSecuirty or this spring config class when it is created it will provide a default AuthenticationProvider
    // which will check username and password so we dont want a default one we can create a new bean
    // so basically we need this to build a connect between the databse and application by providing the authentication

    @Autowired
    private UserDetailsService userDetailsService;

    @Autowired
    private JwtFilter jwtFilter;

    // here we are creating a UserDetailsService object but this UserDetailsService is a interface we can't create obj for interface to use or to set the userdetails
    // so we need to create a class that implements the UserDetailsService interface where we can call the repo from that class
    // so I'm creating MyUserDetailsService class in service package
    // so in that UserDetailsService interface we have one method loadUserByUsername
    @Bean
    public AuthenticationProvider authenticationProvider(){

        DaoAuthenticationProvider provider = new DaoAuthenticationProvider(); // to connect to Database here we are using DAOAuthenticationProvider --> it is database access
        provider.setUserDetailsService(userDetailsService);
        //provider.setPasswordEncoder(NoOpPasswordEncoder.getInstance());// no aunthentication or decryting the password
        provider.setPasswordEncoder(new BCryptPasswordEncoder(12));// it will decrypt the password and here r we r giving 12 we can
        // give 10 or any number but it has
        // to match the value which u gave in the encrypt method and also in the website where ur convertin the password
        return provider;

    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

//        http.csrf(customizer -> customizer.disable());
//        http.authorizeHttpRequests(request->request.anyRequest().authenticated());// we are setting the authorization here
//        http.formLogin(Customizer.withDefaults()); gives a form when the url is hit
//        http.httpBasic(Customizer.withDefaults());//authentication type for a http request so we are setting ah basic authentication
//        http.sessionManagement(session->session.sessionCreationPolicy(SessionCreationPolicy.STATELESS));

        // we can also write the above code in single line

        http.csrf(customizer -> customizer.disable())
                .authorizeHttpRequests(request->request
                        .requestMatchers("register", "login")// here this lines we are allowing any type of user to get the register link without the login details
                        .permitAll()
                .anyRequest().authenticated())
                .httpBasic(Customizer.withDefaults())
                .sessionManagement(session->session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);


        return http.build();
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }// we r creating the authenticationManager object to use in the UserController class

//    @Bean
//    public UserDetailsService userDetailsService(){// so here from the UserDetailsService interface we are useing the method and trying add the username and password
//        UserDetails user = User
//                        .withDefaultPasswordEncoder()
//                        .username("doremon")
//                        .password("d@123")
//                        .roles("USER")
//                        .build();
//        UserDetails admin = User
//                        .withDefaultPasswordEncoder()
//                        .username("admin")
//                        .password("a@456")
//                        .roles("ADMIN")
//                        .build();
//
//        return new InMemoryUserDetailsManager(user, admin);
//    }

    // inMemoryUserDetailsManager is a class which implements the UserDetailsManager and that extends USerDetailsService interface
    // so basically in this inMemoryUserDetailsManager class we have constructor for creating the new users so we are that constructor to create users

}




// in this class we are creating our own security thing
// becoz in the StudentController class we have created the csrf token method for getting csrf tocken
// we can add features like that manually in tis class
// we can disable the CSRF by using the customizer object before we used to have csrf.disable but in
// spring 6 customier obj is used

// so here we need to get a different session ID so that the application would be safe

//SessionCreationPolicy.STATELESS: This is one of the policies provided by SessionCreationPolicy.
// It means that:
//The application will not use HTTP sessions.
//Each request must be authenticated independently (typically using something like a JWT token
// or basic authentication).

//No session is created or used, so the application doesn't store any
// user-specific data between requests on the server.

// here in this project we are using a hardcoded values for username and password which is not correct so
// we can write a method which takes the username and password