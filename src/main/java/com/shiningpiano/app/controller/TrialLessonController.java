package com.shiningpiano.app.controller;

import com.shiningpiano.app.dto.TrialLessonRequest;
import com.shiningpiano.app.dto.TrialLessonResponse;
import com.shiningpiano.app.service.TrialLessonService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/trial-lessons")
@RequiredArgsConstructor
public class TrialLessonController {

    private final TrialLessonService trialLessonService;

    @GetMapping
    public ResponseEntity<List<TrialLessonResponse>> getAllTrialLessons() {
        return ResponseEntity.ok(trialLessonService.getAllTrialLessons());
    }

    @PostMapping
    public ResponseEntity<TrialLessonResponse> createTrialLesson(@Valid @RequestBody TrialLessonRequest request) {
        TrialLessonResponse response = trialLessonService.createTrialLesson(request);
        return ResponseEntity.created(URI.create("/api/trial-lessons/" + response.id())).body(response);
    }
}
