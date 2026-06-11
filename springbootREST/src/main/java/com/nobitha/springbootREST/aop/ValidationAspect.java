package com.nobitha.springbootREST.aop;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
@Aspect// here in this class we will verify if the value in the request or postman is negative if yes we chang ethe number
public class ValidationAspect {

    private static final Logger LOGGER = LoggerFactory.getLogger(ValidationAspect.class);

    @Around("execution(* com.nobitha.springbootREST.service.JobService.getJobByPostId(..)) && args(postId)")
    public Object validateAndUpdate(ProceedingJoinPoint jp, int postId) throws Throwable {

        if(postId < 0){
            LOGGER.info("the postId is a negative value "+postId);
            postId = -postId;
            LOGGER.info("updated the postId "+postId);
        }
        Object obj = jp.proceed(new Object[]{postId});// here proceed() method takes objects so passing postId as new Object value
        return obj;
    }

//    public Object validate(ProceedingJoinPoint jp, int postId)
//        Object obj = jp.proceed(new Object[]{postId})
}
