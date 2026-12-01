package com.busycoder.accounts.servies;

import com.busycoder.accounts.dto.AccountViewedEvent;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class AccountViewProducer {

    @Autowired
    private KafkaTemplate<String, AccountViewedEvent> kafkaTemplate;

    private static final String TOPIC = "account-events";

    public void publish(AccountViewedEvent event) {
        kafkaTemplate.send(TOPIC, event);
        System.out.println("Account Viewed Event Published");
    }

}