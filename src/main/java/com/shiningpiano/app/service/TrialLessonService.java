package com.shiningpiano.app.service;

import com.shiningpiano.app.domain.TrialLesson;
import com.shiningpiano.app.dto.TrialLessonRequest;
import com.shiningpiano.app.dto.TrialLessonResponse;
import com.shiningpiano.app.repository.TrialLessonRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class TrialLessonService {

    private final TrialLessonRepository trialLessonRepository;

    public List<TrialLessonResponse> getAllTrialLessons() {
        return trialLessonRepository.findAllByOrderByCreatedAtDesc()
                .stream()
                .map(TrialLessonResponse::from)
                .toList();
    }

    public TrialLessonResponse getTrialLesson(Long id) {
        TrialLesson trialLesson = trialLessonRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("체험 레슨을 찾을 수 없습니다: " + id));
        return TrialLessonResponse.from(trialLesson);
    }

    @Transactional
    public TrialLessonResponse createTrialLesson(TrialLessonRequest request) {
        TrialLesson trialLesson = TrialLesson.builder()
                .name(request.name())
                .phone(request.phone())
                .preferredDate(request.preferredDate())
                .preferredTime(request.preferredTime())
                .message(request.message())
                .build();

        TrialLesson saved = trialLessonRepository.save(trialLesson);
        return TrialLessonResponse.from(saved);
    }
}
