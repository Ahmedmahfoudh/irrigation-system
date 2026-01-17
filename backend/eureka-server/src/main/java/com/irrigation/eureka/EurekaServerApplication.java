package com.irrigation.eureka;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

/**
 * Eureka Server - Service Discovery and Registration
 * 
 * This server acts as a registry for all microservices in the irrigation
 * system.
 * Services register themselves on startup and can discover other services.
 * 
 * Dashboard available at: http://localhost:8761
 * 
 * @author Irrigation System Team
 * @version 1.0.0
 */
@SpringBootApplication
@EnableEurekaServer
public class EurekaServerApplication {

    public static void main(String[] args) {
        SpringApplication.run(EurekaServerApplication.class, args);
    }
}
