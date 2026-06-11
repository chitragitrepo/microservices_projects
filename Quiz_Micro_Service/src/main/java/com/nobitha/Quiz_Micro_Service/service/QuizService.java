package com.nobitha.Quiz_Micro_Service.service;


import com.nobitha.Quiz_Micro_Service.feign.QuizInterface;
import com.nobitha.Quiz_Micro_Service.model.QuestionWrapper;
import com.nobitha.Quiz_Micro_Service.model.Quiz;
import com.nobitha.Quiz_Micro_Service.model.Response;
import com.nobitha.Quiz_Micro_Service.repo.QuizDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class QuizService {

    @Autowired
    QuizDao quizRepo;

    //    @Autowired
//    QuestionRepo questionRepo;
    @Autowired
    QuizInterface quizInterface; // the only connection b/w quiz and question MS is this so we r using that QuizInterface class

    public ResponseEntity<String> createQuiz(String category, int noOfQuestions, String title) {

        //System.out.println("Category: " + category + ", NoOfQuestions: " + noOfQuestions);
        // its gives us responsentity so we can use getBody() instead
        List<Integer> questionIdsFromQuestionDb = quizInterface.getQuestionsForQuiz(category, noOfQuestions).getBody();
        System.out.println("Category: " + category + ", NoOfQuestions: " + noOfQuestions);
        Quiz quiz = new Quiz();
        quiz.setTitle(title);
        quiz.setQuestionIds(questionIdsFromQuestionDb);
        quizRepo.save(quiz);


        return new ResponseEntity<>("success", HttpStatus.CREATED);
    }
    // here from we need to send request from quiz_micro_service to question_micro_service
    //for that we need the generate url like  -- http://localhost:8080/question/generate
    // so we may use different instances in production we r not sure about the port number and servername
    // for connecting we will need -- "we need **feign client** "-- this is mostly similar to https request
    // by using this feign client we dont need to hardcode the values it gives us a declarative format to connect to different services
    //"Service Discory"" -- here this will help us to discover the required service we r searching for
    // for example quiz micro service need to discover the Question microService where QuizMS does not know the instances or IP address of the QuestionMS
    // for that we have discovery server called """EUREKA Server """"
    //this helps to get the required server or instances details for the request QuizMS
    // so every Micro Service can search for other required MS by using the "Eureka Client"
    // we need to add these in the pom.xml file

    // we need to create a separate project for these servers and add the eureka and service discovery dependencies

    // we have a concept called RestTemplate we can connect to different services we can hit the url as mentioned above

    //


//        List<Question> questions = questionRepo.findRandomQuestionByCategory(category, noOfQuestions);
//
//        Quiz quiz = new Quiz();
//        quiz.setTitle(title);
//        quiz.setQuestions(questions);
//        quizRepo.save(quiz);



        public ResponseEntity<List<QuestionWrapper>> getQuizQuestions(Integer id) {
            Quiz quiz = quizRepo.findById(id).get();
            List<Integer> questionIds = quiz.getQuestionIds();
            ResponseEntity<List<QuestionWrapper>> questions = quizInterface.getQuestionsFromQuizId(questionIds);
            return questions;

        }



    // here getting the quiz from the database where new tables are created
////        List<Question> questionsFromDB = quiz.get().getQuestions();// here we r getting the questions that random 5 questions from the quiz table
//          List<QuestionWrapper> questionForUsers = new ArrayList<>(); // creating a new arraylist to store the above questions in the DB
//        for (Question q : questionsFromDB){
//            QuestionWrapper qw = new QuestionWrapper(q.getId(), q.getQuestion_title(), q.getOption1(), q.getOption2(), q.getOption3(), q.getOption4());
//            questionForUsers.add(qw);
//        }
    // here I'm getting the question from the DB(questionFrom DB and then setting it to the new QuestionWrapper object and adding it to
    // question for User list;


    // once the user submit the response we need to calculate the score my checking the answers
    // here this method does that

    public ResponseEntity<Integer> calculateResult(Integer id, List<Response> responses) {
        ResponseEntity<Integer> score = quizInterface.getScore(responses);
        System.out.println("Score response: " + score);
        return score;
    }
}



//
////        Quiz quiz = quizRepo.findById(id).get();// here we get the quiz by ID
////        List<Question> questions = quiz.getQuestions();// getting all the questions from the quiz
//        int right=0; // no of right answers
////        int i=0; // for iterarting the loop
////
////        for (Response response : responses){
////            if(response.getResponse().equals(questions.get(i).getRight_answer()))
////                right++;
////
////            i++;
////        }


