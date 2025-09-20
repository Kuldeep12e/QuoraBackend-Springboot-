package com.example.quorabackend.controllers;

import com.example.quorabackend.models.Answer;
import com.example.quorabackend.services.AnswerService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/answer")
public class AnswerController {

    private AnswerService answerService;

    public AnswerController(AnswerService answerService) {
        this.answerService = answerService;
    }


     @PostMapping
    public ResponseEntity<Answer> postAnswer(@RequestBody Map<String, String>request){

        String text = request.get("text");
        UUID question_id = UUID.fromString(request.get("question_id"));
        UUID user_id = UUID.fromString(request.get("user_id"));

        Answer answer = Answer.builder()
                .text(text)
                .build();
         Answer result = answerService.createAnswer(answer, question_id, user_id);

         return ResponseEntity.ok().body(result);

    }

    @PatchMapping("/{id}")
    public ResponseEntity<Answer> updateAnswer(@PathVariable UUID id, @RequestBody Answer answer){
        Answer result = answerService.updateAnswer(id , answer);
        return ResponseEntity.ok().body(result);
    }
}
