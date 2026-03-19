package com.shiningpiano.app.repository;

import com.shiningpiano.app.domain.Program;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProgramRepository extends JpaRepository<Program, Long> {
    List<Program> findAllByOrderByDisplayOrderAsc();
}
