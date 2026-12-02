package com.example.fishpro.service;

import com.example.fishpro.entity.Question;
import com.example.fishpro.entity.Simulation;
import com.example.fishpro.entity.SimulationAnswer;
import com.example.fishpro.entity.SimulationResult;
import com.example.fishpro.repository.QuestionRepository;
import com.example.fishpro.repository.SimulationAnswerRepository;
import com.example.fishpro.repository.SimulationRepository;
import com.example.fishpro.repository.SimulationResultRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class SimulationResultService {

    private final SimulationRepository simulationRepository;
    private final SimulationAnswerRepository answerRepository;
    private final QuestionRepository questionRepository;
    private final SimulationResultRepository resultRepository;

    public SimulationResultService(
            SimulationRepository simulationRepository,
            SimulationAnswerRepository answerRepository,
            QuestionRepository questionRepository,
            SimulationResultRepository resultRepository
    ) {
        this.simulationRepository = simulationRepository;
        this.answerRepository = answerRepository;
        this.questionRepository = questionRepository;
        this.resultRepository = resultRepository;
    }

    public SimulationResult calculateResult(Long simulationId) {

        // Find simulation
        Simulation simulation = simulationRepository
                .findById(simulationId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Simulation not found with id: "
                                        + simulationId
                        ));

        // Get all answers
        List<SimulationAnswer> answers =
                answerRepository.findBySimulationId(simulationId);

        // Get all questions for this practical
        List<Question> questions =
                questionRepository
                        .findByPracticalIdOrderByQuestionOrderAsc(
                                simulation.getPractical().getId()
                        );

        int totalQuestions = questions.size();

        int correctAnswers = 0;
        int wrongAnswers = 0;
        int marksObtained = 0;
        int totalMarks = 0;

        // Calculate total possible marks
        for (Question question : questions) {

            if (question.getMarks() != null) {
                totalMarks += question.getMarks();
            }
        }

        // Calculate student's marks
        for (SimulationAnswer answer : answers) {

            if (answer.isCorrect()) {
                correctAnswers++;
            } else {
                wrongAnswers++;
            }

            if (answer.getMarksAwarded() != null) {
                marksObtained += answer.getMarksAwarded();
            }
        }

        // Calculate percentage
        double percentage = 0;

        if (totalMarks > 0) {
            percentage =
                    ((double) marksObtained / totalMarks) * 100;
        }

        // Pass mark = 50%
        String result;

        if (percentage >= 50) {
            result = "PASS";
        } else {
            result = "FAIL";
        }

        // Check whether result already exists
        SimulationResult simulationResult =
                resultRepository
                        .findBySimulationId(simulationId)
                        .orElse(new SimulationResult());

        simulationResult.setSimulation(simulation);
        simulationResult.setTotalQuestions(totalQuestions);
        simulationResult.setCorrectAnswers(correctAnswers);
        simulationResult.setWrongAnswers(wrongAnswers);
        simulationResult.setTotalMarks(totalMarks);
        simulationResult.setMarksObtained(marksObtained);
        simulationResult.setPercentage(percentage);
        simulationResult.setResult(result);

        return resultRepository.save(simulationResult);
    }

    public SimulationResult getResult(Long simulationId) {

        return resultRepository
                .findBySimulationId(simulationId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Result not found for simulation: "
                                        + simulationId
                        ));
    }
}