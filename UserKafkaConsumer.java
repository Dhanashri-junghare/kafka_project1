package com.example.learnkafka.notification_service.consumer;

import com.example.learnkafka.notification_service.user_service.event.UserCreatedEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class UserKafkaConsumer {

    @KafkaListener(topics = "user-created-topic")
    public void handleUserCreated(UserCreatedEvent userCreatedEvent) {

        log.info("handleUserCreated: {}", userCreatedEvent);
    }

    @KafkaListener(topics ="user-random-topic")
    public void handleUserRandom1(String message){

        log.info("handleUserRandom1: {}", message);
    }

    @KafkaListener(topics ="user-random-topic")
    public void handleUserRandom2(String message){

        log.info("handleUserRandom2: {}", message);
    }

    @KafkaListener(topics ="user-random-topic")
    public void handleUserRandom3(String message){

        log.info("handleUserRandom3: {}", message);
    }

}
