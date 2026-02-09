package com.example.notificatioon;

import com.example.notificatioon.service.NotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.annotation.KafkaListeners;
import org.springframework.stereotype.Service;

@Service
public class KafkaListner {

    @Autowired
    NotificationService notificationService;

    @KafkaListener(
        topics = "order",
        groupId = "notificationGroup"
    )
    public void listen(OrderEvent message) {

        System.out.println("Received message: " + message);

        notificationService.sendNotification(message.getCustomerEmail(),message.getOrderId() , message.getMessage());



    }
}
