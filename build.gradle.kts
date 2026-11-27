plugins {
    id("java")
}

group = "net.sealing99.numericalCompution"
version = "0.1"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(platform("org.junit:junit-bom:6.0.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
    compileOnly("org.jetbrains:annotations:26.1.0")
}

java {
    withSourcesJar()
    withJavadocJar()
}
