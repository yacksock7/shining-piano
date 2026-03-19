package com.shiningpiano.app.dto;

import com.shiningpiano.app.domain.Inquiry;

import java.time.LocalDateTime;

public record InquiryResponse(
        Long id,
        String name,
        String phone,
        String preferredRegion,
        String budget,
        String message,
        String status,
        LocalDateTime createdAt
) {
    public static InquiryResponse from(Inquiry inquiry) {
        return new InquiryResponse(
                inquiry.getId(),
                inquiry.getName(),
                inquiry.getPhone(),
                inquiry.getPreferredRegion(),
                inquiry.getBudget() != null ? inquiry.getBudget().name() : null,
                inquiry.getMessage(),
                inquiry.getStatus().name(),
                inquiry.getCreatedAt()
        );
    }
}
