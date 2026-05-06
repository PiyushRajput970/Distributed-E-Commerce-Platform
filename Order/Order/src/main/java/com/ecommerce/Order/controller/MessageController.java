package com.ecommerce.Order.controller;

import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
import io.github.resilience4j.retry.annotation.Retry;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MessageController {

    private String message = "Hello order";

    @GetMapping("/message")
    @RateLimiter(name = "rateBreaker" , fallbackMethod = "getMessageFallback")
    public String getmessage(){
        return message;
    }

    public String getMessageFallback(Exception e){
        return "Fallback message";
    }
}
