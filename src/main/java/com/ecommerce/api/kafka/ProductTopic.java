package com.ecommerce.api.kafka;

import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.kafka.config.TopicBuilder;

@Slf4j
public class ProductTopic {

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
}
