package com.example.fishpro.controller;

import com.example.fishpro.entity.PracticalStep;
import com.example.fishpro.service.PracticalStepService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:5173")
public class PracticalStepController {

    private final PracticalStepService stepService;

    public PracticalStepController(
            PracticalStepService stepService
    ) {
        this.stepService = stepService;
    }

    @GetMapping("/practicals/{practicalId}/steps")
    public ResponseEntity<List<PracticalStep>> getSteps(
            @PathVariable Long practicalId
    ) {

        return ResponseEntity.ok(
                stepService.getSteps(practicalId)
        );
    }

    @GetMapping("/practical-steps/{id}")
    public ResponseEntity<PracticalStep> getStep(
            @PathVariable Long id
    ) {

        return ResponseEntity.ok(
                stepService.getStep(id)
        );
    }

    @PostMapping("/practicals/{practicalId}/steps")
    public ResponseEntity<PracticalStep> createStep(
            @PathVariable Long practicalId,
            @RequestBody PracticalStep step
    ) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(
                        stepService.createStep(
                                practicalId,
                                step
                        )
                );
    }

    @PutMapping("/practical-steps/{id}")
    public ResponseEntity<PracticalStep> updateStep(
            @PathVariable Long id,
            @RequestBody PracticalStep step
    ) {

        return ResponseEntity.ok(
                stepService.updateStep(id, step)
        );
    }

    @DeleteMapping("/practical-steps/{id}")
    public ResponseEntity<Void> deleteStep(
            @PathVariable Long id
    ) {

        stepService.deleteStep(id);

        return ResponseEntity.noContent().build();
    }
}