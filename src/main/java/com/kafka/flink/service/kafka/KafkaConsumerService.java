package com.kafka.flink.service.kafka;

import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class KafkaConsumerService {

    @KafkaListener(topics = "user-events-processed-by-flink", groupId = "flink-group")
    public void consume(String event) {
        log.info("Consumed event: {}", event);
    }

}
