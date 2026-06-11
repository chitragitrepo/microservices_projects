package com.nobitha.springbootREST.aop;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class PerformanceMonitorAspect {

    private static final Logger LOGGER = LoggerFactory.getLogger(PerformanceMonitorAspect.class);
    @Around("execution(* com.nobitha.springbootREST.service.JobService.*(..))")
    public Object monitorTime(ProceedingJoinPoint jp) throws Throwable {// we need to pass ProceedingJoinPoint becoz it will process the data in the method and it is type of JointPoint

        long startTime = System.currentTimeMillis();
        Object obj = jp.proceed();// here this proceed method return an object so we make the class as Object

        long endTime = System.currentTimeMillis();
        LOGGER.info("the time taken by the method is "+jp.getSignature().getName()+" : " +(endTime-startTime)+ " milliSecs");
        return obj;// and we should return the object
    }
}

// so basically in this class we will use @Around -> which is a type of Advice
// this @Around will give or tell what is happening inthe middle of start and end of the method call
// so for example if we want to calculate how much time the method took to execute we can use@Around
