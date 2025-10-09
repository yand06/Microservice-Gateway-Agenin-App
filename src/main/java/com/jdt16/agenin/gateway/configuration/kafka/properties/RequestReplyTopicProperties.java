package com.jdt16.agenin.gateway.configuration.kafka.properties;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

/**
 * Configuration properties for the request-reply Kafka topic.
 * <p>
 * This class binds to properties prefixed with "request-reply-topic" in the Spring Boot configuration.
 * It holds the name of the Kafka topic used for creating transactions.
 * </p>
 */
@Data
@Configuration
@ConfigurationProperties(prefix = "request-reply-topic")
public class RequestReplyTopicProperties {

    /**
     * The Kafka topic name used for creating transactions.
     */
    private String createTransactionTopic;

    /**
     * Returns an array of Kafka topics configured in this properties class.
     *
     * @return a String array containing the createTransactionTopic.
     */
    public String[] getTopics(){
        return new String[]{createTransactionTopic};
    }
}
