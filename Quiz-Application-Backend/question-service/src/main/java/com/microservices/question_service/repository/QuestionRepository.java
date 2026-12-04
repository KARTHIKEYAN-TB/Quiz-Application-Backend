package com.microservices.question_service.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.microservices.question_service.model.Questions;


@Repository
public interface QuestionRepository extends JpaRepository<Questions, Integer> {

    List<Questions> findByCategory(String category);

     @Query(value = "SELECT q.id FROM questions q WHERE q.category = :category ORDER BY RAND() LIMIT :numq", nativeQuery = true)
    List<Integer> findRondomQuestionsByCategory(String category, Integer numq);
}
