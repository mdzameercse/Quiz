package com.zameer.quizappp.Controller;

import com.zameer.quizappp.Service.QuizService;
import com.zameer.quizappp.model.Question;
import com.zameer.quizappp.model.QuestionWapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("quiz")
public class QuizController {
    @Autowired
    QuizService quizService;

    @PostMapping("create")
    public ResponseEntity<String> CreateQuiz(@RequestParam String cat,@RequestParam int numq,@RequestParam String title) {
        return quizService.CreateQuiz(cat,numq,title);
    }
   @GetMapping("get/{id}")
    public ResponseEntity<List<QuestionWapper>> getQuiz(@PathVariable int id) {
        return quizService.getQuiz(id);
   }
}

