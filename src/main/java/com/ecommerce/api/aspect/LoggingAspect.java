package com.ecommerce.api.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Aspect
@Component
@Slf4j
public class LoggingAspect {

    @Around("execution(* com.ecommerce.api.service..*(..)) || execution(* com.ecommerce.api.controller..*(..))")
    public Object logMethodExecution(ProceedingJoinPoint joinPoint) throws Throwable {
        MethodSignature signature = (MethodSignature) joinPoint.getSignature();
        String className = signature.getDeclaringType().getSimpleName();
        String methodName = signature.getName();

        log.debug("{}.{}() called with args: {}", className, methodName,
                Arrays.toString(joinPoint.getArgs()));

        long start = System.currentTimeMillis();
        try {
            Object result = joinPoint.proceed();
            log.debug("{}.{}() completed in {}ms", className, methodName,
                    System.currentTimeMillis() - start);
            return result;
        } catch (Exception e) {
            log.error("{}.{}() threw {} after {}ms: {}", className, methodName,
                    e.getClass().getSimpleName(), System.currentTimeMillis() - start,
                    e.getMessage());
            throw e;
        }
    }
}
