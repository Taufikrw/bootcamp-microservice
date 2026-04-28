package org.bootcamp.productservice.aspects;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

@Slf4j
@Aspect
@Component
@RequiredArgsConstructor
public class LoggingAspect {
    private final ObjectMapper mapper;

    @Around("execution(* org.bootcamp.productservice.controllers.*.*(..))")
    public Object logController(ProceedingJoinPoint joinPoint) throws Throwable {
        ServletRequestAttributes attributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();

        HttpServletRequest request = attributes.getRequest();
        HttpServletResponse response = attributes.getResponse();

        String method = request.getMethod();
        String uri = request.getRequestURI();
        String className = joinPoint.getTarget().getClass().getSimpleName();
        String methodName = joinPoint.getSignature().getName();

        long start = System.currentTimeMillis();

        log.info("Incoming request -> method [{}], path: {},{}, starting {}ms", method, uri, className, methodName, start);

        try {
            Object result = joinPoint.proceed();
            long duration = System.currentTimeMillis() - start;

            log.info("Outgoing response -> [{}] Success in {}ms", response.getStatus(), duration);

            if (result instanceof ResponseEntity<?> responseEntity) {
                Object body = responseEntity.getBody();
                String responseBodyJson = mapper.writeValueAsString(body);
                log.info("Response Body (data only): {}", responseBodyJson);
            }
            return result;
        } catch (Exception e) {
            long duration = System.currentTimeMillis() - start;

            log.error("Outgoing error -> {} {} | Failed: {} | Time: {}ms", method, uri, e.getMessage(), duration);
            throw e;
        }
    }
}
