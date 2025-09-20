package com.example.quorabackend.services;

import com.example.quorabackend.models.Question;
import com.example.quorabackend.models.Topic;
import com.example.quorabackend.models.User;
import com.example.quorabackend.repositories.QuestionRepository;
import com.example.quorabackend.repositories.TopicRepository;
import com.example.quorabackend.repositories.UserRepository;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class QuestionService {
    private final QuestionRepository questionRepository;
    private final UserRepository userRepository;
    private final TopicRepository topicRepository;

    public QuestionService(QuestionRepository questionRepository, UserRepository userRepository ,  TopicRepository topicRepository) {
        this.questionRepository = questionRepository;
        this.userRepository = userRepository;
        this.topicRepository = topicRepository;
    }

    public Question postQuestion(Question question, UUID userId , UUID topicId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

         Topic topic = topicRepository.findById(topicId)
                 .orElseThrow(() -> new IllegalArgumentException("Topic not found"));

         question.setTopic(topic);


        question.setUser(user);

        return questionRepository.save(question);
    }
}
