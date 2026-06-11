package com.nobitha.springbootREST.repo;


import com.nobitha.springbootREST.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

//dao -- data access object is ntg but repo layer
@Repository
public interface UserDetailsRepo extends JpaRepository<User, Integer> {

    User findByUsername(String username);

}
