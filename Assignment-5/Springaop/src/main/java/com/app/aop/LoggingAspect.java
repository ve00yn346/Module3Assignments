package com.app.aop;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {

    private static final Logger logger =
            LoggerFactory.getLogger(LoggingAspect.class);

    @Pointcut("execution(* com.app.service.BookJdbcService.*(..))")
    public void jdbcServiceLayer() {}

    @Before("jdbcServiceLayer()")
    public void beforeMethod(JoinPoint joinPoint) {
        logger.info("BEFORE : {}", joinPoint.getSignature());
    }

    @After("jdbcServiceLayer()")
    public void afterMethod(JoinPoint joinPoint) {
        logger.info("AFTER : {}", joinPoint.getSignature());
    }

    @AfterReturning(
            value = "jdbcServiceLayer()",
            returning = "result")
    public void afterReturning(Object result) {
        logger.info("RETURN VALUE : {}", result);
    }

    @AfterThrowing(
            value = "jdbcServiceLayer()",
            throwing = "ex")
    public void afterThrowing(Exception ex) {
        logger.error("EXCEPTION : {}", ex.getMessage());
    }

    @Around("jdbcServiceLayer()")
    public Object measureTime(ProceedingJoinPoint pjp) throws Throwable {

        long start = System.currentTimeMillis();
        Object result = pjp.proceed();
        long end = System.currentTimeMillis();

        logger.info(
                "EXECUTION TIME {} : {} ms",
                pjp.getSignature(),
                (end - start)
        );

        return result;
    }
}
