package in.striikes.aopCustomAnnotation.service;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Service;

import in.striikes.aopCustomAnnotation.aopAnnotation.TrackExecutionTime;
import in.striikes.aopCustomAnnotation.dto.Student;


@Service
public class StudentService {

    @TrackExecutionTime
    public Student createStudent(Student student){

        try{
            Thread.sleep(2000);
        }catch(Exception e){}

        System.out.println("Student Saved");
        return student;

    }

    @TrackExecutionTime
    public String getStudent(String s){
        System.out.println(s);
        return s;
    }
    
}
