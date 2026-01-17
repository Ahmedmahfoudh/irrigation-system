package com.irrigation.capteurs.kafka;

import com.irrigation.capteurs.dto.MesureEventDTO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

/**
 * Kafka producer for publishing measurement events
 */
@Service
public class MesureProducer {

    private static final Logger logger = LoggerFactory.getLogger(MesureProducer.class);
    private static final String TOPIC = "mesures";

    private final KafkaTemplate<String, MesureEventDTO> kafkaTemplate;

    public MesureProducer(KafkaTemplate<String, MesureEventDTO> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    /**
     * Publish a measurement event to Kafka
     * 
     * @param event The measurement event to publish
     */
    public void publishMesure(MesureEventDTO event) {
        logger.info("Publishing measurement to Kafka: capteurId={}, value={}, type={}",
                event.getCapteurId(), event.getValeur(), event.getTypeCapteur());

        kafkaTemplate.send(TOPIC, event.getCapteurId().toString(), event)
                .whenComplete((result, ex) -> {
                    if (ex != null) {
                        logger.error("Failed to publish measurement event: {}", ex.getMessage());
                    } else {
                        logger.debug("Successfully published measurement to partition {} with offset {}",
                                result.getRecordMetadata().partition(),
                                result.getRecordMetadata().offset());
                    }
                });
    }
}
