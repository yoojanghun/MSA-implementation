# Dockerfile: 빌드된 Jar 파일을 어떤 환경에서 어떻게 실행할지 정의한 파일(ECR push 시 사용)
FROM eclipse-temurin:21-jre-alpine          # Java 21 실행 환경(이미지) 가져오기
WORKDIR /app                                # 작업 디렉토리 설정
COPY build/libs/app.jar app.jar             # 빌드된 jar 파일 복사(내 컴퓨터 -> docker image 내부 /app/app.jar)
EXPOSE 8082                                 # EC2 내부 spring boot container가 열을 포트 번호
ENTRYPOINT ["java", "-jar", "app.jar"]      # 컨테이너 시작 시 해당 명령어 입력 -> 서버 부팅
