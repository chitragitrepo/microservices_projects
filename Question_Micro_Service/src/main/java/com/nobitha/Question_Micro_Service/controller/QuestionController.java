package com.nobitha.Question_Micro_Service.controller;


import com.netflix.discovery.converters.Auto;
import com.nobitha.Question_Micro_Service.model.Question;
import com.nobitha.Question_Micro_Service.model.QuestionWrapper;
import com.nobitha.Question_Micro_Service.model.Response;
import com.nobitha.Question_Micro_Service.service.QuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("question")
public class QuestionController {

    @Autowired
    private QuestionService questionService;

    @Autowired
    Environment environment;

    @GetMapping("allQuestions")
    public List<Question> getAllQuestions(){
        return questionService.getAllQuestions();
    }

//ResponseEntity
    @GetMapping("allQuestionsResponseEntity")
    public ResponseEntity<List<Question>> getAllQuestion(){
        return questionService.getAllQuestionsResponseEntity();
    }


    @GetMapping("category/{category}")
    public List<Question> getQuestionsByCategory(@PathVariable  String category){
            return  questionService.getQuestionsByCategory(category);
    }

    //ResponseEntity
    @GetMapping("categoryResponseEntity/{category}")
    public ResponseEntity<List<Question>> getQuestionsByCategories(@PathVariable  String category){
        return questionService.getQuestionsByCategoryResponseEntity(category);

    }

    @PostMapping("addQuestion")
    public String addQuestion(@RequestBody Question question){
        return questionService.addQuestion(question);
    }

    //ResponseEntity
    @PostMapping("addQuestionResponseEntity")
    public ResponseEntity<String> addQuestions(@RequestBody Question question){
        return questionService.addQuestionResponseEntity(question);
    }

    @DeleteMapping("id/{id}")
    public void deleteQuestion(@PathVariable int id){
         questionService.deleteQuestionById(id);
    }


    @PutMapping("updateQuestion/{id}")
    public Question updateQuestion(@PathVariable int id, @RequestBody Question question){
        questionService.updateQuestionById(question);
        return questionService.getQuestionById(id);

    }

    // creating the quizz..

    @GetMapping("generate")
    public ResponseEntity<List<Integer>> getQuestionsForQuiz(@RequestParam String categoryName, @RequestParam Integer noOfQuestions){
        return questionService.getQuestionsForQuiz(categoryName, noOfQuestions);
    }

    // for getting the questions when the quiz is opened
// here above we create dthe quiz and a id will also get created so from that id we will get all the question here in below
    // and there we are only getting the question id not the whole question from DB
    @PostMapping("getQuestions")
    public ResponseEntity<List<QuestionWrapper>> getQuestionsFromQuizId(@RequestBody List<Integer> questionIds){
        System.out.println(environment.getProperty("local.server.port"));
        return questionService.getQuestionsFromQuizId(questionIds);
    }

    // when the user will submit the quiz we need to calculate the score by checking the answers

    @PostMapping("getScore")
    public ResponseEntity<Integer> getScore(@RequestBody List<Response> responses){
        return questionService.getScore(responses);
    }

}

// so the QuizApp project is a monolithic process where we have all the things in the one project
// now in this Question_micro_service project we only work on question related things
// and we connect the Quiz_micro_service now i did not create but we need to create
// so we will build the connection through http from quiz microservice to QuestionMS

// we need to create the or generate the quiz becoz we have question in the questionDB only so
// next get Question from based on the question id
// we need to calculate the score also

// so till now we used to get all Question or by category and post the data or question
// now we will create the quiz by id and title


// so in micro services we can create different instances for one particular service
// so here I created a new instance in another server 8081  by edit configuration
//so now I can run both the instances at a time
// but which instance will get picked up when we get the request?
// so that is handled by microservices we will see
