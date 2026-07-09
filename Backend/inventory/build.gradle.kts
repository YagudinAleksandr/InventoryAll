plugins {
    java
    alias(libs.plugins.spring.boot)
    alias(libs.plugins.spring.dependency.management)
}

tasks.jar {
    enabled = false
}

dependencies {
    implementation(libs.camunda.external.task.client)
    implementation(libs.camunda.engine.rest.client)
    implementation(libs.spring.boot.starter.web)
    implementation(libs.spring.boot.starter.validation)
    implementation(libs.spring.boot.starter.data.jpa)
    implementation(libs.liquibase.core)
    implementation(libs.spring.boot.liquibase)
    implementation(libs.swagger.annotations)
    implementation(libs.jakarta.annotation.api)
    implementation(libs.jts.core)
    implementation(libs.liquibase.mongodb)
    implementation(libs.spring.data.mongodb)
    runtimeOnly(libs.h2)
    runtimeOnly(libs.postgresql)

    compileOnly(libs.lombok)
    annotationProcessor(libs.lombok)

    testImplementation(libs.spring.boot.starter.test)
}
