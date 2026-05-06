package com.ecommerce.Order.service;

import com.ecommerce.Order.DTO.CartRequest;
import com.ecommerce.Order.DTO.ProductResponse;
import com.ecommerce.Order.DTO.UserResponse;
import com.ecommerce.Order.Entity.CartItem;
import com.ecommerce.Order.Repository.CartItemRepository;
import com.ecommerce.Order.client.ProductServiceClient;
import com.ecommerce.Order.client.UserServiceClient;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
@RequiredArgsConstructor
public class CartService {

    private final CartItemRepository cartItemRepository;
    private final ProductServiceClient productServiceClient;
    private final UserServiceClient userServiceClient;
   // private final ProductRepository productRepository;
   // private final UserRepository userRepository;


    @CircuitBreaker(name = "productService" , fallbackMethod = "addToCartFallBack")
    public boolean addToCart(String UserID, CartRequest cartRequest) {

        ProductResponse pr = productServiceClient.getProductById(cartRequest.getProductId());
        if(pr == null){
            return false;
        }

        if(pr.getStockQuantity() < cartRequest.getQuantity()){
            return false;
        }
        UserResponse userResponse = userServiceClient.getUserById(UserID);

        if(userResponse == null)
        {
            return false;
        }
//        Product product = pr.get();
//        if(product.getStockQuantity() < cartRequest.getQuantity()){
//            return false;
//        }
//
//        Optional<User> user = userRepository.findById(Long.valueOf(UserID));
//
//        if(user.isEmpty()){
//            return false;
//        }
//        User user1 = user.get();

        CartItem existingCart =cartItemRepository.findByUserIdAndProductId(UserID , cartRequest.getProductId());

        if(existingCart!=null){
            //update
            existingCart.setQuantity(existingCart.getQuantity()+cartRequest.getQuantity());
            existingCart.setPrice(BigDecimal.valueOf(1000.00));
            cartItemRepository.save(existingCart);
        }else{

            //new insert
            CartItem newCart = new CartItem();
            newCart.setUserId(UserID);
            newCart.setProductId(cartRequest.getProductId());
            newCart.setQuantity(cartRequest.getQuantity());
            newCart.setPrice(BigDecimal.valueOf(1000.00));
            cartItemRepository.save(newCart);
        }

        return true;

    }

    public boolean addToCartFallBack(String UserID, CartRequest cartRequest , Exception e){

        e.printStackTrace();
        return false;

    }

    public boolean deleteFromCart(String UserID, String productId) {
       // Optional<Product> pr = productRepository.findById(productId);
        //Optional<User> user = userRepository.findById(Long.valueOf(UserID));
       CartItem cr =  cartItemRepository.findByUserIdAndProductId(UserID, productId);
        if(cr!=null){
            cartItemRepository.delete(cr);
            return true;
        }
        return false;

    }

    public List<CartItem> getCartsOfUser(String userId) {
        List<CartItem> cartItems = cartItemRepository.findByUserId(userId);
        return cartItems;
    }

    public void clearCart(String userId) {
        cartItemRepository.deleteByUserId(userId);
    }
}
