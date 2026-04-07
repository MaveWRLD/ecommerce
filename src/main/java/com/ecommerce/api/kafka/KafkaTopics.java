package com.ecommerce.api.kafka;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.kafka.config.TopicBuilder;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class KafkaTopics {

    @Bean
    public NewTopic saveProduct() {
        return TopicBuilder.name("save-product")
                .build();
    }

    @Bean
    public NewTopic deleteProduct() {
        return TopicBuilder.name("delete-product")
                .build();
    }

    @Bean
    public NewTopic saveCart() {
        return TopicBuilder.name("save-cart")
            .build();
    }
}
