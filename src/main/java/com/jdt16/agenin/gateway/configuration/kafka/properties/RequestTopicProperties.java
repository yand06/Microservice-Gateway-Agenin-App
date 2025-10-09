package com.jdt16.agenin.gateway.configuration.kafka.properties;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

/**
 * Configuration properties for the request Kafka topic.
 * <p>
 * This class is bound to properties prefixed with "request-topic" in the Spring Boot configuration.
 * It stores the Kafka topic name used for creating transactions.
 * </p>
 */
@Data
@Configuration
@ConfigurationProperties(prefix = "request-topic")
public class RequestTopicProperties {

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
        return new String[]{
                createTransactionTopic
        };
    }

}
