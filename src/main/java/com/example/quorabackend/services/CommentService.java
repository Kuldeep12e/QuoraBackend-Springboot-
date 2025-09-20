package com.example.quorabackend.services;


import com.example.quorabackend.models.Answer;
import com.example.quorabackend.models.Comment;
import com.example.quorabackend.models.User;
import com.example.quorabackend.repositories.AnswerRepository;
import com.example.quorabackend.repositories.CommentRepository;
import com.example.quorabackend.repositories.QuestionRepository;
import com.example.quorabackend.repositories.UserRepository;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class CommentService {
    private final CommentRepository commentRepository;
    private final UserRepository userRepository;
    private final AnswerRepository answerRepository;
    public CommentService(CommentRepository commentRepository ,  UserRepository userRepository, AnswerRepository answerRepository) {
        this.commentRepository = commentRepository;
        this.userRepository = userRepository;
        this.answerRepository = answerRepository;
    }

    public Comment commentOnAnswer(UUID userId, UUID answerId, String text) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        Answer answer = answerRepository.findById(answerId)
                .orElseThrow(() -> new IllegalArgumentException("Answer not found"));

        Comment comment = Comment.builder()
                .user(user)
                .answer(answer)
                .text(text)
                .build();

        return commentRepository.save(comment);
    }

    // Comment on another Comment
    public Comment commentOnComment(UUID userId, UUID commentId, String text) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        Comment parent = commentRepository.findById(commentId)
                .orElseThrow(() -> new IllegalArgumentException("Comment not found"));

        Comment comment = Comment.builder()
                .user(user)
                .parent(parent)
                .text(text)
                .build();

        return commentRepository.save(comment);
    }
}


