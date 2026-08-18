package in.striikes.aopCustomAnnotation;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class AopCustomAnnotationApplication {

	public static void main(String[] args) {
		SpringApplication.run(AopCustomAnnotationApplication.class, args);

		System.out.println("Hello");
	}

}
