plugins {
    kotlin("jvm") version "2.1.10"
    kotlin("plugin.spring") version "2.1.10"
    id("org.springframework.boot") version "3.4.11"
    id("io.spring.dependency-management") version "1.1.7"
}

group = "org.kafka_lecture"
version = "0.0.1-SNAPSHOT"

java {
    sourceCompatibility = JavaVersion.VERSION_17
}

repositories {
    mavenCentral()
    maven {
        url = uri("https://packages.confluent.io/maven/")
        isAllowInsecureProtocol = true
    }
}

dependencies {
    implementation("org.springframework.boot:spring-boot-starter-web")
    implementation("org.springframework.boot:spring-boot-starter-data-jpa")

    implementation("org.springframework.kafka:spring-kafka") // Kafka를 활용하기 위한 라이브러리
    implementation("org.apache.kafka:kafka-streams") // Kafka의 메시지 및 스트림 처리

    implementation("org.apache.avro:avro:1.11.3") // 데이터 직렬화를 위한 Avro 라이브러리
    implementation("io.confluent:kafka-avro-serializer:7.5.0") // Avro 데이터 다루기 위한 역/직렬화
    implementation("io.confluent:kafka-streams-avro-serde:7.5.0") // SerDE 지원을 위한 라이브러리
    implementation("io.confluent:kafka-schema-registry-client:7.5.0") // 스키마를 저장하는 저장소

    implementation("com.fasterxml.jackson.module:jackson-module-kotlin") // 기본적인 역/직렬화

    // spring, java 언어를 kotlin으로 맵핑해주는 라이브러리
    implementation("org.jetbrains.kotlin:kotlin-reflect")
    implementation("org.jetbrains.kotlin:kotlin-stdlib-jdk8")

    // 애플리케이션 모니터링 라이브러리
    implementation("org.springframework.boot:spring-boot-starter-actuator")

    runtimeOnly("com.h2database:h2")
    runtimeOnly("org.postgresql:postgresql")

    testImplementation("org.springframework.boot:spring-boot-starter-test")
    testImplementation("org.springframework.kafka:spring-kafka-test")


    testImplementation(kotlin("test"))
}

kotlin {
    jvmToolchain(17)
}

tasks.withType<Test> {
    useJUnitPlatform()
}
