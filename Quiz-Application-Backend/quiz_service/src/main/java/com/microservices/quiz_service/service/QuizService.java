package com.microservices.quiz_service.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.microservices.quiz_service.feign.QuizInterface;
import com.microservices.quiz_service.model.QuestionWrapper;
import com.microservices.quiz_service.model.Quiz;
import com.microservices.quiz_service.model.Response;
import com.microservices.quiz_service.repository.QuizRepository;

@Service
public class QuizService {

    @Autowired
    QuizRepository quizrepository;

    @Autowired
    QuizInterface quizinterface;

    public ResponseEntity<String> creaQuiz(String category,int numQuestions,String title){
        List<Integer> questions=quizinterface.getQuestionsForQuiz(category, numQuestions).getBody();
        Quiz quiz =new Quiz();
        quiz.setTitle(title);
        quiz.setQuestionIds(questions);
        quizrepository.save(quiz);

        return new ResponseEntity<>("Success...",HttpStatus.CREATED);

    }

    public ResponseEntity<List<QuestionWrapper>> getQuizQuestions(Integer id){
        Quiz quiz = quizrepository.findById(id).get();
        List<Integer> questionIds=quiz.getQuestionIds();
        ResponseEntity<List<QuestionWrapper>> questions=quizinterface.getQuestionFromId(questionIds);

        return questions;
    }

    public ResponseEntity<Integer> calculateResult(Integer id,List<Response> responses){
        ResponseEntity<Integer> Score =quizinterface.getScore(responses);

        return Score;
    }
}
