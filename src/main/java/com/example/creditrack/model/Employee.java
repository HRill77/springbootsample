package com.example.creditrack.model;


import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Table;
import javax.persistence.Id;

import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "ct_employees")
@Getter
@Setter
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String position;
    private Double salary;

    @Override
    public String toString() {
        return "Employee [id=" + id + ", name=" + name + ", position=" + position + ", salary=" + salary + "]";
    }

    //primitivate Data Types
    //short, int, long, float, double, char, boolean, byte = not accepting null values
    //Wrapper Classes
    //Short, Integer, Long, Float, Double, Character, Boolean, Byte = accepting null values

    // Getters and Setters
    

}
