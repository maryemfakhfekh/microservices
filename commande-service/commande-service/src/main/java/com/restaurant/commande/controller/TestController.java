package com.restaurant.commande.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/test")
public class TestController {



    @GetMapping("/ping")
    public String ping() {
        return "PONG - Service is running and responding";
    }

    @GetMapping("/check")
    public String check() {
        return "{\"status\":\"UP\", \"service\":\"commande-service\", \"port\":9092}";
    }
}