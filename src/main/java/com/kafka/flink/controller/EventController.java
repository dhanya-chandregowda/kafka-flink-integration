package com.kafka.flink.controller;

import com.kafka.flink.model.UserEvent;
import com.kafka.flink.service.kafka.KafkaProducerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class EventController {

    private final KafkaProducerService producerService;

    @PostMapping("/send")
    public ResponseEntity<String> sendEvent(@RequestBody UserEvent event) {
        producerService.send(event);
        return ResponseEntity.ok("Sent");
    }

    @GetMapping("/heart-beat")
    public ResponseEntity<String> ping() {
        return ResponseEntity.ok("success");
    }
}
