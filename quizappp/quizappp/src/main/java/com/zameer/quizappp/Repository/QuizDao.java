package com.zameer.quizappp.Repository;

import com.zameer.quizappp.model.Quiz;
import org.springframework.data.jpa.repository.JpaRepository;

public interface QuizDao extends JpaRepository<Quiz,Integer> {
}
