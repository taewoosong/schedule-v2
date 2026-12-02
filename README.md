
# 일정 관리 앱 Develop (Schedule V2)

## 1. 프로젝트 소개

Spring Boot와 JPA를 활용한 개인 일정 관리 REST API 프로젝트입니다.

기존 일정 관리 앱에서 학습한 내용을 기반으로 유저 관리, 회원가입, 로그인 및 인증·인가 기능을 구현하는 것이 목표입니다.

기존 프로젝트에 기능을 추가하는 대신 복습과 개발 역량 향상을 위해 새로운 프로젝트에서 처음부터 구현합니다.

## 2. 개발 환경

- Java
- Spring Boot
- Spring Data JPA
- MySQL
- Gradle
- Lombok
- Postman

## 3. API 명세서

Lv.4 최종 구현 목표를 기준으로 작성하였습니다.

### 일정 관리 API

| 기능 | Method | URL | 성공 상태 코드 | 인증 및 인가 |
|---|---|---|---|---|
| 일정 생성 | POST | /schedules | 201 Created | 로그인 |
| 전체 일정 조회 | GET | /schedules | 200 OK | 로그인 |
| 단건 일정 조회 | GET | /schedules/{id} | 200 OK | 본인 |
| 일정 수정 | PATCH | /schedules/{id} | 200 OK | 본인 |
| 일정 삭제 | DELETE | /schedules/{id} | 204 No Content | 본인 |

### 유저 관리 API

| 기능 | Method | URL | 성공 상태 코드 | 인증 및 인가 |
|---|---|---|---|---|
| 유저 생성 및 회원가입 | POST | /users | 201 Created | 불필요 |
| 전체 유저 조회 | GET | /users | 200 OK | 로그인 |
| 단건 유저 조회 | GET | /users/{userId} | 200 OK | 로그인 |
| 유저 수정 | PATCH | /users/{userId} | 200 OK | 본인 |
| 유저 삭제 | DELETE | /users/{userId} | 204 No Content | 본인 |

### 인증 API

| 기능 | Method | URL | 성공 상태 코드 | 인증 |
|---|---|---|---|---|
| 로그인 | POST | /auth/login | 200 OK | 불필요 |

---

### 일정 생성

POST /schedules

- 일정 제목과 내용을 입력받습니다.
- 일정의 고유 ID는 자동으로 생성합니다.
- 작성자 정보는 로그인 세션을 통해 확인합니다.
- 최초 생성 시 작성일과 수정일은 동일합니다.

Request Body

```json
{
    "title": "Spring 공부",
    "content": "일정 관리 앱 구현하기"
}
```

Response Body

```json
{
    "id": 1,
    "userId": 1,
    "title": "Spring 공부",
    "content": "일정 관리 앱 구현하기",
    "createdAt": "2026-12-02T10:00:00",
    "modifiedAt": "2026-12-02T10:00:00"
}
```

### 전체 일정 조회

GET /schedules

- 로그인한 유저가 작성한 전체 일정을 조회합니다.
- 조회 결과는 List 형태로 반환합니다.
- 일정이 존재하지 않는 경우 빈 리스트를 반환합니다.

Request Body

없음

Response Body

```json
[
    {
        "id": 1,
        "userId": 1,
        "title": "Spring 공부",
        "content": "일정 관리 앱 구현하기",
        "createdAt": "2026-12-02T10:00:00",
        "modifiedAt": "2026-12-02T10:00:00"
    },
    {
        "id": 2,
        "userId": 1,
        "title": "Java 복습",
        "content": "객체 지향 프로그래밍 복습하기",
        "createdAt": "2026-12-02T11:00:00",
        "modifiedAt": "2026-12-02T11:00:00"
    }
]
```

### 단건 일정 조회

GET /schedules/{id}

- 일정의 고유 ID를 기준으로 조회합니다.
- 본인이 작성한 일정만 조회할 수 있습니다.
- 일정이 존재하지 않으면 404 Not Found를 반환합니다.

Request Body

없음

Response Body

```json
{
    "id": 1,
    "userId": 1,
    "title": "Spring 공부",
    "content": "일정 관리 앱 구현하기",
    "createdAt": "2026-12-02T10:00:00",
    "modifiedAt": "2026-12-02T10:00:00"
}
```

### 일정 수정

PATCH /schedules/{id}

- 본인이 작성한 일정만 수정할 수 있습니다.
- 제목과 내용을 수정할 수 있습니다.
- 전달하지 않은 필드는 기존 값을 유지합니다.
- 작성일은 유지하고 수정일은 갱신합니다.

Request Body

```json
{
    "title": "Spring 숙련 공부"
}
```

Response Body

```json
{
    "id": 1,
    "userId": 1,
    "title": "Spring 숙련 공부",
    "content": "일정 관리 앱 구현하기",
    "createdAt": "2026-12-02T10:00:00",
    "modifiedAt": "2026-12-02T13:00:00"
}
```

### 일정 삭제

DELETE /schedules/{id}

- 본인이 작성한 일정만 삭제할 수 있습니다.
- 일정이 존재하지 않으면 404 Not Found를 반환합니다.

Request Body

없음

Response

204 No Content (응답 본문 없음)

---

### 유저 생성 및 회원가입

POST /users

- 유저명, 이메일, 비밀번호를 입력받습니다.
- 유저의 고유 ID는 자동으로 생성합니다.
- 비밀번호는 8자 이상이어야 합니다.
- 비밀번호는 응답에서 제외합니다.

Request Body

```json
{
    "userName": "testUser",
    "email": "test@example.com",
    "password": "test1234"
}
```

Response Body

```json
{
    "userId": 1,
    "userName": "testUser",
    "email": "test@example.com",
    "createdAt": "2026-12-02T09:00:00",
    "modifiedAt": "2026-12-02T09:00:00"
}
```

### 전체 유저 조회

GET /users

- 전체 유저 목록을 조회합니다.
- 조회 결과는 List 형태로 반환합니다.
- 개인정보 보호를 위해 이메일과 비밀번호는 응답에서 제외합니다.

Request Body

없음

Response Body

```json
[
    {
        "userId": 1,
        "userName": "testUser",
        "createdAt": "2026-12-02T09:00:00",
        "modifiedAt": "2026-12-02T09:00:00"
    },
    {
        "userId": 2,
        "userName": "secondUser",
        "createdAt": "2026-12-02T09:30:00",
        "modifiedAt": "2026-12-02T09:30:00"
    }
]
```

### 단건 유저 조회

GET /users/{userId}

- 유저의 고유 ID를 기준으로 조회합니다.
- 이메일과 비밀번호는 응답에서 제외합니다.
- 유저가 존재하지 않으면 404 Not Found를 반환합니다.

Request Body

없음

Response Body

```json
{
    "userId": 1,
    "userName": "testUser",
    "createdAt": "2026-12-02T09:00:00",
    "modifiedAt": "2026-12-02T09:00:00"
}
```

### 유저 수정

PATCH /users/{userId}

- 로그인한 본인의 정보만 수정할 수 있습니다.
- 현재 비밀번호를 검증한 후 회원정보를 수정합니다.
- 유저명과 이메일을 수정할 수 있습니다.
- 전달하지 않은 수정 대상 필드는 기존 값을 유지합니다.
- 작성일은 유지하고 수정일은 갱신합니다.
- 비밀번호 변경 기능은 일반 회원정보 수정과 분리하여 추가 구현 여부를 결정합니다.

Request Body

```json
{
    "userName": "updatedUser",
    "email": "new@example.com",
    "currentPassword": "test1234"
}
```

Response Body

```json
{
    "userId": 1,
    "userName": "updatedUser",
    "email": "new@example.com",
    "createdAt": "2026-12-02T09:00:00",
    "modifiedAt": "2026-12-02T14:00:00"
}
```

### 유저 삭제

DELETE /users/{userId}

- 로그인한 본인만 삭제할 수 있습니다.
- 유저 삭제 시 해당 유저가 작성한 일정도 함께 삭제합니다.
- 유저가 존재하지 않으면 404 Not Found를 반환합니다.

Request Body

없음

Response

204 No Content (응답 본문 없음)

---

### 로그인

POST /auth/login

- 이메일과 비밀번호를 입력받습니다.
- 이메일과 비밀번호가 일치하는지 확인합니다.
- 로그인 성공 시 Session을 생성하고 Cookie를 통해 세션 ID를 전달합니다.
- 인증 실패 시 401 Unauthorized를 반환합니다.
- 이메일과 비밀번호 중 어떤 정보가 일치하지 않는지 구분하여 노출하지 않습니다.

Request Body

```json
{
    "email": "test@example.com",
    "password": "test1234"
}
```

Response Body

```json
{
    "userId": 1,
    "userName": "testUser"
}
```

로그인 실패 응답 예시

```json
{
    "message": "이메일 또는 비밀번호가 올바르지 않습니다."
}
```

### HTTP 상태 코드

| 상태 코드 | 설명 |
|---|---|
| 200 OK | 요청 성공 |
| 201 Created | 리소스 생성 성공 |
| 204 No Content | 요청 성공 및 응답 본문 없음 |
| 400 Bad Request | 잘못된 요청 데이터 |
| 401 Unauthorized | 인증 실패 또는 인증 필요 |
| 403 Forbidden | 접근 권한 없음 |
| 404 Not Found | 요청한 데이터가 존재하지 않음 |
| 500 Internal Server Error | 서버 내부 오류 |

### API별 주요 예외 상태 코드

| 기능 | 실패 상태 코드 |
|---|---|
| 일정 생성 | 400, 401 |
| 전체 일정 조회 | 401 |
| 단건 일정 조회 | 401, 403, 404 |
| 일정 수정 | 400, 401, 403, 404 |
| 일정 삭제 | 401, 403, 404 |
| 회원가입 | 400 |
| 전체 유저 조회 | 401 |
| 단건 유저 조회 | 401, 404 |
| 유저 수정 | 400, 401, 403, 404 |
| 유저 삭제 | 401, 403, 404 |
| 로그인 | 400, 401 |

## 4. ERD

```mermaid
erDiagram
    users ||--o{ schedules : writes

    users {
        BIGINT user_id PK
        VARCHAR user_name
        VARCHAR email
        VARCHAR password
        DATETIME created_at
        DATETIME modified_at
    }

    schedules {
        BIGINT id PK
        BIGINT user_id FK
        VARCHAR title
        TEXT content
        DATETIME created_at
        DATETIME modified_at
    }
```

- 유저와 일정의 ID는 자동 증가 방식으로 생성합니다.
- 유저와 일정은 1:N 관계를 가집니다.
- 한 명의 유저는 여러 개의 일정을 작성할 수 있습니다.
- 하나의 일정은 한 명의 작성자를 가집니다.
- 일정 테이블에서 유저의 고유 식별자를 외래 키로 관리합니다.
- JPA 연관관계는 단방향으로 구현할 예정입니다.
- 작성일과 수정일은 JPA Auditing으로 관리합니다.
- 유저 삭제 시 해당 유저가 작성한 일정도 함께 삭제합니다.
- 비밀번호는 API 응답에서 제외합니다.

현재 ERD와 API 명세서는 Lv.4 최종 구현 목표를 기준으로 작성하였습니다.

Lv.1에서는 작성 유저명을 직접 관리하고,
Lv.2에서는 작성 유저명 대신 유저 고유 식별자를 사용합니다.

Lv.3에서는 비밀번호 필드와 비밀번호 검증을 추가하며,
Lv.4에서는 Cookie/Session 기반 인증 및 인가 기능을 적용할 예정입니다.

## 5. 구현 진행 상황

### 필수 과제

- [x] Lv.0 API 명세서 및 ERD 작성
- [ ] Lv.1 일정 CRUD
- [ ] Lv.2 유저 CRUD
- [ ] Lv.3 회원가입
- [ ] Lv.4 로그인(인증)

### 도전 과제

- [ ] Lv.5 Validation 및 예외 처리
- [ ] Lv.6 비밀번호 암호화
- [ ] Lv.7 댓글 CRUD
- [ ] Lv.8 일정 페이징 조회
