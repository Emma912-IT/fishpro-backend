package com.example.fishpro.controller;

import com.example.fishpro.entity.Practical;
import com.example.fishpro.service.PracticalService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/practicals")
@CrossOrigin(origins = "http://localhost:5173")
public class PracticalController {

    private final PracticalService practicalService;

    public PracticalController(PracticalService practicalService) {
        this.practicalService = practicalService;
    }

    @GetMapping
    public ResponseEntity<List<Practical>> getAllPracticals() {

        return ResponseEntity.ok(
                practicalService.getAllPracticals()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<Practical> getPracticalById(
            @PathVariable Long id
    ) {

        return ResponseEntity.ok(
                practicalService.getPracticalById(id)
        );
    }

    @PostMapping
    public ResponseEntity<Practical> createPractical(
            @RequestBody Practical practical
    ) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(practicalService.createPractical(practical));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Practical> updatePractical(
            @PathVariable Long id,
            @RequestBody Practical practical
    ) {

        return ResponseEntity.ok(
                practicalService.updatePractical(id, practical)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePractical(
            @PathVariable Long id
    ) {

        practicalService.deletePractical(id);

        return ResponseEntity.noContent().build();
    }
}