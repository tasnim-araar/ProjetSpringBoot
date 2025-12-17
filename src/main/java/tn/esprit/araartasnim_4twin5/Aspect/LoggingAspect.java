package tn.esprit.araartasnim_4twin5.Aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Slf4j
public class LoggingAspect {

    @Pointcut("execution(* tn.esprit.araartasnim_4twin5.services.*.*(..))")
    public void methodCall(){}

    @Before("methodCall()") //type de l'advice
    public void logMethodEntry(JoinPoint joinPoint)
    {
            log.info("In method : " + joinPoint.getSignature().getName()); //advice
    }

 //"execution(* tn.esprit.araartasnim_4twin5.services.*.*(..))") hedhy pointcut
 //@Before type de l'advice
 //class LoggingAspect  c'est l'aspect


    @After("methodCall()")
    public void logMethodExit(JoinPoint joinPoint)
    {
        log.info("Out of method : " + joinPoint.getSignature().getName()); //advice
    }

    @AfterReturning("methodCall()")
    public void logMethodExitReturn(JoinPoint joinPoint)
    {
        log.info("Out of method after returning : " + joinPoint.getSignature().getName());
    }

    @AfterThrowing(pointcut ="methodCall()",throwing = "execution")
    public void logMethodThroing(JoinPoint joinPoint, Throwable execution)
    {
        log.info("after throwing of : " + joinPoint.getSignature().getName());
        log.error(execution.getMessage());
    }


}
