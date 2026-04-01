package com.js.order_sender_service.controllers;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.stereotype.Component;

@Component
public class OrderSender {

    private final JmsTemplate jmsTemplate;

    private String orderQueue = "test.queue";

    public OrderSender(JmsTemplate jmsTemplate) {
        this.jmsTemplate = jmsTemplate;
    }

    public void sendOrder(String orderMessage) {
        jmsTemplate.convertAndSend(orderQueue, orderMessage);
        System.out.println("Order sent to queue: " + orderQueue + " | Message: " + orderMessage);
    }
}
