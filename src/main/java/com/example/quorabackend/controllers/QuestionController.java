package com.example.quorabackend.controllers;


import com.example.quorabackend.models.Question;
import com.example.quorabackend.repositories.QuestionRepository;
import com.example.quorabackend.services.QuestionService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/question")
public class QuestionController {

     private QuestionService questionService;
      public QuestionController(QuestionService questionService){
          this.questionService = questionService;
      }
    @PostMapping
    public ResponseEntity<Question> createQuestion(@RequestBody Map<String, String> request) {
        String title = request.get("title");
        String body = request.get("body");
        UUID userId = UUID.fromString(request.get("userId"));
        UUID topicId = UUID.fromString(request.get("topicId"));

        Question question = Question.builder()
                .title(title)
                .body(body)
                .build();

        Question savedQuestion = questionService.postQuestion(question, userId , topicId);
        return new ResponseEntity<>(savedQuestion, HttpStatus.CREATED);
    }
}
