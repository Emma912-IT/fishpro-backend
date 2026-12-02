package com.example.fishpro.controller;

import com.example.fishpro.dto.SubmitAnswerRequest;
import com.example.fishpro.service.SimulationAnswerService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/simulations")
@CrossOrigin(origins = "http://localhost:5173")
public class SimulationAnswerController<SimulationAnswer> {

    private final SimulationAnswerService answerService;

    public SimulationAnswerController(
            SimulationAnswerService answerService
    ) {
        this.answerService = answerService;
    }

    @PostMapping("/{simulationId}/answers")
    public ResponseEntity<SimulationAnswer> submitAnswer(
            @PathVariable Long simulationId,
            @RequestBody SubmitAnswerRequest request
    ) {

        return (ResponseEntity<SimulationAnswer>) ResponseEntity
                .status(HttpStatus.CREATED)
                .body(
                        answerService.submitAnswer(
                                simulationId,
                                request
                        )
                );
    }

    @GetMapping("/{simulationId}/answers")
    public ResponseEntity<List<SimulationAnswer>> getAnswers(
            @PathVariable Long simulationId
    ) {

        return ResponseEntity.ok(
                (List<SimulationAnswer>) answerService.getSimulationAnswers(simulationId)
        );
    }
}