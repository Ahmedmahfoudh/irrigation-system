package com.irrigation.capteurs;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

/**
 * Capteurs Service - Sensors and Measurements Management
 * 
 * This microservice manages:
 * - Sensors (Capteurs): CRUD operations
 * - Measurements (Mesures): Recording and querying
 * - Kafka Publishing: Sends measurement events to irrigation service
 * 
 * @author Irrigation System Team
 * @version 1.0.0
 */
@SpringBootApplication(scanBasePackages = "com.irrigation.capteurs")
@EnableDiscoveryClient
public class CapteursServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(CapteursServiceApplication.class, args);
    }
}
