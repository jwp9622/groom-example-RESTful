package com.example.restful.service;

import com.example.restful.repository.HelloRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class HelloService {

    private final HelloRepository helloRepository;

    public HelloService(HelloRepository helloRepository) {
        this.helloRepository = helloRepository;
    }

    public String getHelloMessage(){
        return "Hello Web Developer";
    }
    public String getGreetingMessage(){
        String base = helloRepository.getchGreeting();
        String now = LocalDateTime.now().toString();
        return base + " 현재 시간은 : "+now;
    }

}
