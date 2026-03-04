package com.example.demo.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class LoggingAspect {
    private static final Logger logger = LoggerFactory.getLogger(LoggingAspect.class);

    @Before("execution(* com.example.demo.service.*.*(..))")
    public void loggingService(JoinPoint joinPoint)
    {
        String methodName = joinPoint.getSignature().getName();
        logger.info("Executing service method: " + methodName);
    }

    @Before("within(com.example.demo.service.*)")
    public void loggingServices()
    {
        logger.info("Method inside service package has been executed");
    }

    @Before("@within(org.springframework.stereotype.Service)")
    public void loggingAllServices()
    {
        logger.info("Class annotated with @Service executed");
    }

    @Before("target(com.example.demo.service.BankService)")
    public void logBankServiceObject(JoinPoint joinpoint)
    {
        logger.info("Target object is: " + joinpoint.getTarget().getClass().getSimpleName());
    }

    @Before("@annotation(com.example.demo.annotation.TrackExecution)")

    public void customAnnotationLogging()
    {
        logger.info("Tracked method executed");
    }


}
