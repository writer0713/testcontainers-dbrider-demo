-- JPA(ddl-auto: create)가 만든 테이블을 운영과 동일한 DDL 로 덮어쓴다.
-- defer-datasource-initialization: true 덕분에 이 스크립트는 JPA DDL 이후에 실행된다.

DROP TABLE IF EXISTS shop_order;
DROP TABLE IF EXISTS member;

CREATE TABLE member (
    id            BIGINT       NOT NULL AUTO_INCREMENT,
    email         VARCHAR(100) NOT NULL,
    name          VARCHAR(50)  NOT NULL,
    status        ENUM('ACTIVE','DORMANT','WITHDRAWN') NOT NULL DEFAULT 'ACTIVE',
    created_at    DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    UNIQUE KEY uk_member_email (email)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE shop_order (
    id            BIGINT       NOT NULL AUTO_INCREMENT,
    member_id     BIGINT       NOT NULL,
    amount        INT          NOT NULL,
    ordered_at    DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    KEY idx_order_member (member_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
