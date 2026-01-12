plugins {
    id("java")
}

group = "com.pm"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    implementation("com.google.guava:guava:33.5.0-jre")
    implementation("org.slf4j:slf4j-api:2.0.16")
    implementation("org.projectlombok:lombok:1.18.42")
    testImplementation(platform("org.junit:junit-bom:5.10.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
    testRuntimeOnly("ch.qos.logback:logback-classic:1.5.6")
    annotationProcessor("org.projectlombok:lombok:1.18.42")
    runtimeOnly("ch.qos.logback:logback-classic:1.5.13")
    compileOnly("org.projectlombok:lombok:1.18.42")
}

tasks.test {
    useJUnitPlatform()
}