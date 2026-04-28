package org.bootcamp.productservice.producers;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Slf4j
@RequiredArgsConstructor
@Component
public class KafkaProducer<T> {
    private final KafkaTemplate<String, T> kafkaTemplate;

    public void sendMessage(String topic, T message) {
        log.info("Sending to topic -> {} | Payload -> {} ", topic, message);

        kafkaTemplate.send(topic, message);
    }
}
