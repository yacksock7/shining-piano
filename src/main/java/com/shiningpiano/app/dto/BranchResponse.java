package com.shiningpiano.app.dto;

import com.shiningpiano.app.domain.Branch;

import java.time.LocalDateTime;

public record BranchResponse(
        Long id,
        String name,
        String address,
        String phone,
        Double latitude,
        Double longitude,
        String openingHours,
        Boolean active,
        LocalDateTime createdAt
) {
    public static BranchResponse from(Branch branch) {
        return new BranchResponse(
                branch.getId(),
                branch.getName(),
                branch.getAddress(),
                branch.getPhone(),
                branch.getLatitude(),
                branch.getLongitude(),
                branch.getOpeningHours(),
                branch.getActive(),
                branch.getCreatedAt()
        );
    }
}
