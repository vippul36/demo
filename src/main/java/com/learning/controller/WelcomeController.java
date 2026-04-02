package com.learning.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class WelcomeController {
    @GetMapping("/welcome1")
    public String welcomeMessage() {
        return "Welcome to Java World!";
    }

    @GetMapping("/welcome2")
    public String welcomeMessage2() {
        return "Welcome to Java World! 2";
    }
}
