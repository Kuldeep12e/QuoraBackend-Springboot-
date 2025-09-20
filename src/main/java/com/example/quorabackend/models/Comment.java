package com.example.quorabackend.models;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "comments")
public class Comment {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    // 🔹 Parent Comment (for threaded replies)
    @ManyToOne
    @JoinColumn(name = "parent_id", nullable = true) // top-level comments have null
    private Comment parent;

    // 🔹 Link to Answer (the root entity this comment belongs to)
    @ManyToOne
    @JoinColumn(name = "answer_id", nullable = false) // every comment must belong to an answer
    private Answer answer;

    @Column(nullable = false)
    private String text;

    @CreationTimestamp
    @Column(nullable = false)
    private LocalDateTime created_at;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
}

