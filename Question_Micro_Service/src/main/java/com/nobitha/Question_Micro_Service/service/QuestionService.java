package com.nobitha.Question_Micro_Service.service;


import com.nobitha.Question_Micro_Service.model.Question;
import com.nobitha.Question_Micro_Service.model.QuestionWrapper;
import com.nobitha.Question_Micro_Service.model.Response;
import com.nobitha.Question_Micro_Service.repo.QuestionRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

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


    public ResponseEntity<List<Integer>> getQuestionsForQuiz(String categoryName, Integer noOfQuestions) {

        List<Integer> questions = questionRepo.findRandomQuestionByCategory(categoryName, noOfQuestions);
        return new ResponseEntity<>(questions, HttpStatus.CREATED);
    }

    public ResponseEntity<List<QuestionWrapper>> getQuestionsFromQuizId(List<Integer> questionIds) {
// first we need to get the id from that id we need to get the question from DB

        List<QuestionWrapper> questionWrappers = new ArrayList<>();
        List<Question> questions = new ArrayList<>();// do add the question or to get the question then we will add these question to questionwrappers

        //iterating the questionIDs
        for(Integer id : questionIds){
            questions.add(questionRepo.findById(id).get());// we are adding the whole questions like id, right_answer, options, everything to the questions list

        }
        // now we will iterarte the the question that we got from DB by id
        for(Question question: questions){
            QuestionWrapper wrapper = new QuestionWrapper();
            wrapper.setId(question.getId());
            wrapper.setQuestion_title(question.getQuestion_title());
            wrapper.setOption1(question.getOption1());
            wrapper.setOption2(question.getOption2());
            wrapper.setOption3(question.getOption3());
            wrapper.setOption4(question.getOption4());
            questionWrappers.add(wrapper);
        }
        return new ResponseEntity<>(questionWrappers, HttpStatus.OK);
    }

    public ResponseEntity<Integer> getScore(List<Response> responses) {
        

        int rightAnswer=0;
        for(Response response : responses) {
            Question question = questionRepo.findById(response.getId()).get();
            if(response.getResponse().equals(question.getRight_answer())){
                rightAnswer++;
            }
        }
        return new ResponseEntity<>(rightAnswer, HttpStatus.OK);
    }
}
