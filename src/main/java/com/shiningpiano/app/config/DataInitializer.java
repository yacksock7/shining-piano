package com.shiningpiano.app.config;

import com.shiningpiano.app.domain.Branch;
import com.shiningpiano.app.domain.Program;
import com.shiningpiano.app.domain.Program.ProgramLevel;
import com.shiningpiano.app.domain.Review;
import com.shiningpiano.app.repository.BranchRepository;
import com.shiningpiano.app.repository.ProgramRepository;
import com.shiningpiano.app.repository.ReviewRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Slf4j
@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final ProgramRepository programRepository;
    private final BranchRepository branchRepository;
    private final ReviewRepository reviewRepository;

    @Override
    public void run(String... args) {
        initPrograms();
        initBranches();
        initReviews();
    }

    private void initPrograms() {
        if (programRepository.count() > 0) return;

        log.info("Initializing sample programs...");

        programRepository.saveAll(List.of(
                Program.builder()
                        .name("입문반")
                        .level(ProgramLevel.BEGINNER)
                        .description("피아노를 처음 접하는 분들을 위한 기초 과정입니다. 올바른 자세와 기본 음악 이론부터 시작하여 간단한 곡 연주까지 배울 수 있습니다.")
                        .targetAudience("피아노 입문자, 어린이, 성인 초보자")
                        .duration("3개월")
                        .features(List.of("기초 음악 이론", "올바른 연주 자세", "기본 스케일 연습", "간단한 동요 및 팝송 연주"))
                        .displayOrder(1)
                        .build(),
                Program.builder()
                        .name("기본반")
                        .level(ProgramLevel.INTERMEDIATE)
                        .description("기초를 마스터한 분들을 위한 중급 과정입니다. 다양한 장르의 곡을 연주하며 표현력과 테크닉을 향상시킵니다.")
                        .targetAudience("기초 과정 수료자, 피아노 경험 1년 이상")
                        .duration("6개월")
                        .features(List.of("클래식 명곡 연주", "코드 반주법", "페달 테크닉", "앙상블 수업"))
                        .displayOrder(2)
                        .build(),
                Program.builder()
                        .name("심화반")
                        .level(ProgramLevel.ADVANCED)
                        .description("전문적인 연주 실력을 갖추고자 하는 분들을 위한 고급 과정입니다. 콩쿠르 준비 및 전문 연주자 양성을 목표로 합니다.")
                        .targetAudience("중급 과정 수료자, 음대 입시생, 전문 연주 희망자")
                        .duration("12개월")
                        .features(List.of("고급 테크닉 훈련", "콩쿠르 대비 레슨", "무대 연주 경험", "음악 해석 및 표현"))
                        .displayOrder(3)
                        .build()
        ));
    }

    private void initBranches() {
        if (branchRepository.count() > 0) return;

        log.info("Initializing sample branches...");

        branchRepository.saveAll(List.of(
                Branch.builder()
                        .name("강남점")
                        .address("서울특별시 강남구 테헤란로 123")
                        .phone("02-1234-5678")
                        .latitude(37.5012)
                        .longitude(127.0396)
                        .openingHours("평일 10:00-22:00 / 주말 10:00-18:00")
                        .active(true)
                        .build(),
                Branch.builder()
                        .name("홍대점")
                        .address("서울특별시 마포구 와우산로 456")
                        .phone("02-2345-6789")
                        .latitude(37.5563)
                        .longitude(126.9236)
                        .openingHours("평일 11:00-22:00 / 주말 10:00-19:00")
                        .active(true)
                        .build(),
                Branch.builder()
                        .name("판교점")
                        .address("경기도 성남시 분당구 판교역로 789")
                        .phone("031-3456-7890")
                        .latitude(37.3947)
                        .longitude(127.1112)
                        .openingHours("평일 10:00-21:00 / 주말 10:00-17:00")
                        .active(true)
                        .build()
        ));
    }

    private void initReviews() {
        if (reviewRepository.count() > 0) return;

        log.info("Initializing sample reviews...");

        reviewRepository.saveAll(List.of(
                Review.builder()
                        .authorName("김서연")
                        .occupation("직장인")
                        .content("퇴근 후 취미로 시작했는데 어느새 1년이 넘었습니다. 선생님이 정말 친절하시고 제 수준에 맞춰서 가르쳐주셔서 매번 레슨이 기다려져요.")
                        .rating(5)
                        .monthsAttended(14)
                        .build(),
                Review.builder()
                        .authorName("이준혁")
                        .occupation("대학생")
                        .content("음대 입시를 준비하면서 심화반을 수강했습니다. 체계적인 커리큘럼과 실력 있는 선생님 덕분에 원하는 대학에 합격할 수 있었습니다.")
                        .rating(5)
                        .monthsAttended(24)
                        .build(),
                Review.builder()
                        .authorName("박지민")
                        .occupation("학부모")
                        .content("아이가 7살 때부터 다니기 시작했는데 지금은 피아노가 가장 좋은 친구라고 해요. 아이 눈높이에 맞는 수업이라 즐겁게 배우고 있습니다.")
                        .rating(5)
                        .monthsAttended(18)
                        .build()
        ));
    }
}
