package com.abhijeet.order.OrderService.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping("/orders")
public class OrderController {

    @Autowired
    private RestTemplate restTemplate;

    @GetMapping("/{orderId}")
    public String orderData(@PathVariable int orderId) {

        //calling user service
        String userResponse = restTemplate.getForObject(
                "http://USER-SERVICE/users/"+orderId,
                String.class
        );

        //calling payment service
        String paymentResponse = restTemplate.getForObject(
                "http://PAYMENT-SERVICE/payments/" + orderId,
                String.class
        );

        return "Order placed successfully | "
                + userResponse + "|"
                + paymentResponse;

    }
}
