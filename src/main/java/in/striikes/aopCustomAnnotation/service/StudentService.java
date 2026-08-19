package in.striikes.aopCustomAnnotation.service;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Service;

import in.striikes.aopCustomAnnotation.aopAnnotation.TrackExecutionTime;
import in.striikes.aopCustomAnnotation.dto.Student;


@Service
public class StudentService {

    @TrackExecutionTime(warnAfter = 2000,operation = "New Student created")
    public Student createStudent(Student student){

        try{
            System.out.println("Student Saved");
            Thread.sleep(1);

        }catch(Exception e){}

        
        return student;

    }

    @TrackExecutionTime(warnAfter = 1500,operation = "All Student data fetched")
    public String getStudent(String s){
        try{
            System.out.println(s);
            Thread.sleep(2000);
        }catch(Exception e){}
        return s;
    }
    
}
