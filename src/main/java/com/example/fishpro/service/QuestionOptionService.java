package com.example.fishpro.service;

import com.example.fishpro.entity.Question;
import com.example.fishpro.entity.QuestionOption;
import com.example.fishpro.repository.QuestionOptionRepository;
import com.example.fishpro.repository.QuestionRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class QuestionOptionService {

    private final QuestionOptionRepository optionRepository;
    private final QuestionRepository questionRepository;

    public QuestionOptionService(
            QuestionOptionRepository optionRepository,
            QuestionRepository questionRepository
    ) {
        this.optionRepository = optionRepository;
        this.questionRepository = questionRepository;
    }

    public List<QuestionOption> getOptions(Long questionId) {

        return optionRepository.findByQuestionId(questionId);
    }

    public QuestionOption createOption(
            Long questionId,
            QuestionOption option
    ) {

        Question question = questionRepository.findById(questionId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Question not found with id: " + questionId
                        ));

        option.setQuestion(question);

        return optionRepository.save(option);
    }

    public QuestionOption updateOption(
            Long id,
            QuestionOption updatedOption
    ) {

        QuestionOption option = optionRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Option not found with id: " + id
                        ));

        option.setOptionText(updatedOption.getOptionText());
        option.setCorrect(updatedOption.isCorrect());

        return optionRepository.save(option);
    }

    public void deleteOption(Long id) {

        QuestionOption option = optionRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Option not found with id: " + id
                        ));

        optionRepository.delete(option);
    }
}