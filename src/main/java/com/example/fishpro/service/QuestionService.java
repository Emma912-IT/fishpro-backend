package com.example.fishpro.service;

import com.example.fishpro.entity.Practical;
import com.example.fishpro.entity.Question;
import com.example.fishpro.repository.PracticalRepository;
import com.example.fishpro.repository.QuestionRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class QuestionService {

    private final QuestionRepository questionRepository;
    private final PracticalRepository practicalRepository;

    public QuestionService(
            QuestionRepository questionRepository,
            PracticalRepository practicalRepository
    ) {
        this.questionRepository = questionRepository;
        this.practicalRepository = practicalRepository;
    }

    public List<Question> getQuestions(Long practicalId) {
        return questionRepository
                .findByPracticalIdOrderByQuestionOrderAsc(practicalId);
    }

    public Question getQuestion(Long id) {
        return questionRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Question not found with id: " + id
                        ));
    }

    public Question createQuestion(
            Long practicalId,
            Question question
    ) {

        Practical practical = practicalRepository.findById(practicalId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Practical not found with id: " + practicalId
                        ));

        question.setPractical(practical);

        return questionRepository.save(question);
    }

    public Question updateQuestion(
            Long id,
            Question updatedQuestion
    ) {

        Question question = getQuestion(id);

        question.setQuestionText(
                updatedQuestion.getQuestionText()
        );

        question.setQuestionType(
                updatedQuestion.getQuestionType()
        );

        question.setMarks(
                updatedQuestion.getMarks()
        );

        question.setQuestionOrder(
                updatedQuestion.getQuestionOrder()
        );

        return questionRepository.save(question);
    }

    public void deleteQuestion(Long id) {

        Question question = getQuestion(id);

        questionRepository.delete(question);
    }
}