# 테스트 방법

### 1. Basic
- 3가지 그룹에 의하여 메시지 전송 
  - Group A: 기본 (order-processing-group)
  - Group B: 분석 (order-analytics-group)
  - Group C: 알림 (order-notification-group)

- 전송방법
  - Kafka Producer API를 사용하여 메시지 전송
  - http://localhost:8080/api/lecture
  - POST 요청
  - Body 예시
    ```json
    {
      "customerId": "12345",
      "quantity": 10,
      "price": 1000
    }
    ```
### 2. avro
- avro 스키마를 사용하여 메시지 전송
- 전송방법
  - Kafka Producer API를 사용하여 메시지 전송
  - http://localhost:8080/api/lecture/avro/publish
  - POST 요청
  - Body 예시
    ```json
    {
      "customerId": "12345",
      "quantity": 10,
      "price": 1000
    }
    ```