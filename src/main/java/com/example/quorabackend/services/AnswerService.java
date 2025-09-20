package com.example.quorabackend.services;


import com.example.quorabackend.models.Answer;
import com.example.quorabackend.models.Question;
import com.example.quorabackend.models.User;
import com.example.quorabackend.repositories.AnswerRepository;
import com.example.quorabackend.repositories.QuestionRepository;
import com.example.quorabackend.repositories.UserRepository;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class AnswerService {

    private AnswerRepository answerRepository;
    private UserRepository userRepository;
    private QuestionRepository questionRepository;
    public AnswerService(AnswerRepository answerRepository, UserRepository userRepository, QuestionRepository questionRepository) {
        this.answerRepository = answerRepository;
        this.userRepository = userRepository;
        this.questionRepository = questionRepository;
    }

    public Answer createAnswer(Answer answer , UUID questionId , UUID user_id){
        User user= userRepository.findById(user_id)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        Question question = questionRepository.findById(questionId)
                .orElseThrow(() -> new IllegalArgumentException("Question not found"));

        answer.setQuestion(question);
        answer.setUser(user);
        return answerRepository.save(answer);

    }

    public Answer updateAnswer(UUID id, Answer updatedAnswer){
        Answer answer = answerRepository.findById(updatedAnswer.getId())
                .orElseThrow(() -> new IllegalArgumentException("answer not found"));

        answer.setText(updatedAnswer.getText());
        return answerRepository.save(answer);

    }

}
