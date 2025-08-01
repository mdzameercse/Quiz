package com.zameer.quizappp.Service;

import com.zameer.quizappp.Repository.QuestionDao;
import com.zameer.quizappp.Repository.QuizDao;
import com.zameer.quizappp.model.Question;
import com.zameer.quizappp.model.QuestionWapper;
import com.zameer.quizappp.model.Quiz;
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
    QuizDao quizDao;
    @Autowired
    QuestionDao questionDao;


    public ResponseEntity<String> CreateQuiz(String category, int numq, String title) {
        Quiz quiz = new Quiz();
        List<Question> questions =questionDao.findRandomQuestionBYCategory(category,numq);
        quiz.setTitle(title);
        quiz.setQuestions(questions);
        quizDao.save(quiz);
        return new ResponseEntity<>("SUCESS",HttpStatus.CREATED);
    }
    public ResponseEntity<List<QuestionWapper>> getQuiz(int id) {
       Optional<Quiz> quiz= quizDao.findById(id);
       List<Question> QustionzfromDB=quiz.get().getQuestions();
       List<QuestionWapper> QuestionWapperforUSER = new ArrayList<>();
       for(Question q:QustionzfromDB){
           QuestionWapper qw= new QuestionWapper(q.getId(),q.getQuestionTitle(),q.getOption1(),q.getOption2(),q.getOption3(),q.getOption4());
           QuestionWapperforUSER.add(qw);
       }
       return new ResponseEntity<>(QuestionWapperforUSER,HttpStatus.OK);
    }
}
