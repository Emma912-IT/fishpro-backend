package com.example.fishpro.controller;

import com.example.fishpro.entity.Question;
import com.example.fishpro.service.QuestionService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:5173")
public class QuestionController {

    private final QuestionService questionService;

    public QuestionController(
            QuestionService questionService
    ) {
        this.questionService = questionService;
    }

    @GetMapping("/practicals/{practicalId}/questions")
    public ResponseEntity<List<Question>> getQuestions(
            @PathVariable Long practicalId
    ) {

        return ResponseEntity.ok(
                questionService.getQuestions(practicalId)
        );
    }

    @GetMapping("/questions/{id}")
    public ResponseEntity<Question> getQuestion(
            @PathVariable Long id
    ) {

        return ResponseEntity.ok(
                questionService.getQuestion(id)
        );
    }

    @PostMapping("/practicals/{practicalId}/questions")
    public ResponseEntity<Question> createQuestion(
            @PathVariable Long practicalId,
            @RequestBody Question question
    ) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(
                        questionService.createQuestion(
                                practicalId,
                                question
                        )
                );
    }

    @PutMapping("/questions/{id}")
    public ResponseEntity<Question> updateQuestion(
            @PathVariable Long id,
            @RequestBody Question question
    ) {

        return ResponseEntity.ok(
                questionService.updateQuestion(
                        id,
                        question
                )
        );
    }

    @DeleteMapping("/questions/{id}")
    public ResponseEntity<Void> deleteQuestion(
            @PathVariable Long id
    ) {

        questionService.deleteQuestion(id);

        return ResponseEntity.noContent().build();
    }
}