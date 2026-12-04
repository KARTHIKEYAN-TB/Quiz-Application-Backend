package com.microservices.question_service.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.microservices.question_service.model.QuestionWrapper;
import com.microservices.question_service.model.Questions;
import com.microservices.question_service.model.Response;
import com.microservices.question_service.repository.QuestionRepository;

@Service
public class QuestionService {

    @Autowired
    QuestionRepository questionrepo;

    public ResponseEntity<List<Questions>> getAllQuestions(){
        try{
            return new ResponseEntity<>(questionrepo.findAll(),HttpStatus.OK);
        }catch(Exception e){
            e.printStackTrace();
        }
        return new ResponseEntity<>(new ArrayList<>(),HttpStatus.BAD_REQUEST);
    }

    public ResponseEntity<List<Questions>> getQuestionsByCategory(String category){
        try{
            return new ResponseEntity<>(questionrepo.findByCategory(category),HttpStatus.OK);
        }catch(Exception e){
            e.printStackTrace();
        }
        return new ResponseEntity<>(new ArrayList<>(),HttpStatus.BAD_REQUEST);
    }

    public ResponseEntity<String> addQuestion(Questions question){
        questionrepo.save(question);
        return new ResponseEntity<>("Success",HttpStatus.CREATED);
    }

    public ResponseEntity<List<Integer>> getQuestionsForQuiz(String category, Integer numQuestions) {
        // TODO Auto-generated method stub
        List<Integer> questions=questionrepo.findRondomQuestionsByCategory(category, numQuestions);
        return new ResponseEntity<>(questions,HttpStatus.OK);
    }

    public ResponseEntity<List<QuestionWrapper>> getQuestionsFromId(List<Integer> questionIds) {
        List<QuestionWrapper> wrapper = new ArrayList<>();
        List<Questions> questions = new ArrayList<>();

        for(Integer id :questionIds){
            questions.add(questionrepo.findById(id).get());
        }

        for(Questions question:questions){
           QuestionWrapper wrapper1=new QuestionWrapper();
           wrapper1.setId(question.getId());
           wrapper1.setQuestionTitle(question.getQuestionTitle());
           wrapper1.setOption1(question.getOption1());
           wrapper1.setOption2(question.getOption2());
           wrapper1.setOption3(question.getOption3());
           wrapper1.setOption4(question.getOption4());
           wrapper.add(wrapper1);
        }
        return new ResponseEntity<>(wrapper,HttpStatus.FOUND);
    }

    public ResponseEntity<Integer> getScore(List<Response> response) {
        // TODO Auto-generated method stub
       int right=0;
       for(Response responses : response){
        Questions question =questionrepo.findById(responses.getId()).get();
        if(responses.getResponse().equals(question.getAnswer())){
            right++;
        }
       
       }
        return new ResponseEntity<>(right,HttpStatus.OK);
    }
}
