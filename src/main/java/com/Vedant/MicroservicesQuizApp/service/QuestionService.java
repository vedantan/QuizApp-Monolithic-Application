package com.Vedant.MicroservicesQuizApp.service;

import com.Vedant.MicroservicesQuizApp.dao.QuestionDao;
import com.Vedant.MicroservicesQuizApp.entity.Question;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import java.net.URI;

import java.util.ArrayList;
import java.util.List;

@Service
public class QuestionService {
    @Autowired
    private QuestionDao questionDao;
    public ResponseEntity<List<Question>> getAllQuestions() {
        try {
            return ResponseEntity.ok(questionDao.findAll());
        }catch (Exception e){
            e.printStackTrace();
            return new ResponseEntity<>(new ArrayList<>(), HttpStatus.BAD_REQUEST);
        }
    }

    public ResponseEntity<List<Question>> getByCategory(String category) {
        try {
            return ResponseEntity.ok(questionDao.findByCategory(category));
        }catch (Exception e){
            e.printStackTrace();
            return new ResponseEntity<>(new ArrayList<>(), HttpStatus.BAD_REQUEST);
        }
    }

    public ResponseEntity<Question> addQuestion(Question q) {
        Question savedQuestion = questionDao.save(q);
        URI location = URI.create("/questions/" + savedQuestion.getId());
        return ResponseEntity.created(location).body(savedQuestion);
    }
}
