package com.example.quorabackend.repositories;

import com.example.quorabackend.models.Question;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;
@Repository
public interface QuestionRepository extends JpaRepository<Question, UUID> {
}
