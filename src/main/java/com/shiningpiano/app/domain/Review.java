package com.shiningpiano.app.domain;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Review {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String authorName;

    private String occupation;

    @Column(columnDefinition = "TEXT", nullable = false)
    private String content;

    private Integer rating;

    private Integer monthsAttended;

    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime createdAt;
}
