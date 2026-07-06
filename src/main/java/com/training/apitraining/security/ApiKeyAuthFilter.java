package com.training.apitraining.security;

import com.training.apitraining.config.ApiKeyProperties;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
@RequiredArgsConstructor
public class ApiKeyAuthFilter extends OncePerRequestFilter {

    private static final String HEADER_NAME = "x-api-key";

    private final ApiKeyProperties apiKeyProperties;

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain)
            throws ServletException, IOException {

        String apiKey = request.getHeader(HEADER_NAME);

        System.out.println("URI=" + request.getRequestURI());
        System.out.println("API_KEY=" + apiKey);

        if (apiKey != null) {

            if (apiKey.equals(apiKeyProperties.getAdmin())) {

                SecurityContextHolder.getContext().setAuthentication(
                        new ApiKeyAuthenticationToken(apiKey, "ADMIN"));

            } else if (apiKey.equals(apiKeyProperties.getUser())) {

                SecurityContextHolder.getContext().setAuthentication(
                        new ApiKeyAuthenticationToken(apiKey, "USER"));
                System.out.println(
                        SecurityContextHolder.getContext().getAuthentication()
                );
                System.out.println(
                        SecurityContextHolder.getContext()
                                .getAuthentication()
                                .isAuthenticated()
                );
            }
        }

        filterChain.doFilter(request, response);
    }
}