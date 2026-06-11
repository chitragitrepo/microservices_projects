package com.microservices.QuizApp.service;

import com.microservices.QuizApp.model.Question;
import com.microservices.QuizApp.repo.QuestionRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.ArrayList;
import java.util.List;

@Service
public class QuestionService {

    @Autowired
    QuestionRepo questionRepo;

    public List<Question> getAllQuestions() {
        return questionRepo.findAll();
    }

    public ResponseEntity<List<Question>> getAllQuestionsResponseEntity() {
        try {
            return new ResponseEntity<>(questionRepo.findAll(), HttpStatus.OK);
        }catch (Exception e ){
            e.printStackTrace();
        }
        return new ResponseEntity<>(new ArrayList<>(), HttpStatus.BAD_REQUEST);
    }

    public List<Question> getQuestionsByCategory(String category) {
        return  questionRepo.findByCategory(category);
    }

    public ResponseEntity<List<Question>> getQuestionsByCategoryResponseEntity(String category) {
        try {
            return new ResponseEntity<>(questionRepo.findByCategory(category), HttpStatus.FOUND);
        }catch (Exception e){
            e.printStackTrace();
        }
        return new ResponseEntity<>(new ArrayList<>(), HttpStatus.BAD_REQUEST);
    }


    public String addQuestion(Question question){
        questionRepo.save(question);
        return "success";
    }

    public ResponseEntity<String> addQuestionResponseEntity(Question question) {

        questionRepo.save(question);
        return new ResponseEntity<>("Success", HttpStatus.CREATED);
    }

    public void deleteQuestionById(int id) {
        questionRepo.deleteById(id);
    }


    public void updateQuestionById(Question question) {
        questionRepo.save(question);
    }

    public Question getQuestionById(int id) {
        return questionRepo.findById(id).orElse(new Question());
    }



}
