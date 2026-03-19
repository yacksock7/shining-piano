package com.shiningpiano.app.dto;

import com.shiningpiano.app.domain.Review;

import java.time.LocalDateTime;

public record ReviewResponse(
        Long id,
        String authorName,
        String occupation,
        String content,
        Integer rating,
        Integer monthsAttended,
        LocalDateTime createdAt
) {
    public static ReviewResponse from(Review review) {
        return new ReviewResponse(
                review.getId(),
                review.getAuthorName(),
                review.getOccupation(),
                review.getContent(),
                review.getRating(),
                review.getMonthsAttended(),
                review.getCreatedAt()
        );
    }
}
