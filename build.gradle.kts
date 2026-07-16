plugins {
    id("org.springframework.boot") version "3.3.7"
    id("io.spring.dependency-management") version "1.1.6"

    val kotlinVersion = "1.9.20"
    kotlin("jvm") version kotlinVersion
    kotlin("plugin.spring") version kotlinVersion
    // plugin.jpa 는 @Entity 등에 allopen/noarg 를 자동 적용해 JPA 엔티티를 open/기본생성자 형태로 만들어준다.
    kotlin("plugin.jpa") version kotlinVersion
}

group = "com.example"
version = "1.0.0"
java.sourceCompatibility = JavaVersion.VERSION_17

repositories {
    mavenCentral()
}

dependencies {
    // ------------------ spring ------------------ //
    implementation("org.springframework.boot:spring-boot-starter-data-jpa")
    implementation("org.springframework.boot:spring-boot-starter-web")

    // ------------------ kotlin ------------------ //
    implementation("com.fasterxml.jackson.module:jackson-module-kotlin")
    implementation("org.jetbrains.kotlin:kotlin-reflect")

    // ------------------ db ------------------ //
    runtimeOnly("com.mysql:mysql-connector-j:8.3.0")

    // ------------------ test ------------------ //
    testImplementation("org.springframework.boot:spring-boot-starter-test")

    // DBRider: YAML 데이터셋 기반 DB 시드/검증 (JUnit 5 + Spring)
    testImplementation("com.github.database-rider:rider-spring:1.43.0")
    testImplementation("com.github.database-rider:rider-junit5:1.43.0")

    // Testcontainers: 격리된 MySQL 컨테이너로 통합 테스트 실행
    testImplementation("org.testcontainers:testcontainers:1.20.4")
    testImplementation("org.testcontainers:mysql:1.20.4")
    testImplementation("org.testcontainers:junit-jupiter:1.20.4")
}

kotlin {
    compilerOptions {
        freeCompilerArgs.add("-Xjsr305=strict")
    }
}

tasks.test {
    useJUnitPlatform()
    // 한글 데이터셋/파일명 처리를 위한 인코딩 설정
    jvmArgs("-Dfile.encoding=UTF-8")
    testLogging {
        events("passed", "skipped", "failed")
    }
}
