package com.shiningpiano.app.repository;

import com.shiningpiano.app.domain.Inquiry;
import com.shiningpiano.app.domain.Inquiry.InquiryStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface InquiryRepository extends JpaRepository<Inquiry, Long> {
    List<Inquiry> findAllByOrderByCreatedAtDesc();
    List<Inquiry> findByStatus(InquiryStatus status);
}
