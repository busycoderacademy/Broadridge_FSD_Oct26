package com.busycoder.accounts.services;

import com.busycoder.accounts.dto.AccountViewedEvent;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class NotificationConsumer {

    @KafkaListener( topics = "account-events",groupId = "notification-group")
    public void consume(AccountViewedEvent event) {
        System.out.println("--------------------------------");
        System.out.println("Account Details Viewed");
        System.out.println("Mobile : " + event.getMobile());
        System.out.println("Account : " + event.getAccountNumber());
        System.out.println("Viewed At : " + event.getViewedTime());
        System.out.println("Notification Sent Successfully");
        System.out.println("--------------------------------");
    }

}