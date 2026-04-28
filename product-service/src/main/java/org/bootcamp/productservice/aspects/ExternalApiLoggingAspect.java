package org.bootcamp.productservice.aspects;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Slf4j
@Aspect
@Component
public class ExternalApiLoggingAspect {

    @Around("within(org.bootcamp.productservice.rest.UserClient+)")
    public Object logExternalApi(ProceedingJoinPoint joinPoint) throws Throwable {
        String methodName = joinPoint.getSignature().getName();
        long start = System.currentTimeMillis();

        log.info("[External API] Calling: {}", methodName);

        try {
            Object result = joinPoint.proceed();
            long duration = System.currentTimeMillis() - start;

            log.info("[External API] Success: {} took {}ms", methodName, duration);
            return result;
        } catch (Throwable e) {
            long duration = System.currentTimeMillis() - start;
            log.error("[External API] Failed: {} after {}ms - Error: {}", methodName, duration, e.getMessage());
            throw e;
        }
    }
}
