package com.training.apitraining.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/test")
public class TestController {
    @GetMapping("/400")
    public void badRequest() {
        throw new IllegalArgumentException("Test 400");
    }

    @GetMapping("/404")
    public void notFound() {
        throw new RuntimeException("Resource not found");
    }

    @GetMapping("/500")
    public void serverError() {
        throw new RuntimeException("Test 500");
    }

    @GetMapping("/timeout")
    public String timeout() throws Exception {
        Thread.sleep(10000);
        return "timeout";
    }

    @GetMapping("/health")
    public String health() {
        return "OK";
    }
}
