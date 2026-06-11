package com.nobitha.springbootREST.aop;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;


@Aspect// it is a class where we put all this Advices
@Component
public class LoggingAspect {
	
	private static final Logger LOGGER = LoggerFactory.getLogger(LoggingAspect.class);

	//private static final LOGGER LOGGER = LoggerFactory.getLogger(LoggingAspect.class)
	// here we are using @Before advice or before the method execution we have to paas the 
	//(return type class_name.method(args))
	//@Before("execution(* com.nobitha.springbootREST.JobService.*(..))") --> explaining the statement below
	//(*-> all the types of return types || we can mention the class with package(or) * next the method name we can put the * for all the methods in that class
	// (..)--> double dots for all the arguments to include 
	// here @Before --> is a Advice
	//@Before("execution(* com.nobitha.springbootREST.service.JobService.*(..))") --> here all method it is applicable
	//@Before("execution(* com.nobitha.springbootREST.service.JobService.getJobByPostId(..))")// --> for calling single method and printing its method name and if values need in the log msg
	@Before("execution(* com.nobitha.springbootREST.service.JobService.getJobByPostId(..)) || execution(* com.nobitha.springbootREST.service.JobService.updateJob(..))")//--> here it will work for either getJobbyId method or updateJob method becoz we gave OR condintion in the middle
	public void logMethodCall(JoinPoint jp) {
		LOGGER.info("Method is called!! "+ jp.getSignature().getName());
	}
	public void logMethod(JoinPoint jp){
		LOGGER.info("Method is called : "+jp.getSignature().getName());
	}

	//@Before("execuion(* com.nobitha.springBootREST.service.*(..)", )
	// so here we are using @After means after the method is called this will get called
	// it is like finally where if it throws exception or not
	@After("execution(* com.nobitha.springbootREST.service.JobService.getJobByPostId(..)) || execution(* com.nobitha.springbootREST.service.JobService.updateJob(..))")//--> here it will work for either getJobbyId method or updateJob method becoz we gave OR condintion in the middle
	public void logMethodCallExecuted(JoinPoint jp) {
		LOGGER.info("Method is Executed!! "+ jp.getSignature().getName());
	}
//private static final Logger LOGGER1  = LoggerFactory.getLogger(LoggingAspect.class);
	// here we use this or it is called when we have an issue or exception in that particular method
	@AfterThrowing("execution(* com.nobitha.springbootREST.service.JobService.getJobByPostId(..)) || execution(* com.nobitha.springbootREST.service.JobService.updateJob(..))")//--> here it will work for either getJobbyId method or updateJob method becoz we gave OR condintion in the middle
	public void logMethodCallThrowingExceptionOrIssue(JoinPoint jp) {
		LOGGER.info("Method has some issues!! "+ jp.getSignature().getName());
	}

	// if it has no errors or exceptions
	@AfterReturning("execution(* com.nobitha.springbootREST.service.JobService.getJobByPostId(..)) || execution(* com.nobitha.springbootREST.service.JobService.updateJob(..))")//--> here it will work for either getJobbyId method or updateJob method becoz we gave OR condintion in the middle
	public void logMethodCallExecutedSuccessFully(JoinPoint jp) {
		LOGGER.info("Method Executed successfully!! "+ jp.getSignature().getName());
	}
}


// so in AOP we have some concepts and key terms like
//Aspect
//Advice
//Joint point
//Target objects --> it is something like the object of the getJobById or some mthod which is called
//Interceptor
//Introduction
//Weaving --> it is the connection or the connections are happening at the right time
//Point cut --> it is expression where put like this for example "com.nobitha.springbootREST.service.JobService"
//AOP proxy --. this is where the target objects get wrapped in proxy object

// we will use this key word for the AOP to work AOP - aspect oriented programming
// generally AOP is like if we want to print some logs when the method is called or before calling the method or after calling the method
// or during the call etc and we can also add some exception handling so on
// so like this if we have to write for each and every method so it will make complex and if the client dont want those calling for some method we need to remove wgich wiill
// a problem like manually so
// if we can create a class for AOP and just we can metion the this class name in the xml or in spring it automatically build the link
// then we dont need to write for every method
// if we write once we can use for the whole project also..
