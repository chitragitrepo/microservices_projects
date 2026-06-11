package com.nobitha.Quiz_Micro_Service.controller;


import com.nobitha.Quiz_Micro_Service.model.QuestionWrapper;
import com.nobitha.Quiz_Micro_Service.model.QuizDto;
import com.nobitha.Quiz_Micro_Service.model.Response;
import com.nobitha.Quiz_Micro_Service.service.QuizService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("quiz")
public class QuizController {

    @Autowired
    QuizService quizService;

    @PostMapping("create")
    public ResponseEntity<String> createQuiz(@RequestBody QuizDto quizDataTransferObject){
        return quizService.createQuiz(quizDataTransferObject.getCategoryName(), quizDataTransferObject.getNoOfQuestions(),quizDataTransferObject.getTitle());
    }

    @GetMapping("getQuiz/{id}")
    public ResponseEntity<List<QuestionWrapper>> getQuizQuestions(@PathVariable Integer id){
        return quizService.getQuizQuestions(id);
    }

    @PostMapping("submit/{id}")
    public ResponseEntity<Integer> submitQuiz(@PathVariable Integer id, @RequestBody List<Response> responses){
        return quizService.calculateResult(id, responses);
    }


}
