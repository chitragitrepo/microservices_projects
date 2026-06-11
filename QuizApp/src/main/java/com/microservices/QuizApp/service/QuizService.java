package com.microservices.QuizApp.service;

import com.microservices.QuizApp.model.Question;
import com.microservices.QuizApp.model.QuestionWrapper;
import com.microservices.QuizApp.model.Quiz;
import com.microservices.QuizApp.model.Response;
import com.microservices.QuizApp.repo.QuestionRepo;
import com.microservices.QuizApp.repo.QuizDao;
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

    @Autowired
    QuestionRepo questionRepo;

    public ResponseEntity<String> createQuiz(String category, int noOfQuestions, String title) {

        List<Question> questions = questionRepo.findRandomQuestionByCategory(category, noOfQuestions);

        Quiz quiz = new Quiz();
        quiz.setTitle(title);
        quiz.setQuestions(questions);
        quizRepo.save(quiz);
        return new ResponseEntity<>("success", HttpStatus.CREATED);
    }

    public ResponseEntity<List<QuestionWrapper>> getQuizQuestions(Integer id) {

        Optional<Quiz> quiz = quizRepo.findById(id); // here getting the quiz from the database where new tables are created
        List<Question> questionsFromDB = quiz.get().getQuestions();// here we r getting the questions that random 5 questions from the quiz table
        List<QuestionWrapper> questionForUsers = new ArrayList<>(); // creating a new arraylist to store the above questions in the DB
        for (Question q : questionsFromDB){
            QuestionWrapper qw = new QuestionWrapper(q.getId(), q.getQuestion_title(), q.getOption1(), q.getOption2(), q.getOption3(), q.getOption4());
            questionForUsers.add(qw);
        }
       // here I'm getting the question from the DB(questionFrom DB and then setting it to the new QuestionWrapper object and adding it to
        // question for User list;
        return new ResponseEntity<>(questionForUsers, HttpStatus.OK);
    }

    // once the user submit the response we need to calculate the score my checking the answers
    // here this method does that
    public ResponseEntity<Integer> calculateResult(Integer id, List<Response> responses) {

        Quiz quiz = quizRepo.findById(id).get();// here we get the quiz by ID
        List<Question> questions = quiz.getQuestions();// getting all the questions from the quiz
        int right=0; // no of right answers
        int i=0; // for iterarting the loop

        for (Response response : responses){
            if(response.getResponse().equals(questions.get(i).getRight_answer()))
                right++;

            i++;
        }
        return  new ResponseEntity<>(right, HttpStatus.OK);

    }
}
