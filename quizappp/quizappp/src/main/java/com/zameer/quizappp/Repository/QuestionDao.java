package com.zameer.quizappp.Repository;

import com.zameer.quizappp.model.Question;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface QuestionDao extends JpaRepository<Question, Integer> {
    List<Question> findByCategory(String category);

    @Query(value = "select * from question q where q.category=:cate ORDER BY RAND() LIMIT :numq",nativeQuery = true)
    List<Question> findRandomQuestionBYCategory(String cate, int numq);
}
