package com.silkandshine.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.silkandshine.base.dto.BaseResponse;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.NonNull;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.time.Instant;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

@Component
@Order(1)
public class RateLimitFilter extends OncePerRequestFilter {

    private static final int MAX_REQUESTS = 20;
    private static final long WINDOW_MILLIS = 3_600_000;

    private final ConcurrentHashMap<String, List<Instant>> requestCounts = new ConcurrentHashMap<>();
    private final ObjectMapper objectMapper;

    public RateLimitFilter(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    @Override
    protected void doFilterInternal(
            @NonNull HttpServletRequest request,
            @NonNull HttpServletResponse response,
            @NonNull FilterChain filterChain) throws ServletException, IOException {

        String ip = getClientIp(request);
        Instant now = Instant.now();
        Instant windowStart = now.minusMillis(WINDOW_MILLIS);

        List<Instant> timestamps = requestCounts.computeIfAbsent(ip, k -> new CopyOnWriteArrayList<>());

        //Remove entries outside the window
        timestamps.removeIf(t -> t.isBefore(windowStart));

        if (timestamps.size() >= MAX_REQUESTS) {
            response.setStatus(HttpStatus.TOO_MANY_REQUESTS.value());
            response.setContentType(MediaType.APPLICATION_JSON_VALUE);
            BaseResponse<Void> body = BaseResponse.error("Too many request. Please try again later.");
            objectMapper.findAndRegisterModules(); // for LocalDateTime serialization
            objectMapper.writeValue(response.getWriter(), body);
            return;
        }

        timestamps.add(now);
        filterChain.doFilter(request, response);
    }

    @Override
    protected boolean shouldNotFilter(@NonNull HttpServletRequest request) {
        // Only apply to POST /contacts/form
        return !(request.getMethod().equals("POST") && request.getRequestURI().equals("/contacts/form"));
    }

    private String getClientIp(HttpServletRequest request) {
        String xForwardedFor = request.getHeader("X-Forwarded-For");
        if (xForwardedFor != null && !xForwardedFor.isBlank()) {
            return xForwardedFor.split(",")[0].trim();
        }
        return request.getRemoteAddr();
    }

    @Scheduled(fixedRate = 600_000)
    public void cleanup() {
        Instant cutoff = Instant.now().minusMillis(WINDOW_MILLIS);
        requestCounts.forEach((ip, timestamps) -> {
            timestamps.removeIf(t -> t.isBefore(cutoff));
            if (timestamps.isEmpty()) {
                requestCounts.remove(ip);
            }
        });
    }
}
