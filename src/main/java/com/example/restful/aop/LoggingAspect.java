package com.example.restful.aop;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {

    // 포인트컷 정의
    @Pointcut("execution(* com.example.firstproject.service.*.*(..))")
    public void allServiceMethods() {}

    // Before
    @Before("allServiceMethods()")
    public void beforeMethod(JoinPoint joinPoint) {
        System.out.println("Before: " + joinPoint.getSignature().getName());
    }

    // AfterReturning
    @AfterReturning(pointcut = "allServiceMethods()", returning = "result")
    public void afterReturning(Object result) {
        System.out.println("After Returning: " + result);
    }

    // AfterThrowing
    @AfterThrowing(pointcut = "allServiceMethods()", throwing = "ex")
    public void afterThrowing(Throwable ex) {
        System.out.println("After Throwing: " + ex.getMessage());
    }

    // After (finally)
    @After("allServiceMethods()")
    public void afterMethod() {
        System.out.println("After (finally)");
    }

    // Around
    @Around("allServiceMethods()")
    public Object aroundMethod(ProceedingJoinPoint pjp) throws Throwable {
        System.out.println("Around - Before");
        Object result = pjp.proceed(); // 실제 메서드 실행
        System.out.println("Around - After");
        return result;
    }
}