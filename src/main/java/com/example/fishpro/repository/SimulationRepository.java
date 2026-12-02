package com.example.fishpro.repository;

import com.example.fishpro.entity.Simulation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SimulationRepository extends JpaRepository<Simulation, Long> {

    List<Simulation> findByUserId(Long userId);

    List<Simulation> findByPracticalId(Long practicalId);

    List<Simulation> findByUserIdAndPracticalId(
            Long userId,
            Long practicalId
    );
}