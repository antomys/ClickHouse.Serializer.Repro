plugins {
    id("java")
}

group = "com.flink"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(platform("org.junit:junit-bom:5.10.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
    implementation("com.clickhouse.flink:flink-connector-clickhouse-1.17:0.1.1:all")
    implementation("tools.jackson.core:jackson-databind:3.0.2")
    implementation("org.slf4j:slf4j-log4j12:2.0.12")
}

tasks.test {
    useJUnitPlatform()
}