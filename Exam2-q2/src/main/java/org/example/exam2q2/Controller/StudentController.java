package org.example.exam2q2.Controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.exam2q2.Api.ApiResponse;
import org.example.exam2q2.Model.Student;
import org.example.exam2q2.Service.StudentService;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("api/v1/student")
@RequiredArgsConstructor
public class StudentController {
    private final StudentService studentService;

@GetMapping("/get")
    public ResponseEntity<?> getStudent (){
        return ResponseEntity.status(200).body(studentService.getStudents());
    }


    @PostMapping("/add")
    public  ResponseEntity <?> addStudent(@RequestBody @Valid Student student, Errors errors){
    if (errors.hasErrors()){
        String message = errors.getFieldError().getDefaultMessage();
        return  ResponseEntity.status(400).body(message);
    }
    boolean isAdd= studentService.addStudent(student);
    if(isAdd){
        return  ResponseEntity.status(200).body(new ApiResponse("student added"));

    }
    else{
        return ResponseEntity.status(400).body(new ApiResponse("not added there is student with same id"));
    }
    }

    @PutMapping("/update/{id}")
    public  ResponseEntity<?> updateStudent(@PathVariable String id, @RequestBody @Valid Student student, Errors errors){
    if(errors.hasErrors()){
        String message = errors.getFieldError().getDefaultMessage();
        return  ResponseEntity.status(400).body(message);
    }

    boolean isUpdate = studentService.updateStudent(student,id);
    if(isUpdate){
        return      ResponseEntity.status(200).body(new ApiResponse("Student has been updated"));

    }
    else{
        return  ResponseEntity.status(400).body(new ApiResponse("student not found"));
    }
    }
    @DeleteMapping("delete/{id}")
    public  ResponseEntity deleteStudent (@PathVariable String id){
    boolean isDeleted= studentService.deleteStudent(id);
    if(isDeleted){
        return  ResponseEntity.status(200).body(new ApiResponse("student deletd"));
    }else{
        return  ResponseEntity.status(400).body(new ApiResponse("not found"));
    }
    }



@GetMapping("/get-by-name/{name}")
    public  ResponseEntity<?> getStudentByName(@PathVariable String name){
            if(studentService.getStudentByName(name)==null){
                return ResponseEntity.status(400).body(new ApiResponse("Student not found"));
            }else{
                return  ResponseEntity.status(200).body(studentService.getStudentByName(name));
            }
    }
@GetMapping("/get-major/{major}")
    public ResponseEntity<?> getSameMajor ( @PathVariable String major){

    ArrayList <Student> sameMajor=studentService.getSameMajor(major);
//       return ResponseEntity.status(200).body(sameMajor);
       if(sameMajor.isEmpty()){
                   return ResponseEntity.status(400).body(new ApiResponse("there is no major"));

       }else{
           return  ResponseEntity.status(200).body(sameMajor);
       }


    }



}// end
