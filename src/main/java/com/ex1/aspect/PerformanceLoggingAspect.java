package com.ex1.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class PerformanceLoggingAspect {

    @Around("execution(* com.ex1.service..*(..))")
    public Object logExecutionTime(ProceedingJoinPoint joinPoint) throws Throwable {

        long startTime = System.currentTimeMillis();

        Object result = joinPoint.proceed();

        long endTime = System.currentTimeMillis();

        String methodName = joinPoint.getSignature().getName();

        System.out.println(
                "LOG: Phương thức "
                        + methodName
                        + " chạy trong "
                        + (endTime - startTime)
                        + "ms"
        );

        return result;
    }
}