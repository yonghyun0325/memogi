# Memogi

Spring Boot와 JPA를 활용하여 메모를 생성, 조회, 수정, 삭제(CRUD)할 수 있는 REST API 프로젝트입니다.

---

# 프로젝트 소개

Memogi는 Spring Boot와 Spring Data JPA를 기반으로 구현한 메모 관리 애플리케이션입니다.

JPA를 활용하여 데이터베이스와 객체를 매핑하고, 계층형 아키텍처(Controller-Service-Repository)를 적용하여 메모의 생성(Create), 조회(Read), 수정(Update), 삭제(Delete) 기능을 구현하였습니다.

본 프로젝트를 통해 REST API 설계와 JPA의 기본적인 사용 방법을 학습하는 것을 목표로 하였습니다.

---

# 기술 스택

* Java 21
* Spring Boot
* Spring Data JPA
* Hibernate
* MySQL
* Gradle
* Lombok

---

# 프로젝트 구조

```text
src
 ├── controller
 ├── service
 ├── repository
 ├── entity
 ├── dto
 └── resources
```

---

# 주요 기능

## 메모 등록

```http
POST /memogi
```

새로운 메모를 등록합니다.

---

## 메모 전체 조회

```http
GET /memogi
```

등록된 모든 메모를 조회합니다.

---

## 메모 단건 조회

```http
GET /memogi/{id}
```

ID를 이용하여 특정 메모를 조회합니다.

---

## 메모 수정

```http
PUT /memogi/{id}
```

기존 메모를 수정합니다.

---

## 메모 삭제

```http
DELETE /memogi/{id}
```

메모를 삭제합니다.

---

# 데이터베이스

MySQL과 Spring Data JPA를 이용하여 데이터를 관리합니다.

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/memogi
spring.datasource.username=사용자명
spring.datasource.password=비밀번호

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

---

# 실행 방법

### 프로젝트 실행

```bash
./gradlew bootRun
```

또는 IntelliJ IDEA에서 실행 버튼을 눌러 실행할 수 있습니다.

---

# 학습 내용

* Spring Boot 프로젝트 구성
* REST API 설계
* Controller-Service-Repository 계층 분리
* DTO와 Entity 분리
* Spring Data JPA 활용
* CRUD 기능 구현
* MySQL 연동
* Git & GitHub를 활용한 버전 관리

---

# 향후 개선 사항

* Validation 적용
* Global Exception Handler 구현
* 페이징 및 정렬 기능
* 검색 기능 추가
* Swagger(OpenAPI) 적용
* 테스트 코드 작성

---

# 프로젝트 목적

Spring Boot와 JPA를 활용하여 메모 관리 REST API를 구현하고, 객체와 데이터베이스를 매핑하는 ORM(Object Relational Mapping)의 개념을 학습하기 위한 프로젝트입니다. 계층형 아키텍처를 적용하여 유지보수성과 확장성을 고려한 백엔드 개발 방식을 익히는 것을 목표로 개발하였습니다.
