package com.example.restful.controller;

import com.example.restful.service.HelloService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@Controller
public class HelloController {

    private final HelloService helloService;

    public HelloController(HelloService helloService) {
        this.helloService = helloService;
    }

    @GetMapping("/hello")
    public String hello(){
        return helloService.getHelloMessage();
    }

    @GetMapping("/greet")
    public String greet(){
        return helloService.getGreetingMessage();
    }
    @GetMapping("/")
    public String index(){
        return "index";
    }

}
