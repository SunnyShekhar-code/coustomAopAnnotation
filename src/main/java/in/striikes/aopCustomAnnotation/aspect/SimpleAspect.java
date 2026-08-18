package in.striikes.aopCustomAnnotation.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class SimpleAspect {

    @Around("@annotation(in.striikes.aopCustomAnnotation.aopAnnotation.TrackExecutionTime)")
    public Object trackExecutionTime(ProceedingJoinPoint joinPoint) throws Throwable{
        System.out.println("method intercepted");
        long start=System.currentTimeMillis();
        try{
            return joinPoint.proceed();
        }finally{
            long end=System.currentTimeMillis();
            long duration= end-start;
            System.out.println("Total duration :"+duration);
        }

    }
    
}
