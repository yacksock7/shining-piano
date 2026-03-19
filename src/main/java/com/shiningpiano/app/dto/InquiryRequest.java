package com.shiningpiano.app.dto;

import com.shiningpiano.app.domain.Inquiry.Budget;
import jakarta.validation.constraints.NotBlank;

public record InquiryRequest(
        @NotBlank(message = "이름은 필수입니다") String name,
        @NotBlank(message = "연락처는 필수입니다") String phone,
        String preferredRegion,
        Budget budget,
        String message
) {
}
