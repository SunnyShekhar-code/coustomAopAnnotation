package in.striikes.aopCustomAnnotation.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import in.striikes.aopCustomAnnotation.dto.Student;
import in.striikes.aopCustomAnnotation.service.StudentService;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private StudentService studentService;

    public StudentController(StudentService studentService){
        this.studentService=studentService;
    }

    @PostMapping
    public ResponseEntity<Student> createStudent(@RequestBody Student student){
        return ResponseEntity.ok(studentService.createStudent(student));

    }

    @GetMapping
    public ResponseEntity<String> getStudent(){
        String s="All Students fetched";
        return ResponseEntity.ok(studentService.getStudent(s));
    }


    
}
