package com.nobitha.Quiz_Micro_Service.feign;

import com.nobitha.Quiz_Micro_Service.model.QuestionWrapper;
import com.nobitha.Quiz_Micro_Service.model.Response;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@FeignClient(name = "QUESTION-SERVICE")
public interface QuizInterface {
    @GetMapping("/question/generate")
    ResponseEntity<List<Integer>> getQuestionsForQuiz(@RequestParam String categoryName, @RequestParam Integer noOfQuestions);

    @PostMapping("/question/getQuestions")
    public ResponseEntity<List<QuestionWrapper>> getQuestionsFromQuizId(@RequestBody List<Integer> questionIds);


//    @PostMapping("question/getQuestions")
//    public ResponseEntity<List<QuestionWrapper>> getQuestionsFromId(@RequestBody List<Integer> questionIds);
//
    @PostMapping("/question/getScore")
    ResponseEntity<Integer> getScore(@RequestBody List<Response> responses);
}

// here this interface will connect to the QuestionMicroService and get the required methods
// from questionMS
// I was not able to get the data of question from the question-service becoz I did not have updated the setting for allow multiple instances so
//it was throwing error
//becoz we have 2 instances of question service - 8080, 8081 so