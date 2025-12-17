package tn.esprit.araartasnim_4twin5.Aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Slf4j
public class PerfomanceAspect {


    @Pointcut("execution(* tn.esprit.araartasnim_4twin5.services.*.*(..))")
    public void methodCall(){}

    @Around("methodCall()")
    public void  perfomanceAspect(ProceedingJoinPoint joinPoint) throws Throwable
    {
        long start=System.currentTimeMillis();
        joinPoint.proceed();
        long end=System.currentTimeMillis();
        log.info("perfomanceAspect "+(end-start)+"ms");
    }
}
