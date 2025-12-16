package com.example.spring_rabbitmq_consumer;

import com.example.spring_rabbitmq_consumer.CustomMessage;
import com.example.spring_rabbitmq_consumer.MQConfig;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class MessageListener {

    @RabbitListener(queues = MQConfig.QUEUE)
    public void listener(CustomMessage message) {
        System.out.println(message);
    }
}