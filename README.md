# Hoji2 - Spring Boot Backend Base Project

JAVA + Spring Boot 기반 백엔드 베이스 프로젝트

## 기술 스택

### Core
- **Java**: 21 (LTS)
- **Spring Boot**: 3.3.5
- **Gradle**: 8.11 (Groovy DSL)
- **Architecture**: Layered Architecture (계층형 아키텍처)

### Database & ORM
- **H2**: 인메모리 데이터베이스 (개발/테스트용)
- **JPA**: 데이터 액세스
- **QueryDSL**: 타입 안전 쿼리
- **Spring Data JPA**: 레포지토리 추상화

### Message Queue & Cache
- **RabbitMQ**: 메시지 큐
- **Redis**: 캐시 및 세션 저장소

### HTTP Client
- **WebClient**: 비동기 HTTP 클라이언트 (Properties 기반 설정)
- **RestTemplate**: 동기 HTTP 클라이언트 (Properties 기반 설정)

### Logging
- **1라인 로깅**: 터미널 모니터링 최적화
- **Logback**: 로깅 프레임워크

### Documentation
- **SpringDoc OpenAPI**: API 문서화 (Swagger)

### Testing
- **JUnit 5**: 테스트 프레임워크
- **Mockito**: Java Mocking 라이브러리

## 주요 기능

### 1단계 - 핵심 기능
- ✅ Spring Boot + Gradle + Java 프로젝트 구조
- ✅ 공통 응답 구조 (ApiResponse)
- ✅ 전역 Exception Handler (@RestControllerAdvice)
- ✅ H2 + JPA 기본 설정
- ✅ Health Check API

### 2단계 - 고급 기능
- ✅ 요청/응답 로깅 인터셉터 (1라인 로깅)
- ✅ 헤더 컨텍스트 관리 (ThreadLocal 기반)
- ✅ QueryDSL 설정
- ✅ Redis 설정 (선택적)
- ✅ RabbitMQ 설정 (선택적)
- ✅ WebClient 및 RestTemplate 설정 (Properties 기반)
- ✅ Logback 설정 (파일 로깅, 로테이션)
- ✅ 예제 도메인 (User CRUD API)
- ✅ 테스트 코드

### 3단계 - 상용 서비스 운영 기능
- ✅ JPA Auditing (BaseEntity)
- ✅ 커스텀 메트릭 수집 (Micrometer + Prometheus)
- ✅ 멀티 인스턴스 메트릭 관리
- ✅ 비동기 처리 (Async)
- ✅ CORS 설정
- ✅ Graceful Shutdown
- ✅ 유틸리티 (DateTimeUtils, JsonUtils)
- ✅ Swagger 커스터마이징

## 프로젝트 구조 (Layered Architecture)

```
src/main/java/com/hoji2/
├── Hoji2Application.java          # 애플리케이션 진입점
│
├── controller/                     # 🔵 Presentation Layer (프레젠테이션 계층)
│   └── UserController.java         # REST API 컨트롤러
│
├── service/                        # 🟢 Business Logic Layer (비즈니스 로직 계층)
│   ├── UserService.java            # Service 인터페이스
│   └── impl/                       # Service 구현체
│       └── UserServiceImpl.java    # 비즈니스 로직 구현
│
├── repository/                     # 🟡 Data Access Layer (데이터 접근 계층)
│   └── UserRepository.java         # JPA Repository
│
├── entity/                         # 🟤 Domain Model (도메인 모델)
│   ├── User.java                   # User 엔티티
│   └── common/                     # 공통 엔티티
│       └── BaseEntity.java         # 베이스 엔티티 (Auditing)
│
├── dto/                           # Data Transfer Objects
│   ├── request/                   # 요청 DTO
│   │   ├── UserCreateRequest.java
│   │   └── UserUpdateRequest.java
│   └── response/                  # 응답 DTO
│       └── UserResponse.java
│
├── common/                         # 공통 모듈 (Infrastructure)
│   ├── dto/                       # 공통 DTO
│   │   ├── ApiResponse.java       # API 응답 구조
│   │   └── ResultCode.java        # 응답 코드 정의
│   ├── exception/                 # 예외 관리
│   │   ├── BusinessException.java           # 비즈니스 예외
│   │   └── GlobalExceptionHandler.java      # 전역 예외 처리
│   ├── logging/                   # 로깅
│   │   ├── LoggingInterceptor.java
│   │   └── RequestResponseCachingFilter.java
│   ├── context/                   # 컨텍스트 관리
│   │   ├── RequestContext.java
│   │   └── RequestContextInterceptor.java
│   ├── metrics/                   # 메트릭
│   │   ├── CustomMetrics.java
│   │   └── MetricsInterceptor.java
│   ├── health/                    # 헬스 체크
│   │   └── CustomHealthIndicator.java
│   └── util/                      # 유틸리티
│       ├── DateTimeUtils.java
│       └── JsonUtils.java
│
└── config/                        # 설정 (Infrastructure)
    ├── JpaConfig.java
    ├── AuditConfig.java
    ├── QueryDslConfig.java
    ├── WebClientConfig.java
    ├── RestTemplateConfig.java
    ├── WebMvcConfig.java
    ├── MetricsConfig.java
    ├── AsyncConfig.java
    ├── CorsConfig.java
    ├── SwaggerConfig.java
    └── properties/
        ├── LoggingProperties.java
        └── HttpClientProperties.java
```

## Layered Architecture (계층형 아키텍처)

### 아키텍처 개요

이 프로젝트는 **Layered Architecture (계층형 아키텍처)**를 적용하여 각 계층의 책임을 명확히 분리하고 유지보수성을 높였습니다.

```
                    ┌─────────────────────────────┐
                    │   Presentation Layer        │
                    │   (프레젠테이션 계층)           │
                    │  - Controllers               │
                    │  - REST API Endpoints        │
                    └──────────┬──────────────────┘
                               │
                    ┌──────────▼──────────────────┐
                    │   Business Logic Layer      │
                    │   (비즈니스 로직 계층)          │
                    │  - Services (Interface)     │
                    │  - Service Implementations  │
                    │  - Business Rules           │
                    └──────────┬──────────────────┘
                               │
                    ┌──────────▼──────────────────┐
                    │   Data Access Layer         │
                    │   (데이터 접근 계층)            │
                    │  - Repositories             │
                    │  - JPA/QueryDSL             │
                    └──────────┬──────────────────┘
                               │
                    ┌──────────▼──────────────────┐
                    │   Domain Model              │
                    │   (도메인 모델)                │
                    │  - Entities                 │
                    │  - Value Objects            │
                    └─────────────────────────────┘
```

### 레이어별 책임

#### 1. Presentation Layer (🔵 프레젠테이션 계층)
- **위치**: `controller/`
- **책임**: HTTP 요청/응답 처리, DTO 변환, 입력 검증
- **의존성**: Service Layer에 의존
- **구성요소**:
  - `*Controller.java`: REST API 컨트롤러
  - 요청 매핑, 응답 반환, 예외 처리

#### 2. Business Logic Layer (🟢 비즈니스 로직 계층)
- **위치**: `service/`, `service/impl/`
- **책임**: 비즈니스 로직 구현, 트랜잭션 관리, 도메인 규칙 적용
- **의존성**: Repository Layer에 의존
- **구성요소**:
  - `*Service.java`: 서비스 인터페이스
  - `*ServiceImpl.java`: 서비스 구현체
  - 비즈니스 규칙 검증 및 처리

#### 3. Data Access Layer (🟡 데이터 접근 계층)
- **위치**: `repository/`
- **책임**: 데이터베이스 CRUD 작업, 쿼리 실행
- **의존성**: Entity Layer에 의존
- **구성요소**:
  - `*Repository.java`: JPA Repository 인터페이스
  - Spring Data JPA를 통한 데이터 액세스

#### 4. Domain Model (🟤 도메인 모델)
- **위치**: `entity/`
- **책임**: 도메인 객체 정의, 비즈니스 상태 관리
- **의존성**: 외부 레이어에 의존하지 않음
- **구성요소**:
  - `*Entity.java`: JPA 엔티티
  - `BaseEntity.java`: 공통 엔티티 (Auditing)

### 계층형 아키텍처의 장점

✅ **단순성**: 직관적이고 이해하기 쉬운 구조
✅ **명확한 분리**: 각 계층의 책임이 명확하게 구분됨
✅ **유지보수성**: 계층별로 독립적인 수정 가능
✅ **테스트 용이성**: 각 계층을 독립적으로 테스트 가능
✅ **널리 사용됨**: 업계 표준으로 많은 개발자들에게 친숙함
✅ **빠른 개발**: 복잡한 추상화 없이 빠르게 개발 가능

### 구현 예시

```java
// 1. Entity: 도메인 모델
@Entity
@Table(name = "users")
public class User extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String username;

    @Column(nullable = false)
    private String email;

    // 도메인 로직
    public void update(String email, String name) {
        this.email = email;
        this.name = name;
    }
}

// 2. Repository: 데이터 접근
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);
    boolean existsByEmail(String email);
}

// 3. Service: 비즈니스 로직
@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;

    @Transactional
    @Override
    public User createUser(String username, String email, String name) {
        // 비즈니스 규칙 검증
        if (userRepository.existsByEmail(email)) {
            throw new BusinessException("Email already exists");
        }

        // 엔티티 생성 및 저장
        User user = User.builder()
                .username(username)
                .email(email)
                .name(name)
                .build();
        return userRepository.save(user);
    }
}

// 4. Controller: 프레젠테이션
@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @PostMapping
    public ApiResponse<UserResponse> createUser(@Valid @RequestBody UserCreateRequest request) {
        User user = userService.createUser(
            request.getUsername(),
            request.getEmail(),
            request.getName()
        );
        return ApiResponse.success(UserResponse.from(user));
    }
}
```

## 빌드 및 실행

### 요구사항
- JDK 21 이상

### 빌드
```bash
./gradlew build
```

### 테스트
```bash
./gradlew test
```

### 실행

#### 기본 실행 (기본 프로파일)
```bash
./gradlew bootRun
```

#### 환경별 실행
```bash
# Local 환경
./gradlew bootRun --args='--spring.profiles.active=local'

# Dev 환경
./gradlew bootRun --args='--spring.profiles.active=dev'

# Prod 환경
./gradlew bootRun --args='--spring.profiles.active=prod'
```

#### JAR 실행
```bash
# 빌드
./gradlew build

# 환경별 실행
java -jar build/libs/hoji-0.0.1-SNAPSHOT.jar --spring.profiles.active=local
java -jar build/libs/hoji-0.0.1-SNAPSHOT.jar --spring.profiles.active=dev
java -jar build/libs/hoji-0.0.1-SNAPSHOT.jar --spring.profiles.active=prod
```

## API 문서

애플리케이션 실행 후 다음 URL에서 API 문서를 확인할 수 있습니다:

- Swagger UI: http://localhost:8080/swagger-ui.html
- OpenAPI Spec: http://localhost:8080/v3/api-docs

## API 엔드포인트

### Health Check (Actuator)
```
GET /actuator/health              # 전체 헬스 체크
GET /actuator/health/liveness     # Kubernetes Liveness Probe
GET /actuator/health/readiness    # Kubernetes Readiness Probe
```

응답 예시:
```json
{
  "status": "UP",
  "components": {
    "custom": {
      "status": "UP",
      "details": {
        "application": "hoji2",
        "status": "healthy",
        "timestamp": "2024-01-01T00:00:00"
      }
    },
    "db": {
      "status": "UP"
    }
  }
}
```

### User API
```
POST   /api/v1/users              # 사용자 생성
GET    /api/v1/users              # 사용자 목록 조회
GET    /api/v1/users/{id}         # 사용자 조회
PUT    /api/v1/users/{id}         # 사용자 수정
DELETE /api/v1/users/{id}         # 사용자 삭제
```

### Actuator (기타)
```
GET /actuator/info                # 애플리케이션 정보
GET /actuator/metrics             # 메트릭
GET /actuator/prometheus          # Prometheus 메트릭
```

**참고**: Actuator 엔드포인트 노출은 환경별로 다릅니다.
- Local: 모든 엔드포인트 노출
- Dev: health, info, metrics, prometheus, env, loggers
- Prod: health, info, metrics, prometheus (최소)

## H2 Console

H2 콘솔 접근 (환경별로 다름):

**Local/Dev 환경**:
- URL: http://localhost:8080/h2-console
- JDBC URL: `jdbc:h2:mem:hoji`
- Username: `sa`
- Password: (비어있음)

**Prod 환경**: 보안을 위해 비활성화됨

## 환경별 설정

### 프로파일 구성

프로젝트는 다음 환경별 설정 파일을 제공합니다:

| 파일 | 환경 | 설명 |
|------|------|------|
| `application.yml` | 공통 | 모든 환경에서 사용하는 기본 설정 |
| `application-local.yml` | Local | 로컬 개발 환경 (H2 콘솔, 상세 로깅, 전체 스택트레이스) |
| `application-dev.yml` | Dev | 개발 서버 (H2 콘솔, 적당한 로깅) |
| `application-prod.yml` | Prod | 운영 서버 (보안 강화, 최소 로깅, 에러 정보 비노출) |

### HTTP Client 설정 (Properties 기반)

HTTP Client 타임아웃 값을 `application.yml`에서 관리합니다:

```yaml
hoji:
  http-client:
    web-client:
      max-connections: 100
      max-idle-time-seconds: 20
      max-life-time-seconds: 60
      pending-acquire-timeout-seconds: 60
      evict-in-background-seconds: 120
      response-timeout-seconds: 30
    rest-template:
      connect-timeout-seconds: 5
      read-timeout-seconds: 30
```

### 환경별 주요 차이점

#### Local 환경
- H2 콘솔: 활성화
- 로깅 레벨: DEBUG (상세)
- SQL 로깅: 콘솔 출력
- 에러 스택트레이스: 항상 노출
- Actuator: 모든 엔드포인트 노출
- 민감정보 마스킹: 최소화

#### Dev 환경
- H2 콘솔: 활성화 (외부 접근 차단)
- 로깅 레벨: DEBUG
- SQL 로깅: 파일만
- 에러 스택트레이스: 파라미터로 제어
- Actuator: 주요 엔드포인트만 노출
- 민감정보 마스킹: 표준

#### Prod 환경
- H2 콘솔: 비활성화
- 로깅 레벨: WARN/INFO (최소)
- SQL 로깅: 비활성화
- 에러 스택트레이스: 절대 노출 안함
- Actuator: 최소 엔드포인트만 노출
- 민감정보 마스킹: 강화
- 응답 압축: 활성화
- HTTP/2: 활성화

### Redis 및 RabbitMQ 비활성화

기본적으로 Redis와 RabbitMQ 자동 설정이 제외되어 있습니다.
사용하려면 `application.yml`에서 해당 설정의 `autoconfigure.exclude`를 제거하세요.

## 로깅

### 1라인 로깅 (터미널 모니터링 최적화)

요청/응답 로그가 1라인으로 출력되어 터미널 모니터링 및 로그 파싱이 용이합니다:

```
[REQUEST] method=GET uri=/api/v1/users query=page=1 headers={authorization=***MASKED***, content-type=application/json} body={"name":"test"}
[RESPONSE] method=GET uri=/api/v1/users status=200 duration=15ms body={"success":true,"data":[...]}
```

### 로그 파일
- 일반 로그: `logs/hoji2-{profile}.log`
- 에러 로그: `logs/hoji2-error.log`
- 로테이션: 10MB 단위로 파일 분할
- 보관 기간: 최대 30일

### 환경별 로깅 레벨
- **Local**: DEBUG (상세), SQL 콘솔 출력
- **Dev**: DEBUG, SQL 파일 출력
- **Prod**: WARN/INFO (최소), SQL 비활성화

### 민감정보 마스킹
`application.yml`에서 설정 가능:
```yaml
hoji:
  logging:
    sensitive-headers:
      - authorization
      - cookie
      - x-api-key
      # ... 추가 가능
```

환경별로 다른 마스킹 정책 적용 가능합니다.

## 주요 특징

### 1. 환경별 설정 관리
- Local, Dev, Prod 환경별로 독립적인 설정 파일
- 프로파일 기반 자동 설정 적용
- 환경별 보안 정책 및 로깅 레벨 관리

### 2. Spring Boot Actuator 헬스 체크
- 표준 HealthIndicator 인터페이스 구현
- Kubernetes liveness/readiness 프로브 지원
- 커스텀 헬스 체크 로직 확장 가능
- DB, Redis 등 자동 헬스 체크 통합

### 3. 공통 응답 구조
모든 API는 일관된 응답 구조를 사용합니다:
```json
{
  "success": true,
  "code": "0000",
  "message": "Success",
  "data": { ... },
  "timestamp": "2024-01-01T00:00:00"
}
```

### 4. 전역 예외 처리
`@RestControllerAdvice`를 통해 모든 예외를 일관되게 처리합니다.

### 5. 요청/응답 로깅 (1라인)
모든 HTTP 요청과 응답을 1라인으로 자동 로깅합니다:
- 민감한 헤더는 자동 마스킹 (설정 가능)
- 요청/응답 본문 캐싱 및 로깅
- 처리 시간 측정
- 터미널 모니터링 및 로그 파싱 용이

### 6. 헤더 컨텍스트 관리
`X-Request-ID`, `X-User-ID` 등의 헤더를 ThreadLocal에 저장하여 전역에서 접근 가능합니다.

### 7. QueryDSL
타입 안전한 쿼리를 작성할 수 있습니다.

### 8. 운영 환경 최적화
- Prod 환경에서 보안 강화 (에러 정보 비노출)
- 응답 압축 및 HTTP/2 지원
- 최소한의 Actuator 엔드포인트만 노출

### 9. 커스텀 메트릭 및 멀티 인스턴스 지원
프로덕션 환경에서 여러 인스턴스가 동시에 실행될 때 각 인스턴스의 메트릭을 개별적으로 추적할 수 있습니다.

#### 메트릭 아키텍처
```
각 인스턴스 (In-Memory)
├── API 호출 카운터
├── 비즈니스 이벤트 카운터
├── 에러 카운터
└── 처리 시간 타이머
        ↓
   Prometheus (스크래핑)
        ↓
   Prometheus DB (시계열 저장)
        ↓
   Grafana (시각화)
```

#### 멀티 인스턴스 메트릭 수집
각 인스턴스는 자동으로 다음 태그를 메트릭에 추가합니다:
- `application`: 애플리케이션 이름
- `instance`: 인스턴스 ID (환경 변수 또는 자동 생성)
- `host`: 호스트명
- `port`: 포트 번호
- `environment`: 환경 (dev, prod 등)
- `region`: 리전 (선택적)

#### Prometheus 쿼리 예시
```promql
# 전체 인스턴스 합산
sum(api_calls_total{application="hoji2"})

# 인스턴스별 조회
api_calls_total{application="hoji2",instance=~".*"}

# 특정 인스턴스만
api_calls_total{application="hoji2",instance="hoji2-api-0"}

# 평균 응답 시간
rate(api_processing_time_sum[5m]) / rate(api_processing_time_count[5m])
```

#### 제공되는 메트릭
- `api.calls`: API 호출 횟수 (endpoint, method, status 태그)
- `business.events`: 비즈니스 이벤트 카운트
- `errors.count`: 에러 발생 횟수 (errorType, errorCode 태그)
- `processing.time`: 처리 시간 (operation 태그)

#### 사용 예시
```java
@Service
@RequiredArgsConstructor
public class YourService {
    private final CustomMetrics customMetrics;

    public void processOrder(Order order) {
        customMetrics.time("order.processing", () -> {
            // 비즈니스 로직
            customMetrics.incrementBusinessEvent("order.created");
        });
    }
}
```

### 10. JPA Auditing
모든 엔티티에 자동으로 생성/수정 정보를 추적합니다:
```java
@Entity
public class YourEntity extends BaseEntity {
    // createdAt, updatedAt, createdBy, updatedBy는 자동 관리됨
}
```

- `createdAt`: 생성 시간
- `updatedAt`: 수정 시간
- `createdBy`: 생성자 (RequestContext의 userId 사용)
- `updatedBy`: 수정자 (RequestContext의 userId 사용)

### 11. 비동기 처리
`@Async` 어노테이션으로 비동기 작업 처리:
```java
@Service
public class NotificationService {
    @Async
    public void sendEmail(String to, String subject) {
        // 비동기로 실행됨
    }
}
```

ThreadPool 설정:
- Core Pool Size: 5
- Max Pool Size: 10
- Queue Capacity: 25
- Graceful Shutdown 지원

## 라이센스

MIT License
