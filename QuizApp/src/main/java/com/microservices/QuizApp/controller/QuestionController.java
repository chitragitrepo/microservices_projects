package com.microservices.QuizApp.controller;

import com.microservices.QuizApp.model.Question;
import com.microservices.QuizApp.service.QuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("question")
public class QuestionController {

    @Autowired
    private QuestionService questionService;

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
    @GetMapping("allQuestion")
    public List<Question> getQuestion(){
        return questionService.getAllQuestions();
    }

    @GetMapping("allQue")
    public ResponseEntity<List<Question>> getQuestions(){
        return new ResponseEntity<>(questionService.getAllQuestions(), HttpStatus.OK);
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
}
