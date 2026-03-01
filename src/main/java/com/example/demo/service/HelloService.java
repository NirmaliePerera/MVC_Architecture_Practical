package com.example.demo.service;

import com.example.demo.model.HelloMessage;
import org.springframework.stereotype.Service;

@Service
public class HelloService {

    public HelloMessage getWelcomeMessage() {
        return new HelloMessage("Spring MVC Demo", "Hello World from Controller → Service → View");
    }
}
