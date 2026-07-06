package com.training.apitraining.config;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class StartupChecker implements CommandLineRunner {

    private final ApiKeyProperties apiKeyProperties;

    @Override
    public void run(String... args) {
        System.out.println("ADMIN=" + apiKeyProperties.getAdmin());
        System.out.println("USER=" + apiKeyProperties.getUser());
    }
}
