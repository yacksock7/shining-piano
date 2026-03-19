package com.shiningpiano.app.dto;

import com.shiningpiano.app.domain.Program;

import java.time.LocalDateTime;
import java.util.List;

public record ProgramResponse(
        Long id,
        String name,
        String level,
        String description,
        String targetAudience,
        String duration,
        List<String> features,
        Integer displayOrder,
        LocalDateTime createdAt
) {
    public static ProgramResponse from(Program program) {
        return new ProgramResponse(
                program.getId(),
                program.getName(),
                program.getLevel().name(),
                program.getDescription(),
                program.getTargetAudience(),
                program.getDuration(),
                program.getFeatures(),
                program.getDisplayOrder(),
                program.getCreatedAt()
        );
    }
}
