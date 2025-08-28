package com.kafka.flink.service.kafka;

import com.kafka.flink.model.UserEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class KafkaProducerService {

    private final KafkaTemplate<String, UserEvent> kafkaTemplate;

    public void send(UserEvent event) {
        kafkaTemplate.send("user-events", event.getUserId(), event);
    }
}