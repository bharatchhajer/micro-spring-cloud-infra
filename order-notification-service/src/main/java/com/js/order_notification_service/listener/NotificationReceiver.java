package com.js.order_notification_service.listener;

import org.springframework.jms.annotation.JmsListener;
import org.springframework.stereotype.Component;

@Component
public class NotificationReceiver {

    @JmsListener(destination = "test.queue")
    public void receiveOrder(String message) {
        System.out.println("Notification Received: " + message);
        // Logic: send email/SMS/etc.
    }
}
