package com.zameer.quizappp.Service;

import com.zameer.quizappp.Repository.QuestionDao;
import com.zameer.quizappp.model.Question;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class QuestionService {
    @Autowired
    QuestionDao questionDao;
    public ResponseEntity<List<Question>> getAllQuestions() {
        try {
            return new ResponseEntity<>(questionDao.findAll(), HttpStatus.OK);
        }catch (Exception e){ e.printStackTrace();}
        return new ResponseEntity<>(new ArrayList<>(), HttpStatus.BAD_REQUEST);
    }

    public ResponseEntity<List<Question>> GetAllQuestionsByCategory(String cat) {
        try {
            return new ResponseEntity<>(questionDao.findByCategory(cat), HttpStatus.OK);
        }catch (Exception e){ e.printStackTrace();}
        return new ResponseEntity<>(new ArrayList<>(), HttpStatus.BAD_REQUEST);
    }

    public ResponseEntity<String> addQuestion(Question question) {
        try {
            return new ResponseEntity<>("Success", HttpStatus.CREATED);
        }catch (Exception e){ e.printStackTrace();}
        return new ResponseEntity<>("UnSuccess", HttpStatus.BAD_REQUEST);}
}
