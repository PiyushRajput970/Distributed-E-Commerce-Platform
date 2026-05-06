package com.ecommerce.Order.client;

import com.ecommerce.Order.DTO.ProductResponse;
import com.ecommerce.Order.DTO.UserResponse;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;

@HttpExchange
public interface UserServiceClient {

    @GetExchange("/api/users/{id}")
    UserResponse getUserById(@PathVariable String id);
}
