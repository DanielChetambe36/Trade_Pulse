package org.tradepulse.supplier_service;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

@Configuration
public class KafkaConfig {

    public static final String SUPPLY_ORDER_TOPIC =
            "tradepulse.supplier.supply-orders";


    @Bean
    public NewTopic supplyOrderTopic() {

        return TopicBuilder
                .name(SUPPLY_ORDER_TOPIC)
                .partitions(6)
                .replicas(1)
                .build();
    }
}
