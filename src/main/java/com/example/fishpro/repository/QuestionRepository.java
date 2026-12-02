package com.example.fishpro.repository;

import com.example.fishpro.entity.Question;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface QuestionRepository extends JpaRepository<Question, Long> {

    List<Question> findByPracticalIdOrderByQuestionOrderAsc(Long practicalId);
}