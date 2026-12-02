package com.example.fishpro.service;

import com.example.fishpro.dto.SubmitAnswerRequest;
import com.example.fishpro.entity.Question;
import com.example.fishpro.entity.QuestionOption;
import com.example.fishpro.entity.Simulation;
import com.example.fishpro.entity.SimulationAnswer;
import com.example.fishpro.repository.QuestionOptionRepository;
import com.example.fishpro.repository.QuestionRepository;
import com.example.fishpro.repository.SimulationAnswerRepository;
import com.example.fishpro.repository.SimulationRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SimulationAnswerService {

    private final SimulationAnswerRepository answerRepository;
    private final SimulationRepository simulationRepository;
    private final QuestionRepository questionRepository;
    private final QuestionOptionRepository optionRepository;

    public SimulationAnswerService(
            SimulationAnswerRepository answerRepository,
            SimulationRepository simulationRepository,
            QuestionRepository questionRepository,
            QuestionOptionRepository optionRepository
    ) {
        this.answerRepository = answerRepository;
        this.simulationRepository = simulationRepository;
        this.questionRepository = questionRepository;
        this.optionRepository = optionRepository;
    }

    public SimulationAnswer submitAnswer(
            Long simulationId,
            SubmitAnswerRequest request
    ) {

        // 1. Find simulation
        Simulation simulation = simulationRepository
                .findById(simulationId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Simulation not found with id: "
                                        + simulationId
                        ));

        // 2. Find question
        Question question = questionRepository
                .findById(request.getQuestionId())
                .orElseThrow(() ->
                        new RuntimeException(
                                "Question not found with id: "
                                        + request.getQuestionId()
                        ));

        // 3. Create answer
        SimulationAnswer answer = new SimulationAnswer();

        answer.setSimulation(simulation);
        answer.setQuestion(question);
        answer.setAnswerText(request.getAnswerText());

        // 4. Check selected option
        if (request.getSelectedOptionId() != null) {

            QuestionOption selectedOption =
                    optionRepository
                            .findById(request.getSelectedOptionId())
                            .orElseThrow(() ->
                                    new RuntimeException(
                                            "Selected option not found"
                                    ));

            answer.setSelectedOption(selectedOption);

            // 5. AUTOMATIC MARKING
            if (selectedOption.isCorrect()) {

                answer.setCorrect(true);
                answer.setMarksAwarded(question.getMarks());

            } else {

                answer.setCorrect(false);
                answer.setMarksAwarded(0);
            }

        } else {

            // Short-answer automatic marking
            // will be implemented later.
            answer.setCorrect(false);
            answer.setMarksAwarded(0);
        }

        // 6. Save answer
        return answerRepository.save(answer);
    }

    public List<SimulationAnswer> getSimulationAnswers(
            Long simulationId
    ) {

        return answerRepository
                .findBySimulationId(simulationId);
    }
}