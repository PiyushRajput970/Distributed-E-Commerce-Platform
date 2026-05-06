package com.ecommerce.notification;

import lombok.extern.slf4j.Slf4j;
//import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.Objects;
import java.util.function.Consumer;

@Service
@Slf4j
public class OrderEventConsumer {

//    @RabbitListener(queues = "${rabbitmq.queue.name}")
//    public void getMessage(Map<String, Object> map){
//
//        System.out.println("Received order event : "+map);
//
//        String userId = map.get("UserId").toString();  // ✅ FIX
//        String status = map.get("Status").toString();
//
//        System.out.println("OrderId: "+userId);
//        System.out.println("Status: "+status);
//
//    }

    @Bean
    public Consumer<Map<String, Object>> getMessage(){
        return event ->{
            log.info("Order ID from spring cloud stream :"+event.get("UserId").toString());
            log.info("Status from spring cloud stream :"+event.get("Status").toString());

        };
    }
}
