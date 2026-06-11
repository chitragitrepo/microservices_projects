package com.security.Spring_Security_Project.dao;

import com.security.Spring_Security_Project.model.Student;
import com.security.Spring_Security_Project.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

//dao -- data access object is ntg but repo layer
@Repository
public interface UserDetailsRepo extends JpaRepository<User, Integer> {

    User findByUsername(String username);

}
