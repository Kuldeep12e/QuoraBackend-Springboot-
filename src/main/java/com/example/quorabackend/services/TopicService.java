package com.example.quorabackend.services;


import com.example.quorabackend.models.Topic;
import com.example.quorabackend.repositories.TopicRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TopicService {

    private TopicRepository topicRepository;
    public TopicService(TopicRepository topicRepository) {
        this.topicRepository = topicRepository;
    }

    public Topic createTopic(Topic topic){
        return topicRepository.save(topic);
    }

    public List<Topic> getAllTopic(){
        return topicRepository.findAll();
    }
}
