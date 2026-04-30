package com.shopwave.config;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.time.Instant;

// @Component
public class DeadlineFilter implements Filter {

    private static final long DEADLINE_MS = 1000; // 1 saniye

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        long start = System.currentTimeMillis();
        long deadline = start + DEADLINE_MS;

        request.setAttribute("deadline", deadline);

        chain.doFilter(request, response);

        long end = System.currentTimeMillis();

        if (end > deadline) {
            HttpServletResponse httpResponse = (HttpServletResponse) response;
            httpResponse.setStatus(HttpServletResponse.SC_GATEWAY_TIMEOUT);
        }

        System.out.println("Request time: " + (end - start) + " ms | Deadline: " + DEADLINE_MS + " ms");
    }
}
