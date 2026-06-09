package org.subscribe.kafka;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class SubscribeEventProducer {
    private final KafkaTemplate<Long, SubscribeEvent> kafkaTemplate;

    @Value("${kafka.topics.subscribe-paid-topic}")
    private String subscribePaidTopic;
    @Value("${kafka.topics.subscribe-expired-topic}")
    private String subscribeExpiredTopic;

    public void sendPaidEvent(SubscribeEvent subscribeEvent) {
        kafkaTemplate.send(subscribePaidTopic, subscribeEvent);
    }

    public void sendExpiredEvent(SubscribeEvent subscribeEvent) {
        kafkaTemplate.send(subscribeExpiredTopic, subscribeEvent);
    }
}
