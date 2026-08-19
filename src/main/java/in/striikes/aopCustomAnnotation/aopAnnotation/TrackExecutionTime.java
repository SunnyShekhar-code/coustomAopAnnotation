package in.striikes.aopCustomAnnotation.aopAnnotation;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

// marker annotation
// configured annotation
@Target(ElementType.METHOD)  // where
@Retention(RetentionPolicy.RUNTIME)  //how long
@Documented
public @interface TrackExecutionTime {

    long warnAfter() default 2000;
    String operation() default "";
    
}