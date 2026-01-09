package com.progfilthi.rabbitmq.services.consumers;

import com.progfilthi.rabbitmq.models.Order;
import com.rabbitmq.client.Channel;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.amqp.support.AmqpHeaders;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class OrderConsumers {


    @RabbitListener(queues = "order.queue",ackMode = "MANUAL")
    public void handleOrder(Order order, Channel channel, @Header(AmqpHeaders.DELIVERY_TAG) long tag) throws IOException {
      try {
          //process the order here
          channel.basicAck(tag, false);
      }catch (Exception e){
          channel.basicNack(tag, false, true);

      }
    }
}
