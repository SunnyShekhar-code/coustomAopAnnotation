package in.striikes.aopCustomAnnotation.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

import in.striikes.aopCustomAnnotation.aopAnnotation.TrackExecutionTime;

@Component
@Aspect
public class SimpleAspect {

    @Around("@annotation(trackExecutionTime)")  // type matching and binding form
    public Object trackExecutionTime(ProceedingJoinPoint joinPoint,TrackExecutionTime trackExecutionTime) throws Throwable{
        System.out.println("method intercepted");
        long start=System.currentTimeMillis();
        try{
            return joinPoint.proceed();
        }finally{
            long end=System.currentTimeMillis();
            long duration= end-start;
            System.out.println("Total duration :"+duration);

            long warnThreshold=trackExecutionTime.warnAfter();
            String operation=trackExecutionTime.operation();

            if(operation.equals("")) operation=joinPoint.getSignature().getName();

            if(duration>= warnThreshold){
                System.out.println("Slow Operation Alert : "+"Time taken by "+operation+" "+ duration);
            }else{
                System.out.println("Operation completed : "+"Time taken by "+operation+" "+ duration);
            }

        }
        
    }
    
}
