package com.zameer.quizappp.Controller;

import com.zameer.quizappp.Service.QuestionService;
import com.zameer.quizappp.model.Question;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("question")
public class QuestionController {
    @Autowired
    QuestionService questionService;

    @GetMapping("allquestions")
    public ResponseEntity<List<Question>> GetAllQuestions() {
        return questionService.getAllQuestions();
    }
    @GetMapping("category/{cat}")
    public ResponseEntity<List<Question>> GetAllQuestionsByCategory(@PathVariable String cat) {
        return questionService.GetAllQuestionsByCategory(cat);
    }
    @PostMapping("add")
    public ResponseEntity<String> addQuestion(@RequestBody Question question) {
       return questionService.addQuestion(question);
    }
}
