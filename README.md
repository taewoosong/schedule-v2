# 일정 관리 앱 Develop (Schedule V2)

## 1. 프로젝트 소개

Spring Boot와 JPA를 활용한 개인 일정 관리 REST API 프로젝트입니다.

기존 일정 관리 앱에서 학습한 내용을 기반으로 유저 관리, 회원가입, 로그인 및 인증·인가 기능을 구현하였습니다.

기존 프로젝트에 기능을 추가하는 대신 복습과 개발 역량 향상을 위해 새로운 프로젝트에서 처음부터 구현하였습니다.

추가로 Bean Validation을 활용한 입력값 검증, 공통 예외 처리, BCrypt 비밀번호 암호화, JPA 연관관계를 활용한 댓글 기능 및 일정 페이징 조회를 구현하였습니다.

## 2. 개발 환경

- Java
- Spring Boot
- Spring Data JPA
- MySQL
- Gradle
- Lombok
- Bean Validation
- BCrypt
- Postman

## 3. API 명세서

Lv.0~8 최종 구현 내용을 기준으로 작성하였습니다.

- Base URL: `http://localhost:8080`
- Content-Type: `application/json`
- 인증 방식: Cookie / Session (`JSESSIONID`)

### 일정 관리 API

| 기능 | Method | URL | 성공 상태 코드 | 인증 및 인가 |
|---|---|---|---|---|
| 일정 생성 | POST | /schedules | 201 Created | 로그인 |
| 일정 페이징 조회 | GET | /schedules | 200 OK | 본인 일정 |
| 단건 일정 조회 | GET | /schedules/{id} | 200 OK | 본인 |
| 일정 수정 | PATCH | /schedules/{id} | 200 OK | 본인 및 비밀번호 |
| 일정 삭제 | DELETE | /schedules/{id} | 204 No Content | 본인 및 비밀번호 |

### 유저 관리 API

| 기능 | Method | URL | 성공 상태 코드 | 인증 및 인가 |
|---|---|---|---|---|
| 유저 생성 및 회원가입 | POST | /users | 201 Created | 불필요 |
| 전체 유저 조회 | GET | /users | 200 OK | 로그인 |
| 단건 유저 조회 | GET | /users/{userId} | 200 OK | 로그인 |
| 유저 수정 | PATCH | /users/{userId} | 200 OK | 본인 및 현재 비밀번호 |
| 유저 삭제 | DELETE | /users/{userId} | 204 No Content | 본인 |

### 인증 API

| 기능 | Method | URL | 성공 상태 코드 | 인증 |
|---|---|---|---|---|
| 로그인 | POST | /auth/login | 200 OK | 불필요 |

### 댓글 API

| 기능 | Method | URL | 성공 상태 코드 | 인증 |
|---|---|---|---|---|
| 댓글 생성 | POST | /schedules/{scheduleId}/comments | 201 Created | 로그인 |
| 댓글 전체 조회 | GET | /schedules/{scheduleId}/comments | 200 OK | 로그인 |

---

### 일정 생성

POST /schedules

- 일정 제목, 내용, 비밀번호를 입력받습니다.
- 제목은 최대 10자, 내용은 최대 100자까지 입력할 수 있습니다.
- 비밀번호는 최소 8자 이상이어야 합니다.
- 일정의 고유 ID는 자동으로 생성합니다.
- 작성자 정보는 로그인 세션을 통해 확인합니다.
- 비밀번호는 BCrypt를 사용하여 암호화한 후 저장합니다.
- 최초 생성 시 작성일과 수정일은 동일합니다.

Request Body

```json
{
    "title": "Spring 공부",
    "content": "일정 관리 앱 구현하기",
    "password": "test1234"
}
```

Response Body

```json
{
    "id": 1,
    "userId": 1,
    "title": "Spring 공부",
    "content": "일정 관리 앱 구현하기",
    "createdAt": "2026-12-07T10:00:00",
    "modifiedAt": "2026-12-07T10:00:00"
}
```

### 일정 페이징 조회

GET /schedules?page=0&size=10

- 로그인한 유저가 작성한 일정을 조회합니다.
- Spring Data JPA의 Pageable과 Page를 활용하여 페이지네이션을 구현하였습니다.
- PageRequest를 사용하여 페이지 번호, 크기 및 정렬 조건을 설정합니다.
- 페이지 번호는 0부터 시작합니다.
- 기본 페이지 크기는 10입니다.
- 일정의 수정일을 기준으로 내림차순 정렬합니다.
- 각 일정의 댓글 개수와 일정 작성 유저명을 함께 반환합니다.
- 조회 범위를 초과하거나 일정이 존재하지 않는 경우 빈 content를 반환합니다.
- 페이지 번호가 음수이거나 페이지 크기가 1 미만이면 400 Bad Request를 반환합니다.

Query Parameter

| 이름 | 타입 | 기본값 | 설명 |
|---|---|---|---|
| page | int | 0 | 조회할 페이지 번호 |
| size | int | 10 | 페이지당 일정 개수 |

Request Body

없음

Response Body

```json
{
    "content": [
        {
            "title": "Spring 공부",
            "content": "일정 관리 앱 구현하기",
            "commentCount": 4,
            "createdAt": "2026-12-07T10:00:00",
            "modifiedAt": "2026-12-07T14:00:00",
            "userName": "testUser"
        }
    ],
    "empty": false,
    "first": true,
    "last": true,
    "number": 0,
    "numberOfElements": 1,
    "pageable": {
        "offset": 0,
        "pageNumber": 0,
        "pageSize": 10,
        "paged": true,
        "sort": {
            "empty": false,
            "sorted": true,
            "unsorted": false
        },
        "unpaged": false
    },
    "size": 10,
    "sort": {
        "empty": false,
        "sorted": true,
        "unsorted": false
    },
    "totalElements": 1,
    "totalPages": 1
}
```

주요 페이징 응답 필드

| 필드 | 설명 |
|---|---|
| content | 현재 페이지의 일정 목록 |
| number | 현재 페이지 번호 |
| size | 페이지 크기 |
| numberOfElements | 현재 페이지의 일정 개수 |
| totalElements | 전체 일정 개수 |
| totalPages | 전체 페이지 수 |
| first | 첫 번째 페이지 여부 |
| last | 마지막 페이지 여부 |
| empty | 현재 페이지가 비어 있는지 여부 |

### 단건 일정 조회

GET /schedules/{id}

- 일정의 고유 ID를 기준으로 조회합니다.
- 본인이 작성한 일정만 조회할 수 있습니다.
- 다른 유저의 일정을 조회하면 403 Forbidden을 반환합니다.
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
    "createdAt": "2026-12-07T10:00:00",
    "modifiedAt": "2026-12-07T10:00:00"
}
```

### 일정 수정

PATCH /schedules/{id}

- 본인이 작성한 일정만 수정할 수 있습니다.
- 일정의 비밀번호를 검증한 후 수정합니다.
- 제목과 내용을 수정할 수 있습니다.
- 전달하지 않은 수정 대상 필드는 기존 값을 유지합니다.
- 작성일은 유지하고 변경된 일정의 수정일은 갱신합니다.
- 비밀번호가 일치하지 않으면 403 Forbidden을 반환합니다.

Request Body

```json
{
    "title": "Spring 복습",
    "password": "test1234"
}
```

Response Body

```json
{
    "id": 1,
    "userId": 1,
    "title": "Spring 복습",
    "content": "일정 관리 앱 구현하기",
    "createdAt": "2026-12-07T10:00:00",
    "modifiedAt": "2026-12-07T14:00:00"
}
```

### 일정 삭제

DELETE /schedules/{id}

- 본인이 작성한 일정만 삭제할 수 있습니다.
- 일정의 비밀번호를 검증한 후 삭제합니다.
- 해당 일정에 등록된 모든 댓글을 먼저 삭제합니다.
- 댓글 삭제 이후 일정을 삭제합니다.
- 다른 일정에 등록된 댓글은 유지합니다.
- 일정이 존재하지 않으면 404 Not Found를 반환합니다.

Request Body

```json
{
    "password": "test1234"
}
```

Response

204 No Content (응답 본문 없음)

---

### 유저 생성 및 회원가입

POST /users

- 유저명, 이메일, 비밀번호를 입력받습니다.
- 유저의 고유 ID는 자동으로 생성합니다.
- 이메일 형식을 검증합니다.
- 중복된 이메일은 사용할 수 없습니다.
- 비밀번호는 8자 이상이어야 합니다.
- 비밀번호는 BCrypt를 사용하여 암호화한 후 저장합니다.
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
    "createdAt": "2026-12-07T09:00:00",
    "modifiedAt": "2026-12-07T09:00:00"
}
```

### 전체 유저 조회

GET /users

- 로그인한 유저만 전체 유저 목록을 조회할 수 있습니다.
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
        "createdAt": "2026-12-07T09:00:00",
        "modifiedAt": "2026-12-07T09:00:00"
    },
    {
        "userId": 2,
        "userName": "secondUser",
        "createdAt": "2026-12-07T09:30:00",
        "modifiedAt": "2026-12-07T09:30:00"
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
    "createdAt": "2026-12-07T09:00:00",
    "modifiedAt": "2026-12-07T09:00:00"
}
```

### 유저 수정

PATCH /users/{userId}

- 로그인한 본인의 정보만 수정할 수 있습니다.
- 현재 비밀번호를 검증한 후 회원정보를 수정합니다.
- 유저명과 이메일을 수정할 수 있습니다.
- 다른 유저가 사용 중인 이메일로 변경할 수 없습니다.
- 전달하지 않은 수정 대상 필드는 기존 값을 유지합니다.
- 작성일은 유지하고 변경된 정보의 수정일은 갱신합니다.
- 비밀번호 변경 기능은 구현 범위에 포함하지 않았습니다.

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
    "createdAt": "2026-12-07T09:00:00",
    "modifiedAt": "2026-12-07T14:00:00"
}
```

### 유저 삭제

DELETE /users/{userId}

- 로그인한 본인만 삭제할 수 있습니다.
- 해당 유저가 작성한 모든 댓글을 삭제합니다.
- 해당 유저가 작성한 일정에 등록된 다른 유저의 댓글도 삭제합니다.
- 연관 댓글 삭제 후 해당 유저가 작성한 모든 일정을 삭제합니다.
- 마지막으로 유저 정보를 삭제합니다.
- 다른 유저의 일정 및 삭제 대상과 관련 없는 댓글은 유지합니다.
- 유저가 존재하지 않으면 404 Not Found를 반환합니다.

Request Body

없음

Response

204 No Content (응답 본문 없음)

---

### 로그인

POST /auth/login

- 이메일과 비밀번호를 입력받습니다.
- 이메일을 기준으로 유저 정보를 조회합니다.
- BCrypt를 활용하여 입력한 비밀번호와 저장된 암호화 비밀번호를 비교합니다.
- 로그인 성공 시 Session에 유저 고유 식별자를 저장합니다.
- Cookie를 통해 세션 ID를 관리합니다.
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

---

### 댓글 생성

POST /schedules/{scheduleId}/comments

- 로그인한 유저만 댓글을 작성할 수 있습니다.
- 일정의 고유 ID를 기준으로 댓글을 작성합니다.
- 다른 유저가 작성한 일정에도 댓글을 작성할 수 있습니다.
- 댓글 내용은 최대 50자까지 입력할 수 있습니다.
- 공백 또는 내용이 없는 댓글은 작성할 수 없습니다.
- 댓글 작성자는 로그인 세션을 통해 확인합니다.
- 댓글의 작성일과 수정일은 JPA Auditing으로 관리합니다.

Request Body

```json
{
    "comment": "좋은 일정이네요!"
}
```

Response Body

```json
{
    "id": 1,
    "userId": 2,
    "scheduleId": 1,
    "comment": "좋은 일정이네요!",
    "createdAt": "2026-12-07T15:00:00",
    "modifiedAt": "2026-12-07T15:00:00"
}
```

### 댓글 전체 조회

GET /schedules/{scheduleId}/comments

- 로그인한 유저만 댓글을 조회할 수 있습니다.
- 해당 일정에 등록된 모든 댓글을 조회합니다.
- 댓글 작성자의 고유 ID와 일정의 고유 ID를 함께 반환합니다.
- 조회 결과는 List 형태로 반환합니다.
- 댓글이 존재하지 않는 경우 빈 리스트를 반환합니다.
- 일정이 존재하지 않으면 404 Not Found를 반환합니다.

Request Body

없음

Response Body

```json
[
    {
        "id": 1,
        "userId": 2,
        "scheduleId": 1,
        "comment": "좋은 일정이네요!",
        "createdAt": "2026-12-07T15:00:00",
        "modifiedAt": "2026-12-07T15:00:00"
    },
    {
        "id": 2,
        "userId": 1,
        "scheduleId": 1,
        "comment": "감사합니다.",
        "createdAt": "2026-12-07T15:10:00",
        "modifiedAt": "2026-12-07T15:10:00"
    }
]
```

---

### 입력값 검증

Bean Validation을 활용하여 Request DTO의 입력값을 검증합니다.

| 검증 대상 | 검증 조건 |
|---|---|
| 유저명 | 회원가입 시 필수, 공백 불가 |
| 이메일 | 회원가입 및 로그인 시 필수, 이메일 형식 검증 |
| 비밀번호 | 필수, 최소 8자 |
| 일정 제목 | 생성 시 필수, 최대 10자 |
| 일정 내용 | 생성 시 필수, 최대 100자 |
| 댓글 내용 | 필수, 최대 50자 |
| 페이지 번호 | 0 이상 |
| 페이지 크기 | 1 이상, 기본값 10 |

- 일정 및 유저 정보 수정 시 전달하지 않은 수정 대상 필드는 기존 값을 유지합니다.
- 이메일 중복 여부는 Service 계층에서 검증합니다.
- 데이터베이스의 이메일 컬럼에는 UNIQUE 제약 조건을 적용하였습니다.
- 페이지 번호와 크기는 Controller에서 검증합니다.

### 예외 처리

@RestControllerAdvice와 @ExceptionHandler를 활용하여 공통 예외 처리를 구현하였습니다.

- MethodArgumentNotValidException을 처리하여 입력값 검증 실패 시 400 Bad Request를 반환합니다.
- ServiceException을 직접 정의하여 상황에 맞는 HTTP 상태 코드와 예외 메시지를 반환합니다.

입력값 검증 실패 응답 예시

```json
{
    "comment": "댓글은 최대 50자 입니다."
}
```

권한 검증 실패 응답 예시

```json
{
    "message": "삭제 권한이 없습니다."
}
```

### HTTP 상태 코드

| 상태 코드 | 설명 |
|---|---|
| 200 OK | 조회, 수정 및 로그인 성공 |
| 201 Created | 리소스 생성 성공 |
| 204 No Content | 삭제 성공 및 응답 본문 없음 |
| 400 Bad Request | 잘못된 요청 데이터 및 입력값 검증 실패 |
| 401 Unauthorized | 인증 실패 또는 인증 필요 |
| 403 Forbidden | 접근 권한 부족 또는 비밀번호 불일치 |
| 404 Not Found | 요청한 데이터가 존재하지 않음 |
| 409 Conflict | 이메일 중복 |
| 500 Internal Server Error | 서버 내부 오류 |

### API별 주요 예외 상태 코드

| 기능 | 실패 상태 코드 |
|---|---|
| 일정 생성 | 400, 401, 404 |
| 일정 페이징 조회 | 400, 401 |
| 단건 일정 조회 | 401, 403, 404 |
| 일정 수정 | 400, 401, 403, 404 |
| 일정 삭제 | 400, 401, 403, 404 |
| 회원가입 | 400, 409 |
| 전체 유저 조회 | 401 |
| 단건 유저 조회 | 401, 404 |
| 유저 수정 | 400, 401, 403, 404, 409 |
| 유저 삭제 | 401, 403, 404 |
| 로그인 | 400, 401 |
| 댓글 생성 | 400, 401, 404 |
| 댓글 전체 조회 | 401, 404 |

## 4. ERD

```mermaid
erDiagram
    users ||--o{ schedules : writes
    users ||--o{ comments : writes
    schedules ||--o{ comments : contains

    users {
        BIGINT user_id PK
        VARCHAR user_name
        VARCHAR email UK
        VARCHAR password
        DATETIME created_at
        DATETIME modified_at
    }

    schedules {
        BIGINT id PK
        BIGINT user_id FK
        VARCHAR title
        VARCHAR content
        VARCHAR password
        DATETIME created_at
        DATETIME modified_at
    }

    comments {
        BIGINT id PK
        BIGINT user_id FK
        BIGINT schedule_id FK
        VARCHAR comment
        DATETIME created_at
        DATETIME modified_at
    }
```

### 연관관계 설계

- 유저, 일정, 댓글의 ID는 자동 증가 방식으로 생성합니다.
- 유저와 일정은 1:N 관계를 가집니다.
- 유저와 댓글은 1:N 관계를 가집니다.
- 일정과 댓글은 1:N 관계를 가집니다.
- 한 명의 유저는 여러 개의 일정과 댓글을 작성할 수 있습니다.
- 하나의 일정에는 여러 개의 댓글이 등록될 수 있습니다.
- JPA의 @ManyToOne을 활용하여 단방향 연관관계를 구현하였습니다.
- FetchType.LAZY를 적용하여 지연 로딩을 사용합니다.
- 작성일과 수정일은 JPA Auditing을 활용하여 관리합니다.
- 이메일은 UNIQUE 제약 조건을 적용하였습니다.
- 유저 및 일정의 비밀번호는 BCrypt로 암호화하여 저장하며 API 응답에서 제외합니다.

### 연관 데이터 삭제

Service 계층에서 직접 연관 데이터의 삭제 순서를 관리하였습니다.

일정 삭제 시

```text
해당 일정의 댓글 삭제
        ↓
일정 삭제
```

유저 삭제 시

```text
해당 유저가 작성한 댓글 삭제
        ↓
해당 유저의 일정에 등록된 댓글 삭제
        ↓
해당 유저의 일정 삭제
        ↓
유저 삭제
```

@Transactional을 적용하여 연관 데이터 삭제 과정에서 오류가 발생하면 변경 사항을 롤백할 수 있도록 구현하였습니다.

또한 유저 삭제 과정에서 일정별 반복문을 사용하지 않고 JPA 쿼리 메서드의 연관관계를 활용하여 삭제 대상 댓글을 조회하도록 구현하였습니다.

## 5. 구현 진행 상황

### 필수 과제

- [x] Lv.0 API 명세서 및 ERD 작성
- [x] Lv.1 일정 CRUD
- [x] Lv.2 유저 CRUD
- [x] Lv.3 회원가입
- [x] Lv.4 로그인(인증)

### 도전 과제

- [x] Lv.5 Validation 및 예외 처리
- [x] Lv.6 비밀번호 암호화
- [x] Lv.7 댓글 CRUD (댓글 생성 및 전체 조회)
- [x] Lv.8 일정 페이징 조회

### 구현 및 테스트 결과

Postman과 MySQL을 활용하여 각 기능의 정상 동작, 예외 응답 및 데이터 저장 여부를 확인하였습니다.

- 일정 및 유저 CRUD 검증
- Session 기반 로그인 및 접근 권한 검증
- 이메일 중복 및 입력값 검증
- BCrypt 비밀번호 암호화 및 일치 여부 검증
- 댓글 생성 및 일정별 전체 조회 검증
- 일정 삭제 시 연관 댓글 삭제 검증
- 유저 삭제 시 연관 일정 및 댓글 삭제 검증
- 다른 유저의 데이터 유지 여부 확인
- 페이지 번호 및 크기에 따른 일정 조회 검증
- 일정별 댓글 개수 검증
- 수정일 기준 내림차순 정렬 검증
- 잘못된 페이징 요청에 대한 400 응답 검증

필수 과제와 도전 과제 Lv.0~8의 기능 구현 및 Postman 테스트를 완료하였습니다.
