package com.js.order_sender_service.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderSender orderSender;

    public OrderController(OrderSender orderSender) {
        this.orderSender = orderSender;
    }

    @PostMapping("/send")
    public String sendOrder(@RequestBody String order) {
        orderSender.sendOrder(order);
        return "Order sent successfully!";
    }

    @GetMapping("/test")
    public String test() {
    	orderSender.sendOrder("test");
        return "Order Sender Service is running!";
    }
}
