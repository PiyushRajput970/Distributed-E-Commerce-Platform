package com.ecommerce.Order.controller;

import com.ecommerce.Order.DTO.OrderResponse;
import com.ecommerce.Order.service.OrderService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    public ResponseEntity<OrderResponse> createOrder(@RequestHeader("X-USER-ID") String userId){

        return orderService.createOrder(userId)
                .map(response->new ResponseEntity<>(response,HttpStatus.OK))
                .orElseGet(()-> ResponseEntity.badRequest().build());
    }
}
