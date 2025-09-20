package com.example.quorabackend.controllers;

import com.example.quorabackend.models.Comment;
import com.example.quorabackend.services.CommentService;
import org.springframework.data.convert.ReadingConverter;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/comment")
public class CommentController {
    private CommentService commentService;

    public CommentController(CommentService commentService) {
        this.commentService = commentService;
    }


    @PostMapping("/answers/{answerId}/comments")
    public ResponseEntity<Comment> commentOnAnswer(@PathVariable UUID answerId,
                                                   @RequestBody Map<String, String> request) {
        UUID userId = UUID.fromString(request.get("userId"));
        String text = request.get("text");

        Comment result = commentService.commentOnAnswer(userId, answerId, text);
        return new ResponseEntity<>(result, HttpStatus.CREATED);
    }

    // POST /comments/{commentId}/comments
    @PostMapping("/comments/{commentId}/comments")
    public ResponseEntity<Comment> commentOnComment(@PathVariable UUID commentId,
                                                    @RequestBody Map<String, String> request) {
        UUID userId = UUID.fromString(request.get("userId"));
        String text = request.get("text");

        Comment result = commentService.commentOnComment(userId, commentId, text);
        return new ResponseEntity<>(result, HttpStatus.CREATED);
    }
}