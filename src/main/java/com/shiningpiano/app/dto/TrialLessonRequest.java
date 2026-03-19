package com.shiningpiano.app.dto;

import jakarta.validation.constraints.NotBlank;

import java.time.LocalDate;

public record TrialLessonRequest(
        @NotBlank(message = "이름은 필수입니다") String name,
        @NotBlank(message = "연락처는 필수입니다") String phone,
        LocalDate preferredDate,
        String preferredTime,
        String message
) {
}
