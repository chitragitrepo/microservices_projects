package com.nobitha.Question_Micro_Service.repo;


import com.nobitha.Question_Micro_Service.model.Question;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface QuestionRepo extends JpaRepository<Question, Integer> {

    List<Question> findByCategory(String category);

    @Query(value = "SELECT * FROM question q WHERE q.category=:category ORDER BY RANDOM() LIMIT :noOfQuestions",nativeQuery = true)
    List<Integer> findRandomQuestionByCategory(String category, int noOfQuestions);
}
