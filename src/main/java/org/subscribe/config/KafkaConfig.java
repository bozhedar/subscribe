package org.subscribe.config;


import org.apache.kafka.clients.admin.NewTopic;
import org.apache.kafka.clients.producer.ProducerConfig;
import org.apache.kafka.common.serialization.LongSerializer;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.core.DefaultKafkaProducerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.core.ProducerFactory;
import org.subscribe.kafka.SubscribeEvent;

import java.util.HashMap;
import java.util.Map;

@Configuration
public class KafkaConfig {

    @Value("${kafka.topics.subscribe-expired-topic}")
    private String subscribeExpiredTopic;
    @Value("${kafka.topics.subscribe-paid-topic}")
    private String subscribePaidTopic;

    @Value("${kafka.server}")
    private String kafkaServer;

    @Bean
    public NewTopic subscribePaidTopic() {return new NewTopic(subscribePaidTopic, 1, (short) 1);}
    @Bean
    public NewTopic subscribeExpiredTopic() {return new NewTopic(subscribeExpiredTopic, 1, (short) 1);}

    @Bean
    public Map<String, Object> producerConfigs() {
        Map<String, Object> props = new HashMap<>();
        props.put(ProducerConfig.BOOTSTRAP_SERVERS_CONFIG, kafkaServer);
        props.put(ProducerConfig.KEY_SERIALIZER_CLASS_CONFIG, LongSerializer.class);

        props.put(ProducerConfig.VALUE_SERIALIZER_CLASS_CONFIG,
                org.springframework.kafka.support.serializer.JacksonJsonSerializer.class);

        props.put("spring.json.add.type.headers", false);
        props.put("spring.json.trusted.packages", "org.subscribe.*");

        props.put(ProducerConfig.ACKS_CONFIG, "all");
        props.put(ProducerConfig.ENABLE_IDEMPOTENCE_CONFIG, true);
        props.put(ProducerConfig.RETRIES_CONFIG, 3);

        return props;
    }

    @Bean
    public ProducerFactory<Long, SubscribeEvent> producerFactory() {
        return new DefaultKafkaProducerFactory<>(producerConfigs());
    }

    @Bean
    public KafkaTemplate<Long, SubscribeEvent> kafkaTemplate() {
        return new KafkaTemplate<>(producerFactory());
    }
}
