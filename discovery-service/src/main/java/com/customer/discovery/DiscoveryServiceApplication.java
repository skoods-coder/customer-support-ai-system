package com.customer.discovery;
// This is the package name. It helps organize your classes logically.

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;
// These imports bring in the Spring Boot and Eureka libraries we need.

@SpringBootApplication
// This annotation tells Spring Boot: "This is the main application class."

@EnableEurekaServer
// This annotation turns this app into a Eureka Server (service registry).

public class DiscoveryServiceApplication {
    // This is the main class of your application.

    public static void main(String[] args) {
        // This is the entry point. When you run the app, execution starts here.
        SpringApplication.run(DiscoveryServiceApplication.class, args);
        // This line boots up the Spring application and starts the Eureka server.
    }
}
