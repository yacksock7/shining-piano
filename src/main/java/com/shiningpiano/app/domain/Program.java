package com.shiningpiano.app.domain;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Program {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ProgramLevel level;

    @Column(columnDefinition = "TEXT")
    private String description;

    private String targetAudience;

    private String duration;

    @ElementCollection
    @CollectionTable(name = "program_features", joinColumns = @JoinColumn(name = "program_id"))
    @Column(name = "feature")
    private List<String> features;

    private Integer displayOrder;

    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime createdAt;

    public enum ProgramLevel {
        BEGINNER, INTERMEDIATE, ADVANCED
    }
}
