package com.example.fishpro.controller;

import com.example.fishpro.entity.SimulationResult;
import com.example.fishpro.service.SimulationResultService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/simulations")
@CrossOrigin(origins = "http://localhost:5173")
public class SimulationResultController {

    private final SimulationResultService resultService;

    public SimulationResultController(
            SimulationResultService resultService
    ) {
        this.resultService = resultService;
    }

    @PostMapping("/{simulationId}/calculate-result")
    public ResponseEntity<SimulationResult> calculateResult(
            @PathVariable Long simulationId
    ) {

        return ResponseEntity.ok(
                resultService.calculateResult(simulationId)
        );
    }

    @GetMapping("/{simulationId}/result")
    public ResponseEntity<SimulationResult> getResult(
            @PathVariable Long simulationId
    ) {

        return ResponseEntity.ok(
                resultService.getResult(simulationId)
        );
    }
}