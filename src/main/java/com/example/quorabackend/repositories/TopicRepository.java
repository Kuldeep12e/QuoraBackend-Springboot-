package com.example.quorabackend.repositories;

import com.example.quorabackend.models.Topic;
import org.springframework.data.jpa.repository.support.JpaRepositoryImplementation;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface TopicRepository extends JpaRepositoryImplementation<Topic, UUID> {
}
