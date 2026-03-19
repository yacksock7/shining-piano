package com.shiningpiano.app.service;

import com.shiningpiano.app.domain.Branch;
import com.shiningpiano.app.dto.BranchResponse;
import com.shiningpiano.app.repository.BranchRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class BranchService {

    private final BranchRepository branchRepository;

    public List<BranchResponse> getActiveBranches() {
        return branchRepository.findByActiveTrue()
                .stream()
                .map(BranchResponse::from)
                .toList();
    }

    public BranchResponse getBranch(Long id) {
        Branch branch = branchRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("지점을 찾을 수 없습니다: " + id));
        return BranchResponse.from(branch);
    }
}
