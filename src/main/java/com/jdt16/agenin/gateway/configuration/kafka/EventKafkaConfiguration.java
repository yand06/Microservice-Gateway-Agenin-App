package com.jdt16.agenin.gateway.configuration.kafka;

import com.jdt16.agenin.gateway.configuration.kafka.properties.RequestReplyTopicProperties;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.clients.consumer.ConsumerConfig;
import org.apache.kafka.clients.producer.ProducerConfig;
import org.apache.kafka.common.serialization.StringDeserializer;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.ConcurrentKafkaListenerContainerFactory;
import org.springframework.kafka.core.*;
import org.springframework.kafka.listener.ConcurrentMessageListenerContainer;
import org.springframework.kafka.listener.ContainerProperties;
import org.springframework.kafka.requestreply.ReplyingKafkaTemplate;
import org.springframework.kafka.support.serializer.JsonDeserializer;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

/**
 * Configuration class for Kafka event handling.
 * <p>
 * This class defines the Kafka consumer and producer factories, Kafka templates,
 * and listener container factories for handling Kafka messages and request-reply patterns.
 * </p>
 */
@Configuration
@RequiredArgsConstructor
@Slf4j
public class EventKafkaConfiguration {

    /**
     * Kafka bootstrap servers address, injected from application properties.
     */
    @Value("${kafka.bootstrap-servers}")
    private String kafkaBootstrapServers;

    /**
     * Kafka consumer group ID, injected from application properties.
     */
    @Value("${kafka.consumer-group}")
    private String kafkaConsumerGroup;

    /**
     * Configuration properties for request-reply topics.
     */
    private final RequestReplyTopicProperties requestReplyTopicProperties;

    /**
     * Creates a Kafka ConsumerFactory configured with bootstrap servers,
     * consumer group ID, and deserializers for key and value.
     *
     * @return a ConsumerFactory for String key and String value deserialization.
     */
    @Bean
    public ConsumerFactory<String, String> consumerFactory() {
        Map<String, Object> props = new HashMap<>();
        props.put(ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG, kafkaBootstrapServers);
        props.put(ConsumerConfig.GROUP_ID_CONFIG, kafkaConsumerGroup);
        props.put(ConsumerConfig.KEY_DESERIALIZER_CLASS_CONFIG, StringDeserializer.class);
        props.put(ConsumerConfig.VALUE_DESERIALIZER_CLASS_CONFIG, JsonDeserializer.class);
        return new DefaultKafkaConsumerFactory<>(props);
    }

    /**
     * Creates a Kafka ProducerFactory configured with bootstrap servers,
     * serializers for key and value, and additional producer settings for reliability.
     *
     * @return a ProducerFactory for String key and String value serialization.
     */
    @Bean
    public ProducerFactory<String, String> producerFactory() {
        Map<String, Object> props = new HashMap<>();
        props.put(ProducerConfig.BOOTSTRAP_SERVERS_CONFIG, kafkaBootstrapServers);
        // Note: The key and value serializers should typically be Serializer classes; StringSerializer is usually used.
        props.put(ProducerConfig.KEY_SERIALIZER_CLASS_CONFIG, StringDeserializer.class);
        props.put(ProducerConfig.VALUE_SERIALIZER_CLASS_CONFIG, JsonDeserializer.class);
        props.put(ProducerConfig.RETRIES_CONFIG, 5);
        props.put(ProducerConfig.RETRY_BACKOFF_MS_CONFIG, 100);
        props.put(ProducerConfig.ACKS_CONFIG, "all");
        props.put(ProducerConfig.ENABLE_IDEMPOTENCE_CONFIG, true);
        props.put(ProducerConfig.MAX_IN_FLIGHT_REQUESTS_PER_CONNECTION, 1);

        return new DefaultKafkaProducerFactory<>(props);
    }

    /**
     * Creates a KafkaTemplate for sending messages using the producer factory.
     *
     * @return a KafkaTemplate for String keys and values.
     */
    @Bean
    public KafkaTemplate<String, String> kafkaTemplate() {
        return new KafkaTemplate<>(producerFactory());
    }

    /**
     * Creates a ReplyingKafkaTemplate to handle request-reply interactions with Kafka.
     * It uses a producer factory and a message listener container for replies.
     * Sets a default reply timeout of 1 minute.
     *
     * @param pf        the ProducerFactory to send requests.
     * @param container the container listening for replies.
     * @return a ReplyingKafkaTemplate instance.
     */
    @Bean
    public ReplyingKafkaTemplate<String, String, String> replyKafkaTemplate(
            ProducerFactory<String, String> pf,
            ConcurrentMessageListenerContainer<String, String> container) {

        ReplyingKafkaTemplate<String, String, String> replyingKafkaTemplate = new ReplyingKafkaTemplate<>(pf, container);
        replyingKafkaTemplate.setDefaultReplyTimeout(Duration.ofMinutes(1));
        return replyingKafkaTemplate;
    }

    /**
     * Creates a ConcurrentMessageListenerContainer that listens on Kafka topics for replies.
     * Topics are obtained from requestReplyTopicProperties.
     *
     * @param cf the ConsumerFactory to create consumers.
     * @return a ConcurrentMessageListenerContainer listening on the reply topics.
     */
    @Bean
    public ConcurrentMessageListenerContainer<String, String> replyContainer(ConsumerFactory<String, String> cf) {
        ContainerProperties containerProperties = new ContainerProperties(requestReplyTopicProperties.getTopics());
        return new ConcurrentMessageListenerContainer<>(cf, containerProperties);
    }

    /**
     * Creates a ConcurrentKafkaListenerContainerFactory configured with a consumer factory
     * and a reply Kafka template. This factory is used to create Kafka listener containers.
     *
     * @return a ConcurrentKafkaListenerContainerFactory for String key and value types.
     */
    @Bean
    public ConcurrentKafkaListenerContainerFactory<String, String> kafkaListenerContainerFactory() {
        ConcurrentKafkaListenerContainerFactory<String, String> factory = new ConcurrentKafkaListenerContainerFactory<>();
        factory.setConsumerFactory(consumerFactory());
        factory.setReplyTemplate(kafkaTemplate());
        return factory;
    }
}
