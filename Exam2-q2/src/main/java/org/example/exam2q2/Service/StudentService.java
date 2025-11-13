package org.example.exam2q2.Service;

import org.example.exam2q2.Model.Student;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class StudentService {

    ArrayList<Student> students = new ArrayList<>();
    public  ArrayList<Student> getStudents(){
        return  students;
    }

    public boolean addStudent ( Student student){
        for (Student student1 : students){
            if(student1.getId().equalsIgnoreCase(student.getId())){
                return  false;
            }

        }
        students.add(student);
        return  true;
    }

    public  boolean updateStudent (Student student, String id){
        for (Student student1: students){
            if (student1.getId().equalsIgnoreCase(id)) {
                students.set(students.indexOf(student1),student);
                return  true;
            }
        }
        return  false;
    }
    public  boolean deleteStudent(String  id){
        for(Student student:students){
            if(student.getId().equalsIgnoreCase(id)){
                students.remove(student);
                return  true;
            }
        }
        return  false;
    }



    public  Student getStudentByName(String name){
        for(Student student: students){
            if(student.getName().equalsIgnoreCase(name)){
                return student;
            }
        }
        return null;
    }

    public  ArrayList<Student> getSameMajor(String major){
       ArrayList<Student> sameMajor= new ArrayList<>();

        for (Student student: students){
            if(student.getMajor().equalsIgnoreCase(major));{
                sameMajor.add(student);
            }
        }
       if(!sameMajor.isEmpty()){
           return sameMajor;
       } else {
           return null;
       }



    }


}// end
