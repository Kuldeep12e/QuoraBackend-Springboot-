package com.example.quorabackend.controllers;

import com.example.quorabackend.models.Topic;
import com.example.quorabackend.services.TopicService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/topic")
public class TopicConroller {

    private TopicService topicService;

    public TopicConroller(TopicService topicService){
        this.topicService = topicService;
    }

    @PostMapping
    public Topic createTopic(@RequestBody Topic topic){
        return topicService.createTopic(topic);
    }

    @GetMapping

    public List<Topic> getAllTopics(){
        return topicService.getAllTopic();
    }
}
