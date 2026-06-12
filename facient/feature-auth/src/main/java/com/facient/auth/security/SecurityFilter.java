package com.facient.auth.security;

import com.facient.common.constants.AppConstants;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.UUID;


@Component
public class SecurityFilter extends OncePerRequestFilter {

    private static final Logger LOGGER =
            LoggerFactory.getLogger(SecurityFilter.class);

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {

        String traceId = resolveTraceId(request);
        LOGGER.debug("Trace started: {}", traceId);
        MDC.put(AppConstants.TRACE_ID, traceId);
        response.setHeader(AppConstants.X_TRACE_ID, traceId);

        try {

            filterChain.doFilter(request, response);
            LOGGER.info("Trace completed: {}", traceId);
        } finally {
            MDC.clear();
        }
    }

    // ---------------- HELPERS ----------------

    private String resolveTraceId(HttpServletRequest request) {
        String traceId = request.getHeader(AppConstants.X_TRACE_ID);

        if (traceId == null || traceId.isBlank()) {
            traceId = UUID.randomUUID().toString();
        }

        return traceId;
    }
}

