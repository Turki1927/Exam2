package org.example.exam2q2.Controller;

import jakarta.validation.constraints.Positive;
import lombok.RequiredArgsConstructor;
import org.example.exam2q2.Api.ApiResponse;
import org.example.exam2q2.Model.Teacher;
import org.example.exam2q2.Service.TeacherService;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import javax.smartcardio.ResponseAPDU;

@RestController
@RequestMapping("/api/v1/teacher")
@RequiredArgsConstructor
public class TeacherController {
    private final TeacherService teacherService;

    public ResponseEntity getTeacher (){
        return ResponseEntity.status(200).body(teacherService.getTeachers());
    }
    @PostMapping("/add")
    public  ResponseEntity<?> addTeacher(@RequestBody Teacher teacher,  Errors errors){
        if(errors.hasErrors()){
            String message= errors.getFieldError().getDefaultMessage();
            return  ResponseEntity.status(400).body(message);
        }
        boolean isAdd= teacherService.addTeacher(teacher);
        if(isAdd){
            return ResponseEntity.status(200).body(new ApiResponse("is added"));
        }else{
            return  ResponseEntity.status(400).body(new ApiResponse("there is same id "));
        }

    }

    @PutMapping("update/{id}")
    public  ResponseEntity updateTeacher (@PathVariable String id, @RequestBody Teacher teacher, Errors errors){
        if(errors.hasErrors()){
            String message= errors.getFieldError().getDefaultMessage();
            return  ResponseEntity.status(400).body(message);
        }
        boolean isUpdate = teacherService.updateTeacher(teacher,id);
        if(isUpdate){
            return  ResponseEntity.status(200).body(new ApiResponse("is updated"));
        }else{
            return  ResponseEntity.status(400).body(new ApiResponse("not found"));
        }
    }
    @DeleteMapping("/del/{id}")
    public ResponseEntity deletTeacher (@PathVariable String id){
        boolean isDel= teacherService.deletd(id);
        if(isDel){
            return  ResponseEntity.status(200).body(teacherService.deletd(id));
        }else{
            return ResponseEntity.status(400).body(new ApiResponse("not found"));
        }
    }

    @GetMapping("/get-by-name/{name}")
    public  ResponseEntity getBuName(@PathVariable String name){
        if(teacherService.getByName(name)==null){
            return ResponseEntity.status(400).body(new ApiResponse("Not found"));
        }else {
            return  ResponseEntity.status(200).body(teacherService.getByName(name));
        }
    }
    @GetMapping("/get-salary/{salary}")
    public  ResponseEntity getAboveOrSameSalary (@PathVariable double salary){
        if(teacherService.getSameSalary(salary)==null){
            return ResponseEntity.status(400).body(new ApiResponse("there is no teacher have this salary"));
        }else{
            return ResponseEntity.status(200).body(teacherService.getSameSalary(salary));

        }
    }

}
