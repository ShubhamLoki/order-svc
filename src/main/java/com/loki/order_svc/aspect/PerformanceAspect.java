package com.loki.order_svc.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect 
@Component 
public class PerformanceAspect {

    @Around ("execution(* com.loki.order_svc.services.*.*(..))")
    public Object measureExecutionTime(
            ProceedingJoinPoint joinPoint) throws Throwable {

        long start = System.currentTimeMillis();

        Object result = joinPoint.proceed();

        long end = System.currentTimeMillis();

        System.out.println(
            joinPoint.getSignature().getName()
            + " execution time: "
            + (end - start) + " ms"
        );

        return result;
    }

    
}
