package com.training.apitraining.config;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class StartupChecker implements CommandLineRunner {

    private final ApiKeyProperties apiKeyProperties;

    @Autowired
    private Environment env;

    @Override
    public void run(String... args) {

//        System.out.println("ENV_ADMIN=" + env.getProperty("ADMIN_API_KEY"));
//        System.out.println("ENV_USER=" + env.getProperty("USER_API_KEY"));
//
//        System.out.println("PROP_ADMIN=" + apiKeyProperties.getAdmin());
//        System.out.println("PROP_USER=" + apiKeyProperties.getUser());

    }
}
