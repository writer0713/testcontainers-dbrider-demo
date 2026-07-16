# testcontainers-dbrider-demo

블로그 글 [Testcontainers + Database Rider로 실전 DB 통합 테스트 구축하기]의 **실행 가능한 예제 프로젝트**.

`shop` 도메인(회원 `member` / 주문 `shop_order`)에 대해 Testcontainers(진짜 MySQL) + DBRider(YAML 데이터셋) 조합으로 리포지토리 통합 테스트를 돌린다.

## 요구 사항

- JDK 17+
- **Docker 데몬 실행 중** (Testcontainers가 MySQL 컨테이너를 띄운다)

## 실행

```bash
./gradlew test
```

첫 실행은 Gradle 배포판 + 의존성 다운로드 + MySQL 이미지 pull 때문에 다소 걸린다. 이후엔 수 초 내로 끝난다.

성공하면 5개 테스트가 통과한다:

```
MemberRepositoryIT > DORMANT 상태 회원만 조회된다() PASSED
MemberRepositoryIT > 이메일로 회원을 찾는다() PASSED
MemberRepositoryIT > 존재하지 않는 이메일은 null 을 반환한다() PASSED
ShopOrderRepositoryIT > 특정 회원의 주문만 주문시각 오름차순으로 조회된다() PASSED
ShopOrderRepositoryIT > 주문이 없는 회원은 빈 리스트를 반환한다() PASSED
```

## 구조

```
src/main/kotlin/com/example/shop/
├── ShopApplication.kt
├── member/{Member, MemberStatus, MemberRepository}.kt
└── order/{ShopOrder, ShopOrderRepository}.kt

src/test/kotlin/com/example/shop/
├── annotation/ShopIntegrationTest.kt        # @SpringBootTest + @DBRider + @Transactional 메타 애노테이션
├── member/MemberRepositoryIT.kt
└── order/ShopOrderRepositoryIT.kt

src/test/resources/
├── application.yaml                          # Testcontainers JDBC URL(jdbc:tc:mysql) + 스키마 초기화 설정
├── schema-test.sql                           # JPA 생성 스키마 위에 덮어쓰는 운영 DDL
├── dbunit.yml                                # DBUnit 전역 설정 (LOWERCASE 전략 등)
├── mysql_conf_override/my.cnf                # 컨테이너 charset 오버라이드 (utf8mb4)
└── datasets/                                 # DBRider @DataSet 시드용 YAML
    ├── member/member-repository-it.yml
    └── order/shop-order-repository-it.yml
```

## 핵심 포인트 (블로그와의 연결)

- **컨테이너 자동 기동**: `application.yaml`의 `spring.datasource.url = jdbc:tc:mysql:8.0.31://...` 한 줄. `@Container` 코드가 없다.
  - ⚠️ URL은 반드시 **최상위 `spring.datasource.url`**에 둔다. `hikari.jdbc-url`에만 두면 `Failed to determine suitable jdbc url`로 실패한다.
- **스키마**: `ddl-auto: create`로 JPA가 전체 테이블을 만든 뒤, `defer-datasource-initialization: true` 덕에 `schema-test.sql`이 그 뒤에 실행되어 운영 DDL로 덮어쓴다.
- **DBUnit 대소문자 함정**: `dbunit.yml`의 `caseInsensitiveStrategy: LOWERCASE`가 없으면 `table 'MEMBER' does not exist` 에러.
- **given은 `@DataSet`(YAML), then은 `assertThat`**. (`@ExpectedDataSet`은 이 데모에서 미사용 — 블로그 부록 참고)
