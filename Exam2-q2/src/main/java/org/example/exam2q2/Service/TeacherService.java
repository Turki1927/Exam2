package org.example.exam2q2.Service;

import org.example.exam2q2.Model.Teacher;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class TeacherService {

    ArrayList<Teacher> teachers = new ArrayList<>();


    public  ArrayList <Teacher> getTeachers(){
        return  teachers;
    }



    public boolean addTeacher (Teacher teacher){
        for (Teacher teacher1: teachers){
            if(teacher.getId().equalsIgnoreCase(teacher.getId())){
                return  false;
            }
        }
        teachers.add(teacher);
        return  true;
    }


    public  boolean updateTeacher (Teacher teacher, String id){
        for (Teacher teacher1: teachers){
            if (teacher1.getId().equalsIgnoreCase(id)){
                teachers.set(teachers.indexOf(teacher1),teacher);
                return true;
            }
        }
        return false;
    }

    public  boolean deletd(String id){
        for (Teacher t : teachers){
            if (t.getId().equalsIgnoreCase(id)) {

                teachers.remove(t);
                return  true;
            }
        }
        return false;
    }

    public  Teacher getByName(String name){
        for (Teacher t : teachers){
            if (t.getName().equalsIgnoreCase(name));
            return t;
        }
        return null;
    }

    public  ArrayList<Teacher> getSameSalary (double salary){
       ArrayList <Teacher> sameOrAbove = new ArrayList<>();
        for(Teacher teacher: teachers){
            if(teacher.getSalary()>=salary){
                sameOrAbove.add(teacher);
            }
        }
        return sameOrAbove;
    }


}
