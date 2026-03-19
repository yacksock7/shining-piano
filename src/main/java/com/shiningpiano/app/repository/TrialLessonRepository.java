package com.shiningpiano.app.repository;

import com.shiningpiano.app.domain.TrialLesson;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TrialLessonRepository extends JpaRepository<TrialLesson, Long> {
    List<TrialLesson> findAllByOrderByCreatedAtDesc();
}
