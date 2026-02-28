plugins {
    kotlin("jvm") version "2.0.21"
    kotlin("plugin.serialization") version "2.0.21"
    id("io.ktor.plugin") version "3.0.1"
}

group = "se.niklasberntsson"
version = "0.0.1"

application {
    mainClass.set("se.niklasberntsson.ApplicationKt")
}

repositories {
    mavenCentral()
}

dependencies {
    // Server
    implementation("io.ktor:ktor-server-core-jvm:3.0.1")
    implementation("io.ktor:ktor-server-netty-jvm:3.0.1")
    implementation("io.ktor:ktor-server-content-negotiation-jvm:3.0.1")
    implementation("io.ktor:ktor-serialization-kotlinx-json-jvm:3.0.1")
    
    implementation("ch.qos.logback:logback-classic:1.5.12")

    // Client & Test
    testImplementation("io.ktor:ktor-server-test-host-jvm:3.0.1")
    testImplementation("io.ktor:ktor-client-core-jvm:3.0.1")
    testImplementation("io.ktor:ktor-client-content-negotiation-jvm:3.0.1")
    testImplementation("io.ktor:ktor-client-logging-jvm:3.0.1")
    testImplementation("org.jetbrains.kotlin:kotlin-test-junit5")
    testImplementation("io.mockk:mockk:1.13.13")
    
    // Explicit serialization dependency
    implementation("org.jetbrains.kotlinx:kotlinx-serialization-json:1.7.3")
}

tasks.test {
    useJUnitPlatform()
}

kotlin {
    jvmToolchain(22)
}
