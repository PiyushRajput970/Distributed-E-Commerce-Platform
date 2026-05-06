package com.ecommerce.Order.controller;

import com.ecommerce.Order.Entity.CartItem;
import com.ecommerce.Order.DTO.CartRequest;
import com.ecommerce.Order.service.CartService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/carts")
@RequiredArgsConstructor
public class CartController {

    private final CartService cartService;

    @PostMapping
    public ResponseEntity<String> addToCart(@RequestHeader("X-USER-ID") String header,
                                          @RequestBody CartRequest cartRequest){

        if(!cartService.addToCart(header,cartRequest)){
            return ResponseEntity.badRequest().body("User Not found or Product not found or Product out of stock");
        }
        return ResponseEntity.status(HttpStatus.CREATED).build();

    }

    @DeleteMapping("/{productId}")
    public ResponseEntity<Boolean> deleteFromCart(@RequestHeader("X-USER-ID") String header, @PathVariable("productId") String productId){

        boolean value = cartService.deleteFromCart(header, productId);
        return value? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }

    @GetMapping
    public ResponseEntity<List<CartItem>> getCartsOfUser(@RequestHeader("X-USER-ID") String UserId){
        return new ResponseEntity<>(cartService.getCartsOfUser(UserId),HttpStatus.OK);

    }


}
