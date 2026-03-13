package com.bench.recetas.filter;

import org.slf4j.MDC;
import org.springframework.stereotype.Component;
import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;

import java.io.IOException;
import java.util.UUID;

@Component
public class MDCFilter implements Filter {

    private static final String REQUEST_ID = "requestId";

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        try {
            String requestId = UUID.randomUUID().toString();
            MDC.put(REQUEST_ID, requestId); // añade requestId al contexto de logs

            chain.doFilter(request, response);

        } finally {
            MDC.remove(REQUEST_ID);
        }
    }
}