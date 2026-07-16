package com.example.shop.annotation

import com.github.database.rider.junit5.api.DBRider
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.test.context.TestConstructor
import org.springframework.transaction.annotation.Transactional

/**
 * 통합 테스트 공통 메타 애노테이션.
 *
 * @SpringBootTest + @DBRider + @Transactional 을 하나로 묶어 매 테스트마다 반복하지 않게 한다.
 * 설정이 동일하면 스프링 컨텍스트가 재사용되어 테스트 속도도 향상된다.
 */
@Target(AnnotationTarget.ANNOTATION_CLASS, AnnotationTarget.CLASS)
@Retention(AnnotationRetention.RUNTIME)
@SpringBootTest
@TestConstructor(autowireMode = TestConstructor.AutowireMode.ALL) // 생성자 주입 허용
@Transactional // 각 테스트 후 롤백 → 테스트 격리
@DBRider // DBRider JUnit5 익스텐션 활성화
annotation class ShopIntegrationTest
