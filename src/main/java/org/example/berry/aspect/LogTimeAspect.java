package org.example.berry.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.example.berry.annotation.LogTime;

import java.util.logging.Logger;

@Aspect
public class LogTimeAspect {

    private static final Logger LOGGER = Logger.getLogger(LogTimeAspect.class.getName());

    @Pointcut("@annotation(logTime) && execution(* *(..))")
    public void callAt(LogTime logTime){}

    @Around("callAt(logTime)")
    public Object around(ProceedingJoinPoint pjp, LogTime logTime) throws Throwable {

        long startTime = System.currentTimeMillis();

        var object = pjp.proceed();

        long totalTimeTaken = System.currentTimeMillis() - startTime;

        LOGGER.info(String.format("Total time taken %d ms", totalTimeTaken));

        return object;
    }
}
