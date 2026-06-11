package com.nobitha.Quiz_Micro_Service.repo;


import com.nobitha.Quiz_Micro_Service.model.Quiz;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface QuizDao extends JpaRepository<Quiz, Integer> {
}
