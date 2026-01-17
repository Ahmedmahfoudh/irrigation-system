package com.irrigation.irrigation;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;

/**
 * Irrigation Service - Irrigation Management and Decision System
 * 
 * This microservice manages:
 * - Irrigation Plots (Parcelles): CRUD operations
 * - Irrigation Actions: Recording and history
 * - Kafka Consumer: Receives measurement events from Capteurs service
 * - Decision Logic: Automatically triggers irrigation based on humidity
 * thresholds
 * - Feign Client: Calls Capteurs service for latest measurements
 * 
 * @author Irrigation System Team
 * @version 1.0.0
 */
@SpringBootApplication
@EnableDiscoveryClient
@EnableFeignClients
public class IrrigationServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(IrrigationServiceApplication.class, args);
    }
}
