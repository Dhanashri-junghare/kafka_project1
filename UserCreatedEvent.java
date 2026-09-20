package com.example.learnkafka.user_service.event;

import lombok.Data;

@Data
public class UserCreatedEvent {
    private long id;
    private String name;
    private String email;
}
