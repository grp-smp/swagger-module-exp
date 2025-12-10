# API 문서 작성을 위한 Swagger 모듈 실습
Swagger는 REST API를 문서화하고 테스트할 수 있도록 지원하는 오픈소스 도구 모음입니다. Spring Boot에서는 일반적으로 Springdoc(OpenAPI)와 함께 사용되며, 작성된 컨트롤러와 모델 정보를 기반으로 API 명세를 자동으로 생성합니다.  

## Swagger 문서 작성 이유
Swagger를 사용하는 이유는 다음과 같습니다.

1. **API 명세 자동 생성입니다.**
   엔드포인트, 요청 파라미터, 응답 형식 등이 코드 기반으로 자동 정리되므로 문서 관리 비용이 크게 줄어듭니다.

2. **직관적인 웹 인터페이스 제공입니다.**
   Swagger UI를 통해 API를 직접 호출하고 결과를 확인할 수 있으므로 개발자와 QA가 쉽게 테스트할 수 있습니다.

3. **팀 간 커뮤니케이션 향상입니다.**
   프론트엔드, 백엔드, QA, 외부 연동팀 등 모든 참여자가 동일한 문서를 보고 동일한 규격으로 개발을 진행할 수 있습니다.

4. **API 변경 이력 관리에 유리합니다.**
   컨트롤러와 DTO가 변경될 때 문서도 자동으로 갱신되므로 실제 구현과 문서 간 불일치가 발생하는 위험이 줄어듭니다.

5. **클라이언트 코드 생성 지원입니다.**
   OpenAPI 스펙을 활용하면 다양한 언어(Java, TypeScript, Python 등)의 클라이언트 SDK를 자동 생성할 수 있어 개발 시간이 단축됩니다.

아래는 기존 설명 형식과 동일한 톤으로, **README.md에 바로 추가할 수 있는 내용**입니다.

## Spring Boot에서의 Swagger
Swagger(OpenAPI)를 Spring Boot에서 사용하려면 일반적으로 Springdoc 라이브러리를 추가합니다. Maven 또는 Gradle 설정에 의존성을 포함하면 자동 구성되어 바로 사용이 가능합니다.

- Gradle 예시

```gradle
dependencies {
    implementation 'org.springdoc:springdoc-openapi-starter-webmvc-ui:2.7.0'
}
```

의존성을 추가한 뒤 애플리케이션을 실행하면 기본적으로 다음 경로에서 API 문서를 확인할 수 있습니다.

* Swagger UI: `/swagger-ui.html` 또는 `/swagger-ui/index.html`
* OpenAPI 스펙(JSON): `/v3/api-docs`

