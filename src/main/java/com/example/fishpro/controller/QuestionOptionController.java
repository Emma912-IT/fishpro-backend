package com.example.fishpro.controller;

import com.example.fishpro.entity.QuestionOption;
import com.example.fishpro.service.QuestionOptionService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/questions")
@CrossOrigin(origins = "http://localhost:5173")
public class QuestionOptionController {

    private final QuestionOptionService optionService;

    public QuestionOptionController(
            QuestionOptionService optionService
    ) {
        this.optionService = optionService;
    }

    @GetMapping("/{questionId}/options")
    public ResponseEntity<List<QuestionOption>> getOptions(
            @PathVariable Long questionId
    ) {

        return ResponseEntity.ok(
                optionService.getOptions(questionId)
        );
    }

    @PostMapping("/{questionId}/options")
    public ResponseEntity<QuestionOption> createOption(
            @PathVariable Long questionId,
            @RequestBody QuestionOption option
    ) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(
                        optionService.createOption(
                                questionId,
                                option
                        )
                );
    }

    @PutMapping("/options/{id}")
    public ResponseEntity<QuestionOption> updateOption(
            @PathVariable Long id,
            @RequestBody QuestionOption option
    ) {

        return ResponseEntity.ok(
                optionService.updateOption(
                        id,
                        option
                )
        );
    }

    @DeleteMapping("/options/{id}")
    public ResponseEntity<Void> deleteOption(
            @PathVariable Long id
    ) {

        optionService.deleteOption(id);

        return ResponseEntity.noContent().build();
    }
}