package com.it211_ss07_01;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class PerformanceLoggingAspect {
    @Around("execution(* com.it211_ss07_01.*.*(..)")
    public Object logPerformance(ProceedingJoinPoint joinPoint) throws Throwable{
        long startTime=System.currentTimeMillis();
        Object result=joinPoint.proceed();
        long endTime=System.currentTimeMillis();
        String methodName=joinPoint.getSignature().getName();
        System.out.println("Log: "+methodName+" chay trong "+(endTime-startTime)+" ms");
        return result;
    }
}
