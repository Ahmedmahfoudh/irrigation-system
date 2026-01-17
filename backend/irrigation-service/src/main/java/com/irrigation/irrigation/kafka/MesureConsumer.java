package com.irrigation.irrigation.kafka;

import com.irrigation.irrigation.dto.MesureEventDTO;
import com.irrigation.irrigation.service.IrrigationDecisionService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

/**
 * Kafka consumer for receiving measurement events from Capteurs service
 */
@Service
public class MesureConsumer {

    private static final Logger logger = LoggerFactory.getLogger(MesureConsumer.class);

    private final IrrigationDecisionService irrigationDecisionService;

    public MesureConsumer(IrrigationDecisionService irrigationDecisionService) {
        this.irrigationDecisionService = irrigationDecisionService;
    }

    /**
     * Consume measurement events and trigger irrigation decision logic
     */
    @KafkaListener(topics = "mesures", groupId = "irrigation-group")
    public void consumeMesure(MesureEventDTO event) {
        logger.info("Received measurement event from Kafka: capteurId={}, type={}, value={}",
                event.getCapteurId(), event.getTypeCapteur(), event.getValeur());

        try {
            // Only process humidity measurements
            if (event.getTypeCapteur() == MesureEventDTO.TypeCapteur.HUMIDITE) {
                irrigationDecisionService.evaluateIrrigationNeed(event);
            } else {
                logger.debug("Ignoring non-humidity measurement: type={}", event.getTypeCapteur());
            }
        } catch (Exception e) {
            logger.error("Error processing measurement event: {}", e.getMessage(), e);
        }
    }
}
