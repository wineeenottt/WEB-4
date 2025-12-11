plugins {
    java
    war
    id("org.gretty") version "4.1.0"
}

group = "org.wineeenottt"
version = "1.0-SNAPSHOT"

java {
    sourceCompatibility = JavaVersion.VERSION_21
    targetCompatibility = JavaVersion.VERSION_21
}

repositories {
    mavenCentral()
}

dependencies {
    implementation("jakarta.platform:jakarta.jakartaee-api:9.1.0")

    implementation("org.glassfish.jersey.core:jersey-server:3.1.0")
    implementation("org.glassfish.jersey.containers:jersey-container-servlet:3.1.0")
    implementation("org.glassfish.jersey.inject:jersey-hk2:3.1.0")

    implementation("com.fasterxml.jackson.core:jackson-databind:2.15.2")

    implementation("jakarta.xml.bind:jakarta.xml.bind-api:4.0.0")
    implementation("org.glassfish.jaxb:jaxb-runtime:4.0.0")

    implementation("org.postgresql:postgresql:42.6.0")
    implementation("org.hibernate.orm:hibernate-core:6.3.0.Final")
    implementation("jakarta.persistence:jakarta.persistence-api:3.1.0")

    implementation("org.glassfish.jersey.media:jersey-media-json-jackson:3.1.0")

    compileOnly("org.projectlombok:lombok:1.18.32")
    annotationProcessor("org.projectlombok:lombok:1.18.32")

    implementation("io.jsonwebtoken:jjwt-api:0.11.5")
    runtimeOnly("io.jsonwebtoken:jjwt-impl:0.11.5")
    runtimeOnly("io.jsonwebtoken:jjwt-jackson:0.11.5")

    implementation("de.mkammerer:argon2-jvm:2.11")

}


gretty {
    contextPath = "/"
    servletContainer = "tomcat10"
}
