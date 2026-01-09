package com.progfilthi.rabbitmq.services.producers;

import com.progfilthi.rabbitmq.models.Order;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

@Service
public class OrderProducer {

    private final RabbitTemplate rabbitTemplate;


    public OrderProducer(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void sendOrder(Order order){
        rabbitTemplate.convertAndSend("order.exchange", "order.created", order);
    }
}
