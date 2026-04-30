package com.shopwave.config;

import java.io.IOException;
import java.util.Random;

import org.springframework.stereotype.Component;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;

@Component
public class LatencyJitterFilter implements Filter {

    private final Random random = new Random();

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest http = (HttpServletRequest) request;

        if (http.getRequestURI().startsWith("/actuator")) {
            chain.doFilter(request, response);
            return;
        }

        int baseLatencyMs = 200;
        int jitterMs = random.nextInt(101);

        try {
            Thread.sleep(baseLatencyMs + jitterMs);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        chain.doFilter(request, response);
    }
}
