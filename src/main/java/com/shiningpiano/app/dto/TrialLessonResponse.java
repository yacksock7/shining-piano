package com.shiningpiano.app.dto;

import com.shiningpiano.app.domain.TrialLesson;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record TrialLessonResponse(
        Long id,
        String name,
        String phone,
        LocalDate preferredDate,
        String preferredTime,
        String message,
        String status,
        LocalDateTime createdAt
) {
    public static TrialLessonResponse from(TrialLesson trialLesson) {
        return new TrialLessonResponse(
                trialLesson.getId(),
                trialLesson.getName(),
                trialLesson.getPhone(),
                trialLesson.getPreferredDate(),
                trialLesson.getPreferredTime(),
                trialLesson.getMessage(),
                trialLesson.getStatus().name(),
                trialLesson.getCreatedAt()
        );
    }
}
