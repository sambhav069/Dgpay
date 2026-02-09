plugins {
	java
	id("org.springframework.boot") version "3.4.4"
	id("io.spring.dependency-management") version "1.1.7"
}

group = "com.example"
version = "0.0.1-SNAPSHOT"

java {
	toolchain {
		languageVersion = JavaLanguageVersion.of(17)
	}
}

repositories {
	mavenCentral()
}

dependencyManagement {
	imports {
		mavenBom("org.springframework.cloud:spring-cloud-dependencies:2024.0.1")
	}
}

dependencies {

	// ✅ Spring MVC (non-reactive)
	implementation("org.springframework.boot:spring-boot-starter-web")

	// ✅ JPA
	implementation("org.springframework.boot:spring-boot-starter-data-jpa")

	// ✅ Validation
	implementation("org.springframework.boot:spring-boot-starter-validation")

	// ✅ Actuator (health + metrics)
	implementation("org.springframework.boot:spring-boot-starter-actuator")

	// ✅ Feign (inter-service calls)
	implementation("org.springframework.cloud:spring-cloud-starter-openfeign")

	// ✅ PostgreSQL
	runtimeOnly("org.postgresql:postgresql")

	// ✅ Lombok
	compileOnly("org.projectlombok:lombok")
	annotationProcessor("org.projectlombok:lombok")

	// ✅ Testing
	testImplementation("org.springframework.boot:spring-boot-starter-test")
}

tasks.withType<Test> {
	useJUnitPlatform()
}
