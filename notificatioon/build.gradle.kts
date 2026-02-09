plugins {
	java
	id("org.springframework.boot") version "3.3.5"
	id("io.spring.dependency-management") version "1.1.7"
}

group = "com.example"
version = "0.0.1-SNAPSHOT"
description = "notification-service"

java {
	toolchain {
		languageVersion = JavaLanguageVersion.of(17)
	}
}

configurations {
	compileOnly {
		extendsFrom(configurations.annotationProcessor.get())
	}
}

repositories {
	mavenCentral()
}

dependencies {

	// ✅ REST (if you expose health/test endpoints)
	implementation("org.springframework.boot:spring-boot-starter-web")

	// ✅ Kafka consumer
	implementation("org.springframework.kafka:spring-kafka")

	// ✅ Email sending
	implementation("org.springframework.boot:spring-boot-starter-mail")

	// ✅ JSON (already transitively included but explicit is fine)
	implementation("com.fasterxml.jackson.core:jackson-databind")

	// ✅ Lombok
	compileOnly("org.projectlombok:lombok")
	annotationProcessor("org.projectlombok:lombok")

	// ✅ Validation (optional but useful)
	implementation("org.springframework.boot:spring-boot-starter-validation")

	// ✅ Tests
	testImplementation("org.springframework.boot:spring-boot-starter-test")
	testImplementation("org.springframework.kafka:spring-kafka-test")

	testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

tasks.withType<Test> {
	useJUnitPlatform()
}
