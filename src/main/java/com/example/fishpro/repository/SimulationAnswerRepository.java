package com.example.fishpro.repository;

import com.example.fishpro.entity.SimulationAnswer;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface SimulationAnswerRepository
        extends JpaRepository<SimulationAnswer, Long> {

    List<SimulationAnswer> findBySimulationId(Long simulationId);
}