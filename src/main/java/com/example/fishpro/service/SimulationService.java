package com.example.fishpro.service;

import com.example.fishpro.entity.Practical;
import com.example.fishpro.entity.Simulation;
import com.example.fishpro.entity.User;
import com.example.fishpro.repository.PracticalRepository;
import com.example.fishpro.repository.SimulationRepository;
import com.example.fishpro.repository.UserRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class SimulationService {

    private final SimulationRepository simulationRepository;
    private final UserRepository userRepository;
    private final PracticalRepository practicalRepository;

    public SimulationService(
            SimulationRepository simulationRepository,
            UserRepository userRepository,
            PracticalRepository practicalRepository
    ) {
        this.simulationRepository = simulationRepository;
        this.userRepository = userRepository;
        this.practicalRepository = practicalRepository;
    }

    public Simulation startSimulation(
            Long userId,
            Long practicalId
    ) {

        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new RuntimeException("User not found with id: " + userId));

        Practical practical = practicalRepository.findById(practicalId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Practical not found with id: " + practicalId));

        Simulation simulation = Simulation.builder()
                .user(user)
                .practical(practical)
                .status(Simulation.SimulationStatus.IN_PROGRESS)
                .startedAt(LocalDateTime.now())
                .build();

        return simulationRepository.save(simulation);
    }

    public Simulation getSimulation(Long id) {

        return simulationRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Simulation not found with id: " + id));
    }

    public List<Simulation> getUserSimulations(Long userId) {

        return simulationRepository.findByUserId(userId);
    }

    public Simulation completeSimulation(Long id) {

        Simulation simulation = getSimulation(id);

        simulation.setStatus(
                Simulation.SimulationStatus.COMPLETED
        );

        simulation.setCompletedAt(LocalDateTime.now());

        return simulationRepository.save(simulation);
    }
}