package com.devops.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/")
    public String home() {
        return "🔥 Server running — Bhanu backend live!";
    }


    @GetMapping("/api/hello")
    public String hello() {
        return "Hello from Bhanu API 🚀";
    }
}

