package org.example.exam2q2.Model;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Student {

   @NotEmpty(message = "enter the id")
    private  String id;
   @NotEmpty(message = "enter the name")

    private  String name;
   @NotNull(message = "enter the age")
    private  int age;
   @NotEmpty(message = "enter the major")
    private  String major;


}
