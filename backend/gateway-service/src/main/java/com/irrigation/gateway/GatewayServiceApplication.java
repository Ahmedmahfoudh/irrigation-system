package com.irrigation.gateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

/**
 * API Gateway - Entry Point for all Client Requests
 * 
 * This gateway routes requests to appropriate microservices using
 * service discovery via Eureka. It handles:
 * - Load balancing
 * - CORS configuration
 * - Request routing
 * 
 * All frontend requests should go through this gateway at port 8080
 * 
 * @author Irrigation System Team
 * @version 1.0.0
 */
@SpringBootApplication
@EnableDiscoveryClient
public class GatewayServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(GatewayServiceApplication.class, args);
    }
}
