package com.training.apitraining.config;

import lombok.Getter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Getter
@Component
public class ApiKeyProperties {

    @Value("${ADMIN_API_KEY}")
    private String admin;

    @Value("${USER_API_KEY}")
    private String user;
}