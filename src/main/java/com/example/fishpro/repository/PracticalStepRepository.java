package com.example.fishpro.repository;

import com.example.fishpro.entity.PracticalStep;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PracticalStepRepository extends JpaRepository<PracticalStep, Long> {

    List<PracticalStep> findByPracticalIdOrderByStepNumberAsc(Long practicalId);
}