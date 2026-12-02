package com.example.fishpro.service;

import com.example.fishpro.entity.Practical;
import com.example.fishpro.entity.PracticalStep;
import com.example.fishpro.entity.Simulation;
import com.example.fishpro.repository.PracticalRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PracticalService {

    private final PracticalRepository practicalRepository;

    public PracticalService(PracticalRepository practicalRepository) {
        this.practicalRepository = practicalRepository;
    }

    // =========================
    // GET ALL PRACTICALS
    // =========================
    public List<Practical> getAllPracticals() {
        return practicalRepository.findAll();
    }

    // =========================
    // GET PRACTICAL BY ID
    // =========================
    public Practical getPracticalById(Long id) {
        return practicalRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Practical not found with id: " + id
                        )
                );
    }

    // =========================
    // CREATE PRACTICAL
    // =========================
    public Practical createPractical(Practical practical) {

        // Connect every step to the practical
        if (practical.getSteps() != null) {

            for (PracticalStep step : practical.getSteps()) {
                step.setPractical(practical);
            }
        }

        // Connect every simulation to the practical
        if (practical.getSimulations() != null) {

            for (Simulation simulation : practical.getSimulations()) {
                simulation.setPractical(practical);
            }
        }

        // Save practical together with its children
        return practicalRepository.save(practical);
    }

    // =========================
    // UPDATE PRACTICAL
    // =========================
    public Practical updatePractical(
            Long id,
            Practical updatedPractical
    ) {

        Practical practical = getPracticalById(id);

        practical.setTitle(updatedPractical.getTitle());
        practical.setDescription(updatedPractical.getDescription());
        practical.setObjective(updatedPractical.getObjective());
        practical.setPrinciple(updatedPractical.getPrinciple());
        practical.setActive(updatedPractical.isActive());

        return practicalRepository.save(practical);
    }

    // =========================
    // DELETE PRACTICAL
    // =========================
    public void deletePractical(Long id) {

        Practical practical = getPracticalById(id);

        practicalRepository.delete(practical);
    }
}
