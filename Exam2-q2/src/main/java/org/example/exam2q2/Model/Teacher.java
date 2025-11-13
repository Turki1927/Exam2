package org.example.exam2q2.Model;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Teacher {
    @NotEmpty(message = "enter the id")
    private  String id;
    @NotEmpty(message = "enter the name")
    private String name;
    @NotNull(message = "enter the salary")
    private double salary;


}
