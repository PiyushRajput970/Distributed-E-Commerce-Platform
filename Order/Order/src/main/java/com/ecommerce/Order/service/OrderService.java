package com.ecommerce.Order.service;

import com.ecommerce.Order.DTO.OrderItemsDto;
import com.ecommerce.Order.DTO.OrderResponse;
import com.ecommerce.Order.Entity.CartItem;
import com.ecommerce.Order.Entity.Order;
import com.ecommerce.Order.Entity.OrderItems;
import com.ecommerce.Order.Entity.OrderStatus;
import com.ecommerce.Order.Repository.OrderRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
//import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.cloud.stream.function.StreamBridge;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Transactional
@RequiredArgsConstructor
public class OrderService {

    private final CartService cartService;
   // private final UserRepository userRepository;
    private final OrderRepository orderRepository;
   // private final RabbitTemplate rabbitTemplate;

    private final StreamBridge streamBridge;


    public Optional<OrderResponse> createOrder(String userId) {

        //validating cart items
         List<CartItem> cartItems = cartService.getCartsOfUser(userId);
         if(cartItems.isEmpty()){
            return Optional.empty();
         }

//         //Validating User
//         Optional<User> userOptional = userRepository.findById(Long.valueOf(userId));
//         if(userOptional.isEmpty()){
//             return Optional.empty();
//         }
//         User user = userOptional.get();

         //Calculating total price
        BigDecimal totalPrice = cartItems.stream()
                .map(CartItem::getPrice)
                .reduce(BigDecimal.ZERO,BigDecimal::add);

        //Creating order
        Order order = new Order();
        order.setUserId(userId);
        order.setStatus(OrderStatus.CONFIRMED);
        order.setTotalAmount(totalPrice);

        List<OrderItems> orderItems = cartItems.stream()
                .map(items->{
                    OrderItems orderItems1 = new OrderItems();
                    orderItems1.setOrder(order);
                    orderItems1.setProductId(items.getProductId());
                    orderItems1.setPrice(items.getPrice());
                    orderItems1.setQuantity(items.getQuantity());
                    return orderItems1;
                }).collect(Collectors.toList());

        order.setOrderItems(orderItems);
        Order order2 = orderRepository.save(order);

        //Clear cart
        cartService.clearCart(userId);

//        rabbitTemplate.convertAndSend("order.exchange","order.tracking",
//                Map.of("UserId" , order2.getId(), "Status","Created"));

        streamBridge.send("createOrder-out-0",Map.of("UserId", order2.getId(), "Status", "Created"));


        return Optional.of(mapToOrderResponse(order2));

    }

    private OrderResponse mapToOrderResponse(Order order2) {

        OrderResponse orderResponse = new OrderResponse();
        orderResponse.setId(order2.getId());
        orderResponse.setTotalAmount(order2.getTotalAmount());
        orderResponse.setStatus(order2.getStatus());
        orderResponse.setCreatedAt(order2.getCreatedAt());
        orderResponse.setOrderItems(order2.getOrderItems().stream()
                .map(items->{
                    OrderItemsDto orderItemsDto = new OrderItemsDto();
                    orderItemsDto.setId(items.getId());
                    orderItemsDto.setProductId(items.getProductId());
                    orderItemsDto.setQuantity(items.getQuantity());
                    orderItemsDto.setPrice(items.getPrice());
                    orderItemsDto.setSubTotal(items.getPrice().multiply(BigDecimal.valueOf(items.getQuantity())));
                    return orderItemsDto;
                }).collect(Collectors.toList()));
        return orderResponse;
    }
}
