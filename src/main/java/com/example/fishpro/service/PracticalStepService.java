package com.example.fishpro.service;

import com.example.fishpro.entity.Practical;
import com.example.fishpro.entity.PracticalStep;
import com.example.fishpro.repository.PracticalRepository;
import com.example.fishpro.repository.PracticalStepRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PracticalStepService {

    private final PracticalStepRepository stepRepository;
    private final PracticalRepository practicalRepository;

    public PracticalStepService(
            PracticalStepRepository stepRepository,
            PracticalRepository practicalRepository
    ) {
        this.stepRepository = stepRepository;
        this.practicalRepository = practicalRepository;
    }

    public List<PracticalStep> getSteps(Long practicalId) {

        return stepRepository
                .findByPracticalIdOrderByStepNumberAsc(practicalId);
    }

    public PracticalStep getStep(Long id) {

        return stepRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Step not found with id: " + id));
    }

    public PracticalStep createStep(
            Long practicalId,
            PracticalStep step
    ) {

        Practical practical = practicalRepository.findById(practicalId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Practical not found with id: " + practicalId
                        ));

        step.setPractical(practical);

        return stepRepository.save(step);
    }

    public PracticalStep updateStep(
            Long id,
            PracticalStep updatedStep
    ) {

        PracticalStep step = getStep(id);

        step.setStepNumber(updatedStep.getStepNumber());
        step.setTitle(updatedStep.getTitle());
        step.setInstruction(updatedStep.getInstruction());
        step.setExpectedAction(updatedStep.getExpectedAction());
        step.setDurationMinutes(updatedStep.getDurationMinutes());
        step.setRequiresInput(updatedStep.isRequiresInput());

        return stepRepository.save(step);
    }

    public void deleteStep(Long id) {

        PracticalStep step = getStep(id);

        stepRepository.delete(step);
    }
}