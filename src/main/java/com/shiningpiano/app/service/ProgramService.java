package com.shiningpiano.app.service;

import com.shiningpiano.app.domain.Program;
import com.shiningpiano.app.dto.ProgramResponse;
import com.shiningpiano.app.repository.ProgramRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ProgramService {

    private final ProgramRepository programRepository;

    public List<ProgramResponse> getAllPrograms() {
        return programRepository.findAllByOrderByDisplayOrderAsc()
                .stream()
                .map(ProgramResponse::from)
                .toList();
    }

    public ProgramResponse getProgram(Long id) {
        Program program = programRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("프로그램을 찾을 수 없습니다: " + id));
        return ProgramResponse.from(program);
    }
}
