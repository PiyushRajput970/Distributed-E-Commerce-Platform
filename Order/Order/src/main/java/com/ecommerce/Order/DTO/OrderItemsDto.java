package com.ecommerce.Order.DTO;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class OrderItemsDto {
    private Long id;
    private String productId;
    private Integer quantity;
    private BigDecimal price;
    private BigDecimal subTotal;

}

