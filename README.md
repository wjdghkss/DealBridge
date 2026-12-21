🌉 DealBridge

기업 간 거래처 탐색 및 연결을 위한 B2B 플랫폼
공급할 수 있는 업체와 구매를 희망하는 업체를 연결하고, 거래 조건에 맞는 새로운 비즈니스 파트너를 찾을 수 있도록 지원하는 웹 서비스입니다.
 <img width="757" height="428" alt="Picture" src="https://github.com/user-attachments/assets/8a997bd3-22e2-49fa-8754-a016ed19a19d" />

📌 1. 프로젝트 소개

DealBridge는 기업 간 거래처를 탐색하고 직접 소통할 수 있도록 개발한 B2B 거래처 연결 플랫폼입니다.

사용자는 공급 가능한 품목과 구매를 희망하는 품목을 등록하고, 산업 카테고리 및 거래 가능 지역, 납품 방식 등의 조건을 활용해 거래처를 검색할 수 있습니다.

또한 사업자 정보 검증, 실시간 채팅, 업체 평가 시스템을 통해 기업 간 신뢰 형성과 거래 협의를 지원합니다.
구분	내용
프로젝트명	DealBridge
프로젝트 유형	부트캠프 파이널 팀 프로젝트
개발 기간	실제 개발 기간 입력
개발 인원	4명
담당자	최정환
담당 기능	Catalog, Listing, Review

🎯 2. 개발 배경 및 목적

    개발 배경
    기업과 소상공인이 새로운 거래처를 확보하는 과정에서는 다음과 같은 어려움이 존재합니다.
    - 필요한 품목을 취급하는 업체를 찾기 어려움
    - 거래 가능 지역과 납품 조건을 개별적으로 확인해야 하는 번거로움
    - 신규 거래처에 대한 신뢰도 판단의 어려움
    - 공급업체의 신규 판매처 확보 문제
    개발 목적
    - 표준 품목을 기반으로 한 거래처 검색 지원
    - 공급업체와 구매업체의 양방향 거래처 탐색
    - 사업자 검증 및 업체 평가를 통한 신뢰도 판단 지원
    - 실시간 채팅을 활용한 거래 조건 협의
    
🛠️ 3. 기술 스택
    Backend
    기술	사용 목적
    Java 17	백엔드 개발 언어
    Spring Boot	REST API 및 비즈니스 로직 구현
    Spring Data JPA	데이터베이스 접근 및 객체 관계 매핑
    Spring Security	사용자 인증 및 접근 권한 관리
    Spring Validation	요청 데이터 유효성 검증
    WebSocket / STOMP	실시간 채팅
    MySQL	관계형 데이터베이스
    Gradle	빌드 및 의존성 관리
    Frontend
    기술	사용 목적
    React	사용자 화면 구현
    JavaScript	클라이언트 기능 구현
    Vite	개발 및 빌드 환경
    React Router	페이지 라우팅
    Context API	전역 상태 관리
    STOMP.js	실시간 메시지 송수신
    External API
    - 국세청 사업자등록정보 진위확인 및 상태조회 API
    
👥 4. 팀원 및 역할 분담

    이름	역할	담당 기능
    유승찬	팀장	거래처 검색, 즐겨찾기
    최정환	팀원	카테고리 및 표준 품목 관리, 거래 품목 및 지역 관리, 업체 평가 및 댓글 시스템
    송상혁	팀원	로그인, 예외 처리, 신고 및 차단
    황선우	팀원	업체 정보 관리, 실시간 채팅
    
💻 5. 주요 기능
    5.1 회원가입 및 사업자 인증
    - 국세청 API를 활용한 사업자 정보 검증
    - 휴업 및 폐업 사업자 가입 제한
    - Spring Security 기반 세션 인증
    - BCrypt를 활용한 비밀번호 해싱
<img width="847" height="787" alt="회원가입1" src="https://github.com/user-attachments/assets/f962d2c7-b7a5-4b85-9571-405dc7b28d8c" />
    <img width="687" height="897" alt="회원가입2" src="https://github.com/user-attachments/assets/cdb58ca0-a3a5-4c39-9155-1dd45c75a2dc" />
    5.2 거래 품목 등록 및 관리
    - 공급 가능 및 구매 희망 유형 선택
    - 카테고리별 표준 품목 선택
    - 복수 거래 가능 지역 설정
    - 정기 및 일회 납품 방식 설정
    - 등록 품목 수정, 삭제 및 공개 상태 변경
    <img width="685" height="847" alt="품목 등록" src="https://github.com/user-attachments/assets/8ae5b5df-6f51-4927-9e79-f0897984771f" />
    <img width="860" height="322" alt="품목등록2" src="https://github.com/user-attachments/assets/effaceac-6f74-4150-8556-31acc9a02d2a" />
    5.3 거래처 검색
    - 산업 카테고리 및 표준 품목 검색
    - 거래 가능 지역 필터링
    - 공급·구매 유형별 검색
    - 납품 방식별 검색
    - 중복 업체 제거 및 페이지네이션
    <img width="1045" height="807" alt="검색" src="https://github.com/user-attachments/assets/7ce42400-0e91-4695-b83b-b82dcad645bd" />
    5.4 업체 상세 및 평가
    - 업체 정보 및 취급 품목 조회
    - 업체 평균 별점 및 리뷰 개수 확인
    - 상호 채팅 이력 기반 리뷰 작성 자격 검증
    - 리뷰 및 댓글 CRUD
    - 자기 평가 및 중복 평가 제한
    <img width="1021" height="832" alt="평가작성1" src="https://github.com/user-attachments/assets/91168e9d-c8bf-4a29-befd-8d3f5cda9177" />
    <img width="1005" height="697" alt="평가 작성2" src="https://github.com/user-attachments/assets/a7ba768f-48b5-46f9-8df0-d7bda984e7f4" />
    5.5 실시간 채팅
    - WebSocket과 STOMP 기반 실시간 채팅
    - 업체 간 채팅방 중복 생성 방지
    - 메시지 읽음 처리
    - 파일 첨부 및 이미지 미리보기
    <img width="1086" height="682" alt="채팅" src="https://github.com/user-attachments/assets/f0d7bf56-b5cb-4d36-a5c9-45ad3a3c04c6" />
    5.6 마이페이지
    - 내 업체 정보 관리
    - 등록 품목 관리
    - 즐겨찾기 업체 관리
    - 기존 채팅방 조회
    <img width="1072" height="902" alt="마이페이지" src="https://github.com/user-attachments/assets/7a3c445d-d4c1-4da5-a74b-bf8632694753" />

    
🏗️ 6. 시스템 아키텍처
    ```mermaid
    flowchart TD
        A[사용자] --> B[React / Vite]
        B -->|REST API| C[Spring Boot]
        B <-->|WebSocket / STOMP| D[실시간 채팅]
        C --> E[Spring Security]
        C --> F[Service]
        D --> F
        F --> G[Spring Data JPA]
        G --> H[(MySQL)]
        F --> I[국세청 Open API]
        F --> J[채팅 첨부파일 저장소]
    ```
    
🗄️ 7. ERD

    <img width="1256" height="887" alt="계정ERD" src="https://github.com/user-attachments/assets/4b265572-f011-4b5b-97ff-a6bd451eeb14" />
    <img width="1242" height="872" alt="업체ERD" src="https://github.com/user-attachments/assets/27df0666-5238-4930-8089-92cc52d02975" />
    주요 데이터 관계
    관계	설명
    Category 1:N Item	카테고리별 표준 품목 관리
    Business 1:N Listing	업체별 거래 품목 관리
    Item 1:N Listing	표준 품목 기반 거래 정보 분류
    Listing N:M Region	ListingRegion을 활용한 복수 거래 지역 관리
    Business 1:N Review	업체별 평가 작성 및 수신
    Review 1:N ReviewComment	리뷰별 댓글 관리

👨‍💻 8. 담당 기능 상세 — 최정환

    8.1 Catalog — 표준 품목 및 지역 관리
    구현 배경
    동일한 품목도 업체마다 서로 다른 명칭으로 등록할 수 있어 정확한 분류와 검색에 어려움이 발생할 수 있었습니다.
    구현 내용
    - 산업 카테고리와 표준 품목을 1:N 관계로 설계
    - 표준 품목과 업체별 거래 정보를 별도 Entity로 분리
    - 카테고리 ID와 품목명에 복합 유니크 제약조건 적용
    - 거래 품목에서 사용 중인 표준 품목의 수정 및 삭제 제한
    @UniqueConstraint(
        columnNames = {"category_id", "name"}
    )
    이를 통해 동일한 카테고리 내 표준 품목의 중복 등록을 방지하고 업체별 등록 제목이 달라도 동일한 품목을 기준으로 검색할 수 있도록 구현했습니다.
    8.2 Listing — 거래 품목 및 지역 관리
    구현 배경
    하나의 품목이 여러 지역에서 거래될 수 있으며 동일한 업체에서도 품목별 거래 가능 지역이 다를 수 있었습니다.
    구현 내용
    - Listing과 Region의 다대다 관계를 중간 Entity로 분리
    - 복합 유니크 제약조건을 활용한 중복 지역 등록 방지
    - HashSet을 활용한 중복 지역 검증
    - Principal을 활용한 등록 업체 소유권 검증
    - 트랜잭션 기반 품목 및 지역 데이터 관리
    ```mermaid
    erDiagram
        BUSINESS ||--o{ LISTING : registers
        ITEM ||--o{ LISTING : references
        LISTING ||--o{ LISTING_REGION : contains
        REGION ||--o{ LISTING_REGION : connects
    ```
    8.3 Review — 업체 평가 시스템
    구현 배경
    플랫폼 내부에서 주문과 결제를 관리하지 않기 때문에 실제 거래 완료 여부를 확인하기 어려웠습니다.
    
    이를 고려해 업체 간 양방향 메시지 이력을 평가 작성 자격의 기준으로 활용했습니다.
    구현 내용
    - 업체 간 채팅방 조회
    - 양쪽 업체의 메시지 발신 이력 검증
    - 자기 업체 평가 방지
    - 복합 유니크 제약조건 기반 중복 리뷰 방지
    - JPQL 집계 함수를 활용한 평균 별점 계산
    - 리뷰 및 댓글 작성자 권한 검증
    - 리뷰 삭제 시 연관 댓글 자동 삭제 설정
    ```mermaid
    flowchart TD
        A[리뷰 작성 요청] --> B{자기 업체인가?}
        B -->|Yes| F[작성 제한]
        B -->|No| C{상호 메시지 이력이 있는가?}
        C -->|No| F
        C -->|Yes| D{기존 리뷰가 있는가?}
        D -->|Yes| F
        D -->|No| E[리뷰 등록]
    ```
🔧 9. 기술적 문제 해결 및 설계 과정
    9.1 거래 가능 지역 수정 시 데이터 충돌 방지
    문제 상황
    
    기존 거래 가능 지역을 삭제하고 새로운 지역 목록을 저장하는 과정에서 JPA의 SQL 실행 순서에 따라 복합 유니크 제약조건 충돌이 발생할 가능성이 있었습니다.
    
    해결 방법
    listingRegionRepository.deleteByListing_Id(listingId);
    
    listingRegionRepository.flush();
    
    saveListingRegions(listing, regions);
    삭제 후 flush()를 호출하여 기존 관계 데이터의 삭제 SQL을 먼저 데이터베이스에 반영하도록 구현했습니다.
    
    전체 작업에는 @Transactional을 적용하여 저장 과정 중 예외 발생 시 데이터 일관성을 유지하도록 설계했습니다.
    9.2 동시 요청에 따른 중복 리뷰 등록 방지
    문제 상황
    
    동일한 사용자가 동시에 여러 등록 요청을 보내면 서비스의 중복 검사만으로 중복 데이터 저장을 완전히 방지하기 어려울 수 있습니다.
    
    해결 방법
    @UniqueConstraint(
        name = "uk_reviews_reviewer_target",
        columnNames = {
            "reviewer_business_id",
            "target_business_id"
        }
    )
    서비스에서 기존 리뷰의 존재 여부를 확인하고 DB에 복합 유니크 제약조건을 설정했습니다.
    
    또한 saveAndFlush()와 DataIntegrityViolationException 처리를 활용해 데이터 제약조건 충돌에 대응하도록 구현했습니다.
    
🚀 10. 프로젝트 실행 방법
    실행 환경
    - Java 17
    - Node.js 22.12.0 이상
    - MySQL
    - 국세청 Open API 인증키
    프로젝트 다운로드
    git clone https://github.com/본인아이디/DealBridge.git
    cd DealBridge
    Backend 실행
    DB 연결 정보와 국세청 API 키를 포함한 application.properties를 별도로 설정합니다.
    .\gradlew.bat bootRun
    Frontend 실행
    cd frontend
    npm install
    npm run dev
    접속 주소
    구분	주소
    Frontend	http://localhost:5173
    Backend	http://localhost:8080
    
📈 11. 향후 개선 사항
    - 품목 목록 조회 시 발생할 수 있는 N+1 문제 개선
    - 실제 거래 완료 확인 기능 도입
    - 거래 완료 이력을 활용한 리뷰 신뢰도 향상
    - 표준 품목 관리자 승인 기능 도입
    - 신고 접수 및 처리 관리자 페이지 구현
    - 백엔드 단위 테스트 및 통합 테스트 확대
    
📝 12. 프로젝트 회고
    이번 프로젝트를 통해 Spring Boot와 JPA를 활용한 REST API 개발 및 관계형 데이터베이스 설계 경험을 쌓았습니다.

    특히 다대다 관계를 중간 Entity로 분리하는 과정에서 데이터 정규화와 연관관계 매핑의 중요성을 배웠으며, 트랜잭션과 변경 감지, 데이터베이스 제약조건을 활용해 데이터의 일관성을 유지하는 방법을 익혔습니다.
    
    또한 업체 평가 시스템을 구현하면서 실제 서비스의 특성을 분석하고 이에 적합한 비즈니스 규칙을 설계하는 경험을 할 수 있었습니다.
