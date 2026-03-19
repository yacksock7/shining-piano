package com.shiningpiano.app.service;

import com.shiningpiano.app.domain.Inquiry;
import com.shiningpiano.app.dto.InquiryRequest;
import com.shiningpiano.app.dto.InquiryResponse;
import com.shiningpiano.app.repository.InquiryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class InquiryService {

    private final InquiryRepository inquiryRepository;

    public List<InquiryResponse> getAllInquiries() {
        return inquiryRepository.findAllByOrderByCreatedAtDesc()
                .stream()
                .map(InquiryResponse::from)
                .toList();
    }

    public InquiryResponse getInquiry(Long id) {
        Inquiry inquiry = inquiryRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("문의를 찾을 수 없습니다: " + id));
        return InquiryResponse.from(inquiry);
    }

    @Transactional
    public InquiryResponse createInquiry(InquiryRequest request) {
        Inquiry inquiry = Inquiry.builder()
                .name(request.name())
                .phone(request.phone())
                .preferredRegion(request.preferredRegion())
                .budget(request.budget())
                .message(request.message())
                .build();

        Inquiry saved = inquiryRepository.save(inquiry);
        return InquiryResponse.from(saved);
    }
}
