package com.gaurav.projects.lovableclone.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.Instant;

@Getter
@Setter
@Entity
@Table(name="chat_sessions")
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ChatSession {
    @EmbeddedId
    ChatSessionId id;

    @ManyToOne(fetch = FetchType.LAZY,optional = false)
            @MapsId("projectId")
            @JoinColumn(name = "project_id",nullable = false,updatable = false)
    Project project;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
            @MapsId("userId")
            @JoinColumn(name = "user_id", nullable = false, updatable = false)
    User user;

    @CreationTimestamp
    @Column(nullable = false,updatable = false)
    private Instant createdAt;
    @UpdateTimestamp
    private Instant updatedAt;
    private Instant deletedAt;
}
